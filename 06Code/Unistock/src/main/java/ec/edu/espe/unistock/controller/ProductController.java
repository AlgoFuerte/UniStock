package ec.edu.espe.unistock.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.model.ProductCategory;
import ec.edu.espe.unistock.model.Stationery;
import ec.edu.espe.unistock.model.Uniform;
import ec.edu.espe.unistock.structure.FileHandler;
import ec.edu.espe.unistock.structure.MongoConnection;
import ec.edu.espe.unistock.structure.SimpleList;
import java.io.File;
import java.math.BigDecimal;
import java.util.Locale;
import org.bson.Document;

/**
 *
 * @author Dennis Criollo, Leslye Cuichan, Francisco Demera, Byte & Fabric Devs,
 * @ESPE
 */
public class ProductController {

    private final SimpleList<Product> products = new SimpleList<>();
    private int nextId = 1;

    private final String productsFile = "products.json";
    private final String uniformsFile = "uniforms.json";
    private final UniformController uniformService;
    private final StationeryController stationeryService;

    public ProductController(UniformController uniformService, StationeryController stationeryService) {
        this.uniformService = uniformService;
        this.stationeryService = stationeryService;
        loadProducts();
    }

    public Product registerUniform(String name, BigDecimal price, int stock, String size, String school) {
        if (!uniformService.existsSize(size)) {
            throw new IllegalArgumentException("La talla '" + size + "' no existe en el catálogo.");
        }
        if (!uniformService.existsSchool(school)) {
            throw new IllegalArgumentException("La institución '" + school + "' no existe en el catálogo.");
        }

        Product product = new Uniform(nextId++, name, price, stock, size, school);
        products.add(product);
        saveProducts();
        insertProductToMongo(product);
        return product;
    }

    public Product registerStationery(String name, BigDecimal price, int stock, String brand, String type) {
        if (!stationeryService.existsBrand(brand)) {
            throw new IllegalArgumentException("La marca '" + brand + "' no existe en el catálogo.");
        }
        if (!stationeryService.existsType(type)) {
            throw new IllegalArgumentException("El material/tipo '" + type + "' no existe en el catálogo.");
        }

        Product product = new Stationery(nextId++, name, price, stock, brand, type);
        products.add(product);
        saveProducts();
        insertProductToMongo(product);
        return product;
    }

    private void insertProductToMongo(Product product) {
        try {
            Document doc = new Document("id", product.getId())
                    .append("category", product.getCategory().name())
                    .append("name", product.getName())
                    .append("price", product.getPrice().doubleValue())
                    .append("stock", product.getStock());

            if (product instanceof Uniform u) {
                doc.append("size", u.getSize()).append("school", u.getSchool());
                MongoCollection<Document> uCol = MongoConnection.getCollection("uniforms");
                if (uCol != null) {
                    uCol.insertOne(new Document(doc));
                }
            } else if (product instanceof Stationery s) {
                doc.append("brand", s.getBrand()).append("type", s.getType());
                MongoCollection<Document> sCol = MongoConnection.getCollection("stationery");
                if (sCol != null) {
                    sCol.insertOne(new Document(doc));
                }
            }

            MongoCollection<Document> pCol = MongoConnection.getCollection("products");
            if (pCol != null) {
                pCol.insertOne(doc);
            }
        } catch (Exception e) {
            System.err.println("Aviso MongoDB productos: " + e.getMessage());
        }
    }

    private void loadProducts() {
        try {
            MongoCollection<Document> pCol = MongoConnection.getCollection("products");
            if (pCol != null && pCol.countDocuments() > 0) {
                for (Document doc : pCol.find()) {
                    int id = doc.getInteger("id", nextId);
                    if (id >= nextId) {
                        nextId = id + 1;
                    }
                    String category = doc.getString("category");
                    String name = doc.getString("name");
                    Object rawPrice = doc.get("price");
                    BigDecimal price = rawPrice != null ? new BigDecimal(rawPrice.toString()) : BigDecimal.ZERO;
                    int stock = doc.getInteger("stock", 0);

                    if ("STATIONERY".equalsIgnoreCase(category)) {
                        String brand = doc.getString("brand") != null ? doc.getString("brand") : "Genérica";
                        String type = doc.getString("type") != null ? doc.getString("type") : "General";
                        products.add(new Stationery(id, name, price, stock, brand, type));
                    } else {
                        String size = doc.getString("size") != null ? doc.getString("size") : "M";
                        String school = doc.getString("school") != null ? doc.getString("school") : "General";
                        products.add(new Uniform(id, name, price, stock, size, school));
                    }
                }
                saveProducts();
                return;
            }
        } catch (Exception e) {
            System.err.println("Aviso al cargar productos de MongoDB: " + e.getMessage());
        }
        loadFromJson();
    }

    private static class UniformJson {

        private final String school;
        private final String size;
        private final String name;
        private final BigDecimal price;

        UniformJson(Uniform uniform) {
            this.school = uniform.getSchool();
            this.size = uniform.getSize();
            this.name = uniform.getName();
            this.price = uniform.getPrice();
        }
    }

    private static class ProductJson {

        private int id;
        private String category;
        private String name;
        private BigDecimal price;
        private int stock;
        private String size;
        private String school;
        private String brand;
        private String type;

        ProductJson(Product product) {
            this.id = product.getId();
            this.category = product.getCategory().name();
            this.name = product.getName();
            this.price = product.getPrice();
            this.stock = product.getStock();
            if (product instanceof Uniform uniform) {
                this.size = uniform.getSize();
                this.school = uniform.getSchool();
            } else if (product instanceof Stationery stationery) {
                this.brand = stationery.getBrand();
                this.type = stationery.getType();
            }
        }
    }

    public void loadFromJson() {
        File fullCatalogFile = new File(productsFile);
        if (fullCatalogFile.exists()) {
            SimpleList<ProductJson> loadedProducts = FileHandler.loadListFromJson(productsFile, ProductJson.class);
            loadedProducts.resetIteration();
            while (loadedProducts.hasNext()) {
                ProductJson item = loadedProducts.next();
                if (item == null || item.name == null || item.price == null) {
                    continue;
                }
                int id = item.id > 0 ? item.id : nextId;
                if (id >= nextId) {
                    nextId = id + 1;
                }
                int stock = Math.max(0, item.stock);
                if ("STATIONERY".equalsIgnoreCase(item.category)) {
                    String brand = item.brand != null ? item.brand : "Genérica";
                    String type = item.type != null ? item.type : "General";
                    products.add(new Stationery(id, item.name, item.price, stock, brand, type));
                } else {
                    String size = item.size != null ? item.size : "M";
                    String school = item.school != null ? item.school : "General";
                    products.add(new Uniform(id, item.name, item.price, stock, size, school));
                }
            }
            return;
        }

        SimpleList<UniformJson> loaded = FileHandler.loadListFromJson(uniformsFile, UniformJson.class);
        loaded.resetIteration();
        while (loaded.hasNext()) {
            UniformJson u = loaded.next();
            if (u != null && u.name != null && u.price != null) {
                products.add(new Uniform(nextId++, u.name, u.price, 10, u.size, u.school));
            }
        }
        if (!products.isEmpty()) {
            saveProducts();
        }
    }

    public SimpleList<Product> findByCategory(ProductCategory category) {
        SimpleList<Product> filteredProducts = new SimpleList<>();
        products.resetIteration();
        while (products.hasNext()) {
            Product currentProduct = products.next();
            if (currentProduct.getCategory() == category) {
                filteredProducts.add(currentProduct);
            }
        }
        return filteredProducts;
    }

    public boolean updateStock(int productId, int quantityToChange) {
        Product product = findById(productId);
        if (product == null) {
            return false;
        }
        if (quantityToChange < 0) {
            int amountToReduce = Math.abs(quantityToChange);
            if (!product.hasStock(amountToReduce)) {
                throw new IllegalArgumentException("No se puede reducir más stock del disponible.");
            }
            product.decreaseStock(amountToReduce);
        } else if (quantityToChange > 0) {
            product.increaseStock(quantityToChange);
        }
        saveProducts();
        try {
            MongoCollection<Document> pCol = MongoConnection.getCollection("products");
            if (pCol != null) {
                pCol.updateOne(Filters.eq("id", productId), Updates.set("stock", product.getStock()));
            }
        } catch (Exception ignored) {
        }
        return true;
    }

    public boolean removeProduct(int id) {
        Product product = findById(id);
        if (product == null) {
            return false;
        }
        products.remove(product);
        saveProducts();
        try {
            MongoCollection<Document> pCol = MongoConnection.getCollection("products");
            if (pCol != null) {
                pCol.deleteOne(Filters.eq("id", id));
            }
            MongoCollection<Document> subCol = MongoConnection.getCollection(
                    product instanceof Uniform ? "uniforms" : "stationery");
            if (subCol != null) {
                subCol.deleteOne(Filters.eq("id", id));
            }
        } catch (Exception ignored) {
        }
        return true;
    }

    public void saveProducts() {
        SimpleList<ProductJson> allItems = new SimpleList<>();
        products.resetIteration();
        while (products.hasNext()) {
            Product product = products.next();
            allItems.add(new ProductJson(product));
        }
        FileHandler.saveListToJson(productsFile, allItems);
        saveUniforms();
    }

    private void saveUniforms() {
        SimpleList<UniformJson> items = new SimpleList<>();
        products.resetIteration();
        while (products.hasNext()) {
            Product product = products.next();
            if (product instanceof Uniform uniform) {
                items.add(new UniformJson(uniform));
            }
        }
        FileHandler.saveListToJson(uniformsFile, items);
        exportUniformsCSV();
    }

    public void exportUniformsCSV() {
        SimpleList<String> rows = new SimpleList<>();
        BigDecimal total = BigDecimal.ZERO;

        products.resetIteration();
        while (products.hasNext()) {
            Product product = products.next();
            if (product instanceof Uniform uniform) {
                total = total.add(uniform.getPrice());
                rows.add(String.format(Locale.US, "\"%s\",\"%s\",\"%s\",%.2f",
                        uniform.getSchool(),
                        uniform.getSize(),
                        uniform.getName().replace("\"", "\"\""),
                        uniform.getPrice()));
            }
        }

        rows.add(String.format(Locale.US, "\"TOTAL\",\"\",\"\",%.2f", total));
        FileHandler.exportToCSV("uniforms.csv", "Colegio,Talla,Nombre,Precio", rows);
    }

    public Product findById(int id) {
        products.resetIteration();
        while (products.hasNext()) {
            Product currentProduct = products.next();
            if (currentProduct.getId() == id) {
                return currentProduct;
            }
        }
        return null;
    }

    public SimpleList<Product> searchByName(String keyword) {
        SimpleList<Product> matchingProducts = new SimpleList<>();
        if (keyword == null || keyword.isBlank()) {
            return matchingProducts;
        }
        String normalizedKeyword = keyword.trim().toLowerCase();

        products.resetIteration();
        while (products.hasNext()) {
            Product currentProduct = products.next();
            if (currentProduct.getName().toLowerCase().contains(normalizedKeyword)) {
                matchingProducts.add(currentProduct);
            }
        }
        return matchingProducts;
    }

    public SimpleList<Product> getProducts() {
        return products;
    }

    public void exportReportCSV(String filePath) {
        String header = "ID,Categoría,Nombre,Precio,Stock,Detalles";
        SimpleList<String> rows = new SimpleList<>();

        products.resetIteration();
        while (products.hasNext()) {
            Product p = products.next();
            String details = p.getDetails().replace(",", " ");
            String row = String.format(Locale.US, "%d,%s,\"%s\",%.2f,%d,\"%s\"",
                    p.getId(),
                    p.getCategory().getLabel(),
                    p.getName().replace("\"", "\"\""),
                    p.getPrice(),
                    p.getStock(),
                    details);
            rows.add(row);
        }

        FileHandler.exportToCSV(filePath, header, rows);
    }
}
