package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.controller.StockAlertController;
import ec.edu.espe.unistock.utils.SimpleList;
import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.utils.PdfReport;
import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

class PnlLowStock extends Pnl {

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Código", "Producto", "Categoría", "Detalle", "Stock", "Estado"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    private final JTable table = new JTable(model);
    private List<Product> shown = new ArrayList<>();
    private final StockAlertController alertController = new StockAlertController(AppContext.LOW_STOCK_LIMIT);
    PnlLowStock(AppContext ctx) {
        super(ctx, "Stock Bajo", "Productos con menos de " + AppContext.LOW_STOCK_LIMIT + " unidades");
        configureActions();
        configureTable();
        add(Ui.scroll(table), BorderLayout.CENTER);
        refresh();
    }

    private void configureActions() {
        addAction(Ui.actionButton("Reabastecer", Ui.GREEN, this::restockSelectedProduct));
        addAction(pdfLink(this::exportPdf));
    }

    private void configureTable() {
        Ui.styleTable(table, 4);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (event.getClickCount() == 2) {
                    restockSelectedProduct();
                }
            }
        });
    }

    private void restockSelectedProduct() {
        Product selectedProduct = findSelectedProduct();
        if (selectedProduct == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un producto de la tabla para reabastecer.",
                    "Reabastecer stock",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Integer quantityToAdd = promptRestockQuantity(selectedProduct);
        if (quantityToAdd != null) {
            applyRestock(selectedProduct, quantityToAdd);
        }
    }

    private Product findSelectedProduct() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }
        return shown.get(table.convertRowIndexToModel(selectedRow));
    }

    private Integer promptRestockQuantity(Product product) {
        JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(10, 1, 9999, 1));
        quantitySpinner.setFont(Ui.BODY);

        JPanel panel = new JPanel(new BorderLayout(0, 10));
        String message = String.format(
                "<html><b>%s</b><br>Stock actual: %d unidades<br><br>¿Cuántas unidades desea ingresar?</html>",
                product.getName(),
                product.getStock()
        );
        panel.add(Ui.label(message, Ui.BODY, Ui.TEXT), BorderLayout.NORTH);
        panel.add(quantitySpinner, BorderLayout.CENTER);

        int option = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Reabastecer producto",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
        return option == JOptionPane.OK_OPTION ? (Integer) quantitySpinner.getValue() : null;
    }

    private void applyRestock(Product product, int quantityToAdd) {
        try {
            if (!ctx.products.updateStock(product.getId(), quantityToAdd)) {
                JOptionPane.showMessageDialog(this, "No se pudo encontrar el producto.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            refresh();
            JOptionPane.showMessageDialog(
                    this,
                    "Stock actualizado. Nuevo total de " + product.getName() + ": " + product.getStock() + " unidades.",
                    "Reabastecimiento exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception ex) {
            fail(ex);
        }
    }

    @Override
    void refresh() {
        shown = ctx.lowStock();
        model.setRowCount(0);

        SimpleList<Product> lowList = new SimpleList<>();
        for (Product p : shown) {
            lowList.add(p);
            model.addRow(new Object[]{p.getId(), p.getName(), p.getCategory().getLabel(), p.getDetails(),
                p.getStock(), AppContext.stockState(p.getStock())});
        }

        alertController.saveAlertLog(lowList);
    }

    private void exportPdf() {
        File f = chooseFile("Stock_bajo_" + LocalDate.now() + ".pdf", "pdf");
        if (f == null) {
            return;
        }
        try {
            PdfReport pdf = new PdfReport("Reporte de stock bajo",
                    "Productos con menos de " + AppContext.LOW_STOCK_LIMIT + " unidades  |  " + shown.size() + " productos", true);
            List<String[]> rows = new ArrayList<>();
            for (Product p : shown) {
                rows.add(new String[]{String.valueOf(p.getId()), p.getName(), p.getCategory().getLabel(), p.getDetails(),
                    String.valueOf(p.getStock()), AppContext.stockState(p.getStock())});
            }
            pdf.table(new String[]{"Código", "Producto", "Categoría", "Detalle", "Stock", "Estado"},
                    new float[]{0.8f, 4, 1.4f, 3.4f, 0.9f, 1.2f},
                    new boolean[]{false, false, false, false, true, false}, rows, null);
            pdf.save(f);
            done(f);
        } catch (Exception ex) {
            fail(ex);
        }
    }
}
