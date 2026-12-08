package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.controller.ProductController;
import ec.edu.espe.unistock.controller.SaleController;
import ec.edu.espe.unistock.controller.StationeryController;
import ec.edu.espe.unistock.controller.UniformController;
import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.model.Role;
import ec.edu.espe.unistock.model.Sale;
import ec.edu.espe.unistock.model.SaleDetail;
import ec.edu.espe.unistock.model.User;
import ec.edu.espe.unistock.structure.SimpleList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Datos compartidos por las pantallas del menú principal para el usuario con
 * sesión iniciada.
 */
final class AppContext {

    static final int LOW_STOCK_LIMIT = 10;

    UniformController uniforms;
    StationeryController stationery;
    ProductController products;
    SaleController sales;
    final User user;

    AppContext(User user) {
        this.user = user;
        reload();
    }

    /**
     * Vuelve a leer productos y ventas (por ejemplo, después de registrar una
     * venta).
     */
    final void reload() {
        this.uniforms = new UniformController();
        this.stationery = new StationeryController();
        this.products = new ProductController(uniforms, stationery);
        this.sales = new SaleController(products);
    }

    Role role() {
        return user.getRole();
    }

    List<Product> productList() {
        List<Product> out = new ArrayList<>();
        SimpleList<Product> all = products.getProducts();
        all.resetIteration();
        while (all.hasNext()) {
            out.add(all.next());
        }
        return out;
    }

    List<Product> lowStock() {
        List<Product> out = new ArrayList<>();
        for (Product p : productList()) {
            if (p.getStock() < LOW_STOCK_LIMIT) {
                out.add(p);
            }
        }
        out.sort(Comparator.comparingInt(Product::getStock));
        return out;
    }

    /**
     * Administrador: todas las ventas. Vendedor: solo las suyas. Cliente:
     * ninguna.
     */
    List<Sale> salesList() {
        List<Sale> out = new ArrayList<>();
        if (role() == Role.CUSTOMER) {
            return out;
        }
        SimpleList<Sale> all = sales.getSales();
        all.resetIteration();
        while (all.hasNext()) {
            Sale s = all.next();
            boolean mine = s.getSeller() != null && s.getSeller().getUsername().equalsIgnoreCase(user.getUsername());
            if (role() == Role.ADMINISTRATOR || mine) {
                out.add(s);
            }
        }
        out.sort(Comparator.comparing(Sale::getDate).reversed());
        return out;
    }

    static List<SaleDetail> items(Sale sale) {
        List<SaleDetail> out = new ArrayList<>();
        SimpleList<SaleDetail> l = sale.getItems();
        l.resetIteration();
        while (l.hasNext()) {
            out.add(l.next());
        }
        return out;
    }

    static int unitCount(Sale sale) {
        int n = 0;
        for (SaleDetail d : items(sale)) {
            n += d.getQuantity();
        }
        return n;
    }

    static String stockState(int stock) {
        if (stock <= 0) {
            return "Agotado";
        }
        if (stock <= 3) {
            return "Crítico";
        }
        return "Bajo";
    }
}
