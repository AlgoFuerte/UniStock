package ec.edu.espe.unistock.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.model.Role;
import ec.edu.espe.unistock.model.Sale;
import ec.edu.espe.unistock.model.SaleDetail;
import ec.edu.espe.unistock.model.Stationery;
import ec.edu.espe.unistock.model.Uniform;
import ec.edu.espe.unistock.model.User;
import ec.edu.espe.unistock.structure.FileHandler;
import ec.edu.espe.unistock.structure.MongoConnection;
import ec.edu.espe.unistock.structure.SimpleList;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import org.bson.Document;

/**
 *
 * @author Dennis Criollo, Leslye Cuichan, Francisco Demera, Byte & Fabric Devs,
 * @ESPE
 */
public class SaleController {

    private static final String FILE_PATH = "sales.json";
    private final ProductController productService;
    private final SimpleList<Sale> sales;
    private int nextId = 1;

    private static class SaleDetailJson {

        private int productId;
        private String productName;
        private String category;
        private BigDecimal unitPrice;
        private int quantity;

        SaleDetailJson(SaleDetail detail) {
            Product p = detail.getProduct();
            this.productId = p.getId();
            this.productName = p.getName();
            this.category = p.getCategory().name();
            this.unitPrice = p.getPrice();
            this.quantity = detail.getQuantity();
        }
    }

    private static class SaleJson {

        private int id;
        private String date;
        private String sellerUsername;
        private String sellerRole;
        private List<SaleDetailJson> items = new ArrayList<>();

        SaleJson(Sale sale) {
            this.id = sale.getId();
            this.date = sale.getDate().toString();
            this.sellerUsername = sale.getSeller() != null ? sale.getSeller().getUsername() : "admin";
            this.sellerRole = sale.getSeller() != null ? sale.getSeller().getRole().name() : Role.ADMINISTRATOR.name();
            SimpleList<SaleDetail> saleItems = sale.getItems();
            saleItems.resetIteration();
            while (saleItems.hasNext()) {
                this.items.add(new SaleDetailJson(saleItems.next()));
            }
        }
    }

    public SaleController(ProductController productService) {
        this.productService = productService;
        this.sales = new SimpleList<>();
        loadSales();
    }

    private void loadSales() {
        try {
            MongoCollection<Document> col = MongoConnection.getCollection("sales");
            if (col != null) {
                if (col.countDocuments() > 0) {
                    for (Document doc : col.find()) {
                        int id = doc.getInteger("id", nextId);
                        if (id >= nextId) {
                            nextId = id + 1;
                        }
                        Role role = parseRole(doc.getString("sellerRole"));
                        String username = doc.getString("sellerUsername");
                        if (username == null || username.isBlank()) {
                            username = "admin";
                        }
                        User seller = new User(username, "****", role);
                        LocalDateTime parsedDate = parseDate(doc.getString("date"));
                        Sale sale = new Sale(id, parsedDate, seller);

                        List<Document> itemDocs = doc.getList("items", Document.class);
                        if (itemDocs != null) {
                            for (Document itemDoc : itemDocs) {
                                int productId = itemDoc.getInteger("productId", 0);
                                int qty = itemDoc.getInteger("quantity", 0);
                                if (qty <= 0) {
                                    continue;
                                }
                                Product product = productService.findById(productId);
                                if (product == null) {
                                    Object rawPrice = itemDoc.get("unitPrice");
                                    BigDecimal price = rawPrice != null ? new BigDecimal(rawPrice.toString()) : BigDecimal.ZERO;
                                    String name = itemDoc.getString("productName") != null
                                            ? itemDoc.getString("productName") : "Producto #" + productId;
                                    String category = itemDoc.getString("category");
                                    if ("STATIONERY".equalsIgnoreCase(category)) {
                                        product = new Stationery(productId, name, price, 0, "Histórico", "Papelería");
                                    } else {
                                        product = new Uniform(productId, name, price, 0, "-", "Histórico");
                                    }
                                }
                                sale.addItem(new SaleDetail(product, qty));
                            }
                        }
                        this.sales.add(sale);
                    }
                    saveSales();
                    return;
                } else {
                    loadSalesFromJson();
                    sales.resetIteration();
                    while (sales.hasNext()) {
                        syncSaleToMongo(sales.next());
                    }
                    return;
                }
            }
        } catch (Exception e) {
            System.err.println("Aviso MongoDB ventas: " + e.getMessage());
        }
        loadSalesFromJson();
    }

    private void loadSalesFromJson() {
        SimpleList<SaleJson> loadedSales = FileHandler.loadListFromJson(FILE_PATH, SaleJson.class);
        if (loadedSales == null || loadedSales.isEmpty()) {
            return;
        }
        loadedSales.resetIteration();
        while (loadedSales.hasNext()) {
            SaleJson sj = loadedSales.next();
            if (sj == null) {
                continue;
            }
            if (sj.id >= nextId) {
                nextId = sj.id + 1;
            }
            Role role = parseRole(sj.sellerRole);
            String username = (sj.sellerUsername != null && !sj.sellerUsername.isBlank())
                    ? sj.sellerUsername : "admin";
            User seller = new User(username, "****", role);
            LocalDateTime parsedDate = parseDate(sj.date);
            Sale sale = new Sale(sj.id, parsedDate, seller);

            if (sj.items != null) {
                for (SaleDetailJson dj : sj.items) {
                    if (dj == null || dj.quantity <= 0) {
                        continue;
                    }
                    Product product = productService.findById(dj.productId);
                    if (product == null) {
                        BigDecimal price = dj.unitPrice != null ? dj.unitPrice : BigDecimal.ZERO;
                        String name = dj.productName != null ? dj.productName : "Producto #" + dj.productId;
                        if ("STATIONERY".equalsIgnoreCase(dj.category)) {
                            product = new Stationery(dj.productId, name, price, 0, "Histórico", "Papelería");
                        } else {
                            product = new Uniform(dj.productId, name, price, 0, "-", "Histórico");
                        }
                    }
                    sale.addItem(new SaleDetail(product, dj.quantity));
                }
            }
            this.sales.add(sale);
        }
    }

    private Role parseRole(String rawRole) {
        if (rawRole == null || rawRole.isBlank()) {
            return Role.ADMINISTRATOR;
        }
        try {
            return Role.valueOf(rawRole.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return Role.SALESPERSON;
        }
    }

    private LocalDateTime parseDate(String rawDate) {
        if (rawDate == null || rawDate.isBlank()) {
            return LocalDateTime.now();
        }
        try {
            return LocalDateTime.parse(rawDate.trim());
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }

    public Sale startSale(User seller) {
        Role role = seller.getRole();
        if (!role.canRegisterSales()) {
            throw new SecurityException("Su rol no permite registrar ventas.");
        }
        return new Sale(nextId++, seller);
    }

    public void addItem(Sale sale, int productId, int quantity) {
        Product product = productService.findById(productId);
        if (product == null) {
            throw new IllegalArgumentException("El producto no existe.");
        }
        int alreadyInCart = getQuantityInSale(sale, productId);
        if (!product.hasStock(alreadyInCart + quantity)) {
            throw new IllegalStateException("Stock insuficiente. Disponible: "
                    + (product.getStock() - alreadyInCart));
        }
        sale.addItem(new SaleDetail(product, quantity));
    }

    public int getQuantityInSale(Sale sale, int productId) {
        int totalQty = 0;
        SimpleList<SaleDetail> items = sale.getItems();
        items.resetIteration();
        while (items.hasNext()) {
            SaleDetail detail = items.next();
            if (detail.getProduct().getId() == productId) {
                totalQty += detail.getQuantity();
            }
        }
        return totalQty;
    }

    public void confirmSale(Sale sale) {
        if (sale.isEmpty()) {
            throw new IllegalStateException("La venta no tiene productos.");
        }
        SimpleList<SaleDetail> items = sale.getItems();
        items.resetIteration();
        while (items.hasNext()) {
            SaleDetail item = items.next();
            if (!item.getProduct().hasStock(item.getQuantity())) {
                throw new IllegalStateException("Stock insuficiente de: " + item.getProduct().getName());
            }
        }
        items.resetIteration();
        while (items.hasNext()) {
            SaleDetail item = items.next();
            item.getProduct().decreaseStock(item.getQuantity());
        }
        productService.saveProducts();
        sales.add(sale);
        saveSales();
        syncSaleToMongo(sale);
    }

    private void syncSaleToMongo(Sale sale) {
        try {
            MongoCollection<Document> salesCol = MongoConnection.getCollection("sales");
            if (salesCol == null) {
                JOptionPane.showMessageDialog(null,
                        "MongoConnection devolvió null (revisa mongo.properties o tu conexión).");
                return;
            }

            List<Document> itemDocs = new ArrayList<>();
            SimpleList<SaleDetail> saleItems = sale.getItems();
            saleItems.resetIteration();
            while (saleItems.hasNext()) {
                SaleDetail detail = saleItems.next();
                Product p = detail.getProduct();
                itemDocs.add(new Document("productId", p.getId())
                        .append("productName", p.getName())
                        .append("category", p.getCategory().name())
                        .append("unitPrice", p.getPrice().doubleValue())
                        .append("quantity", detail.getQuantity())
                        .append("subtotal", detail.subtotal().doubleValue()));

                MongoCollection<Document> pCol = MongoConnection.getCollection("products");
                if (pCol != null) {
                    pCol.updateOne(Filters.eq("id", p.getId()), Updates.set("stock", p.getStock()));
                }
                MongoCollection<Document> subCol = MongoConnection.getCollection(
                        p instanceof Uniform ? "uniforms" : "stationery");
                if (subCol != null) {
                    subCol.updateOne(Filters.eq("id", p.getId()), Updates.set("stock", p.getStock()));
                }
            }

            Document saleDoc = new Document("id", sale.getId())
                    .append("date", sale.getDate().toString())
                    .append("sellerUsername", sale.getSeller() != null ? sale.getSeller().getUsername() : "admin")
                    .append("sellerRole", sale.getSeller() != null ? sale.getSeller().getRole().name() : Role.ADMINISTRATOR.name())
                    .append("subtotal", sale.subtotal().doubleValue())
                    .append("tax", sale.tax().doubleValue())
                    .append("total", sale.total().doubleValue())
                    .append("items", itemDocs);

            salesCol.insertOne(saleDoc);
            System.out.println("MongoDB: Venta #" + sale.getId() + " subida a la colección 'sales'.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                    "Error al guardar venta en MongoDB:\n" + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    private void saveSales() {
        SimpleList<SaleJson> serialized = new SimpleList<>();
        sales.resetIteration();
        while (sales.hasNext()) {
            serialized.add(new SaleJson(sales.next()));
        }
        FileHandler.saveListToJson(FILE_PATH, serialized);
    }

    public SimpleList<Sale> getSales() {
        return sales;
    }

    public void exportReportCSV(String filePath) {
        String header = "ID_Venta,Vendedor,Fecha,Total";
        SimpleList<String> rows = new SimpleList<>();

        sales.resetIteration();
        while (sales.hasNext()) {
            Sale s = sales.next();
            String row = String.format(Locale.US, "%d,%s,%s,%.2f",
                    s.getId(),
                    s.getSeller().getUsername(),
                    s.getDate(),
                    s.getTotal());
            rows.add(row);
        }

        FileHandler.exportToCSV(filePath, header, rows);
    }
}
