package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.model.Role;
import ec.edu.espe.unistock.model.Sale;
import ec.edu.espe.unistock.model.Uniform;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Resumen con indicadores y listas, adaptado al rol.
 */
class PnlDashboard extends Pnl {

    private final JPanel body = new JPanel(new BorderLayout(0, 16));

    PnlDashboard(AppContext ctx) {
        super(ctx, "Resumen", "Hola, " + ctx.user.getUsername() + "  ·  " + ctx.role().getLabel()
                + "  ·  " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        body.setOpaque(false);
        add(body, BorderLayout.CENTER);
        refresh();
    }

    private Ui.Card kpi(String title, String value, String hint, Color accent) {
        Ui.Card c = new Ui.Card(accent);
        c.setLayout(new BorderLayout(0, 2));
        c.add(Ui.label(title, Ui.H2, Ui.NAVY), BorderLayout.NORTH);
        c.add(Ui.label(value, Ui.BIG, Ui.TEXT), BorderLayout.CENTER);
        c.add(Ui.label(hint, Ui.SMALL, Ui.MUTED), BorderLayout.SOUTH);
        return c;
    }

    private Ui.Card listCard(String title, String[] cols, Object[][] rows, int... right) {
        Ui.Card c = new Ui.Card(null);
        c.setLayout(new BorderLayout(0, 10));
        c.add(Ui.label(title, Ui.H2, Ui.NAVY), BorderLayout.NORTH);
        DefaultTableModel m = new DefaultTableModel(rows, cols) {
            @Override
            public boolean isCellEditable(int r, int cc) {
                return false;
            }
        };
        JTable t = new JTable(m);
        Ui.styleTable(t, right);
        t.setAutoCreateRowSorter(false);
        t.setRowSelectionAllowed(false);
        c.add(Ui.scroll(t), BorderLayout.CENTER);
        return c;
    }

    @Override
    void refresh() {
        body.removeAll();
        List<Product> all = ctx.productList();
        int uniforms = 0;
        for (Product p : all) {
            if (p instanceof Uniform) {
                uniforms++;
            }
        }
        List<Product> low = ctx.lowStock();
        boolean customer = ctx.role() == Role.CUSTOMER;
        boolean admin = ctx.role() == Role.ADMINISTRATOR;

        JPanel kpis = new JPanel(new GridLayout(1, customer ? 3 : 4, 16, 0));
        kpis.setOpaque(false);
        kpis.add(kpi("Productos Registrados", String.valueOf(all.size()), "Uniformes: " + uniforms + "  ·  Papelería: " + (all.size() - uniforms), Ui.BLUE));
        if (customer) {
            kpis.add(kpi("Uniformes", String.valueOf(uniforms), "Disponibles en catálogo", Ui.SKY));
            kpis.add(kpi("Papelería", String.valueOf(all.size() - uniforms), "Disponibles en catálogo", Ui.GOLD));
        } else {
            List<Sale> sales = ctx.salesList();
            LocalDate today = LocalDate.now();
            int todayCount = 0;
            BigDecimal todayTotal = BigDecimal.ZERO;
            BigDecimal grand = BigDecimal.ZERO;
            for (Sale s : sales) {
                grand = grand.add(s.total());
                if (s.getDate().toLocalDate().equals(today)) {
                    todayCount++;
                    todayTotal = todayTotal.add(s.total());
                }
            }
            kpis.add(kpi("Ventas Hoy", String.valueOf(todayCount), "Total: " + Ui.money(todayTotal), Ui.GREEN));
            kpis.add(kpi("Stock Bajo (<" + AppContext.LOW_STOCK_LIMIT + ")", String.valueOf(low.size()),
                    low.isEmpty() ? "Todo en orden" : "Requieren reposición", low.isEmpty() ? Ui.GREEN : Ui.RED));
            kpis.add(kpi(admin ? "Ventas Totales" : "Mis Ventas", Ui.money(grand), sales.size() + " ventas registradas", Ui.GOLD));
        }
        body.add(kpis, BorderLayout.NORTH);

        JPanel lists = new JPanel(new GridLayout(1, 2, 16, 0));
        lists.setOpaque(false);
        if (customer) {
            int n = Math.min(10, all.size());
            Object[][] rows = new Object[n][];
            for (int i = 0; i < n; i++) {
                Product p = all.get(i);
                rows[i] = new Object[]{p.getName(), p.getCategory().getLabel(), Ui.money(p.getPrice())};
            }
            lists.add(listCard("Algunos productos", new String[]{"Producto", "Categoría", "Precio"}, rows, 2));
            Ui.Card info = new Ui.Card(null);
            info.setLayout(new BorderLayout());
            info.add(Ui.label("¿Cómo comprar?", Ui.H2, Ui.NAVY), BorderLayout.NORTH);
            javax.swing.JLabel l = new javax.swing.JLabel("<html><div style='width:300px;line-height:1.5'>"
                    + "Revise el catálogo en la sección <b>Catálogo</b> y acérquese a caja: un vendedor registrará su compra."
                    + "</div></html>");
            l.setFont(Ui.BODY);
            l.setForeground(Ui.TEXT);
            l.setVerticalAlignment(javax.swing.SwingConstants.TOP);
            info.add(l, BorderLayout.CENTER);
            lists.add(info);
        } else {
            int n = Math.min(8, low.size());
            Object[][] lowRows = new Object[n][];
            for (int i = 0; i < n; i++) {
                Product p = low.get(i);
                lowRows[i] = new Object[]{p.getName(), p.getStock(), AppContext.stockState(p.getStock())};
            }
            lists.add(listCard("Alertas de Stock Bajo", new String[]{"Producto", "Stock", "Estado"}, lowRows, 1));
            List<Sale> sales = ctx.salesList();
            int m = Math.min(8, sales.size());
            Object[][] saleRows = new Object[m][];
            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM HH:mm");
            for (int i = 0; i < m; i++) {
                Sale s = sales.get(i);
                saleRows[i] = new Object[]{"#" + s.getId(), s.getDate().format(f),
                    s.getSeller() != null ? s.getSeller().getUsername() : "admin", Ui.money(s.total())};
            }
            lists.add(listCard("Últimas Ventas", new String[]{"N°", "Fecha", "Vendedor", "Total"}, saleRows, 3));
        }
        body.add(lists, BorderLayout.CENTER);
        body.revalidate();
        body.repaint();
    }
}
