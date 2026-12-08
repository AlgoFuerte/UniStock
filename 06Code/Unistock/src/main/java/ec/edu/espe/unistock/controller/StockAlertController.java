package ec.edu.espe.unistock.controller;

/**
 *
 * @author Dennis Criollo, Leslye Cuichan, Francisco Demera, Byte & Fabric Devs,
 * @ESPE
 */
import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.structure.SimpleList;

public class StockAlertController {

    private int threshold;

    public StockAlertController() {
        this.threshold = 5;
    }

    public StockAlertController(int threshold) {
        this.threshold = threshold;
    }

    public SimpleList<Product> getLowStockProducts(SimpleList<Product> allProducts) {
        SimpleList<Product> lowStockProducts = new SimpleList<>();

        if (allProducts == null || allProducts.isEmpty()) {
            return lowStockProducts;
        }

        allProducts.resetIteration();
        while (allProducts.hasNext()) {
            Product product = allProducts.next();
            if (product != null && product.getStock() <= threshold) {
                lowStockProducts.add(product);
            }
        }

        return lowStockProducts;
    }

    public int getThreshold() {
        return threshold;
    }

    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }
}
