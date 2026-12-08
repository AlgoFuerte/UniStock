package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.structure.PdfReport;
import java.awt.BorderLayout;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Productos con menos de 10 unidades.
 */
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

    PnlLowStock(AppContext ctx) {
        super(ctx, "Stock Bajo", "Productos con menos de " + AppContext.LOW_STOCK_LIMIT + " unidades");
        addAction(pdfLink(this::exportPdf));
        Ui.styleTable(table, 4);
        add(Ui.scroll(table), BorderLayout.CENTER);
        refresh();
    }

    @Override
    void refresh() {
        shown = ctx.lowStock();
        model.setRowCount(0);
        for (Product p : shown) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getCategory().getLabel(), p.getDetails(),
                p.getStock(), AppContext.stockState(p.getStock())});
        }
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
