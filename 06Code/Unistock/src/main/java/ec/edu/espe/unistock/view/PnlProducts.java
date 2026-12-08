package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.model.Role;
import ec.edu.espe.unistock.structure.PdfReport;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 * Inventario / catálogo de productos con búsqueda y filtro. Clientes: solo
 * lectura y sin cifras de stock.
 */
class PnlProducts extends Pnl {

    private final boolean customer;
    private final JTextField search = new JTextField(20);
    private final JComboBox<String> category = new JComboBox<>(new String[]{"Todas las categorías", "Uniformes", "Papelería"});
    private final DefaultTableModel model;
    private final JTable table;
    private List<Product> shown = new ArrayList<>();

    PnlProducts(AppContext ctx) {
        super(ctx, ctx.role() == Role.CUSTOMER ? "Catálogo" : "Productos",
                ctx.role() == Role.CUSTOMER ? "Uniformes y papelería disponibles" : "Inventario de uniformes y papelería");
        this.customer = ctx.role() == Role.CUSTOMER;
        model = new DefaultTableModel(customer
                ? new String[]{"Código", "Producto", "Categoría", "Detalle", "Precio", "Disponibilidad"}
                : new String[]{"Código", "Producto", "Categoría", "Detalle", "Precio", "Stock"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        table = new JTable(model);
        Ui.styleTable(table, 4, customer ? 99 : 5);
        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(1).setPreferredWidth(220);
        table.getColumnModel().getColumn(3).setPreferredWidth(330);

        addAction(pdfLink(this::exportPdf));
        if (!customer) {
            addAction(csvLink(this::exportCsv));
        }

        search.setFont(Ui.BODY);
        category.setFont(Ui.BODY);
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                refresh();
            }

            public void removeUpdate(DocumentEvent e) {
                refresh();
            }

            public void changedUpdate(DocumentEvent e) {
                refresh();
            }
        });
        category.addActionListener(e -> refresh());
        JPanel filter = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filter.setOpaque(false);
        filter.add(Ui.label("Buscar:", Ui.BOLD, Ui.TEXT));
        filter.add(search);
        filter.add(category);

        JPanel center = new JPanel(new BorderLayout(0, 12));
        center.setOpaque(false);
        center.add(filter, BorderLayout.NORTH);
        center.add(Ui.scroll(table), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);
        refresh();
    }

    private String availability(int stock) {
        return stock <= 0 ? "Agotado" : stock < AppContext.LOW_STOCK_LIMIT ? "Pocas unidades" : "Disponible";
    }

    @Override
    void refresh() {
        String q = search.getText().trim().toLowerCase();
        int cat = category.getSelectedIndex();
        shown = new ArrayList<>();
        model.setRowCount(0);
        for (Product p : ctx.productList()) {
            boolean uniform = p instanceof ec.edu.espe.unistock.model.Uniform;
            if ((cat == 1 && !uniform) || (cat == 2 && uniform)) {
                continue;
            }
            if (!q.isEmpty() && !(p.getName().toLowerCase().contains(q) || p.getDetails().toLowerCase().contains(q))) {
                continue;
            }
            shown.add(p);
            model.addRow(new Object[]{p.getId(), p.getName(), p.getCategory().getLabel(), p.getDetails(),
                Ui.money(p.getPrice()), customer ? availability(p.getStock()) : (Object) p.getStock()});
        }
    }

    private void exportPdf() {
        File f = chooseFile((customer ? "Catalogo_" : "Inventario_") + LocalDate.now() + ".pdf", "pdf");
        if (f == null) {
            return;
        }
        try {
            PdfReport pdf = new PdfReport(customer ? "Catálogo de productos" : "Inventario de productos",
                    shown.size() + " productos  |  Usuario: " + ctx.user.getUsername(), true);
            List<String[]> rows = new ArrayList<>();
            for (Product p : shown) {
                rows.add(new String[]{String.valueOf(p.getId()), p.getName(), p.getCategory().getLabel(), p.getDetails(),
                    Ui.money(p.getPrice()), customer ? availability(p.getStock()) : String.valueOf(p.getStock())});
            }
            pdf.table(new String[]{"Código", "Producto", "Categoría", "Detalle", "Precio", customer ? "Disponibilidad" : "Stock"},
                    new float[]{0.8f, 4, 1.4f, 3.6f, 1.2f, 1.3f},
                    new boolean[]{false, false, false, false, true, !customer}, rows, null);
            pdf.save(f);
            done(f);
        } catch (Exception ex) {
            fail(ex);
        }
    }

    private void exportCsv() {
        File f = chooseFile("Inventario_" + LocalDate.now() + ".csv", "csv");
        if (f == null) {
            return;
        }
        try {
            ctx.products.exportReportCSV(f.getAbsolutePath());
            done(f);
        } catch (Exception ex) {
            fail(ex);
        }
    }
}
