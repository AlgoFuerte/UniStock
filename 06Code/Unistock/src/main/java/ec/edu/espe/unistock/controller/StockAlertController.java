package ec.edu.espe.unistock.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.utils.MongoConnection;
import ec.edu.espe.unistock.utils.SimpleList;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.bson.Document;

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

    public void saveAlertLog(SimpleList<Product> lowStockProducts) {
        if (lowStockProducts == null || lowStockProducts.isEmpty()) {
            return;
        }

        try {
            MongoDatabase db = MongoConnection.getDatabase();
            if (db == null) {
                return;
            }

            MongoCollection<Document> col = db.getCollection("stock_alerts");
            List<Document> items = new ArrayList<>();

            lowStockProducts.resetIteration();
            while (lowStockProducts.hasNext()) {
                Product p = lowStockProducts.next();
                items.add(new Document("productId", p.getId())
                        .append("name", p.getName())
                        .append("stock", p.getStock()));
            }

            Document alertDoc = new Document("generatedAt", new Date())
                    .append("threshold", this.threshold)
                    .append("items", items);

            col.insertOne(alertDoc);
        } catch (Exception e) {
            System.err.println("No se pudo guardar el registro en stock_alerts: " + e.getMessage());
        }
    }

    public int getThreshold() {
        return threshold;
    }

    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }
}