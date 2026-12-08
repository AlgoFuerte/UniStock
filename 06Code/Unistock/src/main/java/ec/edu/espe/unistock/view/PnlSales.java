package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.model.Sale;
import ec.edu.espe.unistock.model.SaleDetail;
import ec.edu.espe.unistock.structure.PdfReport;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.File;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Reporte de ventas: tabla con fecha, vendedor, subtotal, IVA y total + detalle
 * y exportación a PDF.
 */
class PnlSales extends Pnl {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");
    private static final String[] PERIODS = {"Todas las ventas", "Hoy", "Últimos 7 días", "Este mes"};

    private final JComboBox<String> period = new JComboBox<>(PERIODS);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"N° Venta", "Fecha", "Hora", "Vendedor", "Unidades", "Subtotal", "IVA 15%", "Total"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    private final JTable table = new JTable(model);
    private final DefaultTableModel detailModel = new DefaultTableModel(
            new String[]{"Producto", "Categoría", "Cantidad", "Precio unit.", "Subtotal"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    private final JTable detail = new JTable(detailModel);
    private final JPanel chips = new JPanel(new GridLayout(1, 4, 14, 0));
    private final JLabel detailTitle = Ui.label("Detalle de la venta seleccionada", Ui.H2, Ui.NAVY);
    private List<Sale> shown = new ArrayList<>();

    PnlSales(AppContext ctx) {
        super(ctx, "Ventas", ctx.role() == ec.edu.espe.unistock.model.Role.ADMINISTRATOR
                ? "Registro de todas las ventas" : "Registro de sus ventas");
        addAction(pdfLink(this::exportPdf));
        addAction(csvLink(this::exportCsv));

        Ui.styleTable(table, 4, 5, 6, 7);
        Ui.styleTable(detail, 2, 3, 4);
        detail.setAutoCreateRowSorter(false);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showDetail();
            }
        });
        period.setFont(Ui.BODY);
        period.addActionListener(e -> refresh());

        JPanel filter = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filter.setOpaque(false);
        filter.add(Ui.label("Período:", Ui.BOLD, Ui.TEXT));
        filter.add(period);
        chips.setOpaque(false);

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setOpaque(false);
        top.add(filter, BorderLayout.NORTH);
        top.add(chips, BorderLayout.CENTER);

        JPanel detailBox = new JPanel(new BorderLayout(0, 6));
        detailBox.setOpaque(false);
        detailBox.add(detailTitle, BorderLayout.NORTH);
        javax.swing.JScrollPane dsp = Ui.scroll(detail);
        dsp.setPreferredSize(new java.awt.Dimension(100, 150));
        detailBox.add(dsp, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 14));
        center.setOpaque(false);
        center.add(top, BorderLayout.NORTH);
        center.add(Ui.scroll(table), BorderLayout.CENTER);
        center.add(detailBox, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);
        refresh();
    }

    private boolean inPeriod(Sale s) {
        LocalDate d = s.getDate().toLocalDate();
        LocalDate today = LocalDate.now();
        return switch (period.getSelectedIndex()) {
            case 1 ->
                d.equals(today);
            case 2 ->
                !d.isBefore(today.minusDays(6));
            case 3 ->
                d.getMonth() == today.getMonth() && d.getYear() == today.getYear();
            default ->
                true;
        };
    }

    @Override
    void refresh() {
        shown = new ArrayList<>();
        for (Sale s : ctx.salesList()) {
            if (inPeriod(s)) {
                shown.add(s);
            }
        }
        model.setRowCount(0);
        BigDecimal sub = BigDecimal.ZERO;
        BigDecimal tax = BigDecimal.ZERO;
        BigDecimal tot = BigDecimal.ZERO;
        for (Sale s : shown) {
            sub = sub.add(s.subtotal());
            tax = tax.add(s.tax());
            tot = tot.add(s.total());
            model.addRow(new Object[]{"#" + s.getId(), s.getDate().format(DATE), s.getDate().format(TIME),
                s.getSeller() != null ? s.getSeller().getUsername() : "admin", AppContext.unitCount(s),
                Ui.money(s.subtotal()), Ui.money(s.tax()), Ui.money(s.total())});
        }
        chips.removeAll();
        chips.add(stat("Ventas", String.valueOf(shown.size()), Ui.BLUE));
        chips.add(stat("Subtotal", Ui.money(sub), Ui.SKY));
        chips.add(stat("IVA (15%)", Ui.money(tax), Ui.ORANGE));
        chips.add(stat("Total vendido", Ui.money(tot), Ui.GREEN));
        chips.revalidate();
        chips.repaint();
        detailModel.setRowCount(0);
        detailTitle.setText("Detalle de la venta seleccionada (haga clic en una fila)");
    }

    private JPanel stat(String name, String value, Color accent) {
        Ui.Card c = new Ui.Card(accent);
        c.setLayout(new BorderLayout());
        c.add(Ui.label(name, Ui.SMALL, Ui.MUTED), BorderLayout.NORTH);
        c.add(Ui.label(value, new java.awt.Font("Georgia", java.awt.Font.BOLD, 22), Ui.TEXT), BorderLayout.CENTER);
        return c;
    }

    private void showDetail() {
        int row = table.getSelectedRow();
        detailModel.setRowCount(0);
        if (row < 0) {
            return;
        }
        Sale s = shown.get(table.convertRowIndexToModel(row));
        detailTitle.setText("Detalle de la venta #" + s.getId() + " - " + s.getDate().format(DATE) + " " + s.getDate().format(TIME));
        for (SaleDetail d : AppContext.items(s)) {
            Product p = d.getProduct();
            detailModel.addRow(new Object[]{p.getName(), p.getCategory().getLabel(), d.getQuantity(),
                Ui.money(p.getPrice()), Ui.money(d.subtotal())});
        }
    }

    private void exportPdf() {
        File f = chooseFile("Reporte_de_ventas_" + LocalDate.now() + ".pdf", "pdf");
        if (f == null) {
            return;
        }
        try {
            writePdf(f);
            done(f);
        } catch (Exception ex) {
            fail(ex);
        }
    }

    void writePdf(File f) throws java.io.IOException {
        {
            PdfReport pdf = new PdfReport("Reporte de ventas",
                    period.getSelectedItem() + "  |  Usuario: " + ctx.user.getUsername() + " (" + ctx.role().getLabel() + ")", true);
            List<String[]> rows = new ArrayList<>();
            BigDecimal sub = BigDecimal.ZERO;
            BigDecimal tax = BigDecimal.ZERO;
            BigDecimal tot = BigDecimal.ZERO;
            int units = 0;
            for (Sale s : shown) {
                sub = sub.add(s.subtotal());
                tax = tax.add(s.tax());
                tot = tot.add(s.total());
                units += AppContext.unitCount(s);
                rows.add(new String[]{"#" + s.getId(), s.getDate().format(DATE), s.getDate().format(TIME),
                    s.getSeller() != null ? s.getSeller().getUsername() : "admin",
                    String.valueOf(AppContext.unitCount(s)), Ui.money(s.subtotal()), Ui.money(s.tax()), Ui.money(s.total())});
            }
            pdf.table(new String[]{"N° Venta", "Fecha", "Hora", "Vendedor", "Unidades", "Subtotal", "IVA 15%", "Total"},
                    new float[]{1, 1.3f, 1, 2, 1, 1.4f, 1.4f, 1.4f},
                    new boolean[]{false, false, false, false, true, true, true, true}, rows,
                    new String[]{"TOTAL", "", "", shown.size() + " ventas", String.valueOf(units),
                        Ui.money(sub), Ui.money(tax), Ui.money(tot)});
            pdf.heading("Detalle de productos vendidos");
            List<String[]> det = new ArrayList<>();
            for (Sale s : shown) {
                for (SaleDetail d : AppContext.items(s)) {
                    Product p = d.getProduct();
                    det.add(new String[]{"#" + s.getId(), s.getDate().format(DATE), p.getName(), p.getCategory().getLabel(),
                        String.valueOf(d.getQuantity()), Ui.money(p.getPrice()), Ui.money(d.subtotal())});
                }
            }
            pdf.table(new String[]{"N° Venta", "Fecha", "Producto", "Categoría", "Cantidad", "Precio unit.", "Subtotal"},
                    new float[]{1, 1.3f, 4, 1.6f, 1, 1.4f, 1.4f},
                    new boolean[]{false, false, false, false, true, true, true}, det, null);
            pdf.note("IVA aplicado: 15%. Valores en dólares (USD).");
            pdf.save(f);
        }
    }

    private void exportCsv() {
        File f = chooseFile("Reporte_de_ventas_" + LocalDate.now() + ".csv", "csv");
        if (f == null) {
            return;
        }
        try (java.io.PrintWriter w = new java.io.PrintWriter(f, java.nio.charset.StandardCharsets.UTF_8)) {
            w.write('﻿');
            w.println("N_Venta,Fecha,Hora,Vendedor,Unidades,Subtotal,IVA,Total");
            for (Sale s : shown) {
                w.println(String.format(Locale.US, "%d,%s,%s,%s,%d,%.2f,%.2f,%.2f", s.getId(), s.getDate().format(DATE),
                        s.getDate().format(TIME), s.getSeller().getUsername(), AppContext.unitCount(s),
                        s.subtotal(), s.tax(), s.total()));
            }
            done(f);
        } catch (Exception ex) {
            fail(ex);
        }
    }
}
