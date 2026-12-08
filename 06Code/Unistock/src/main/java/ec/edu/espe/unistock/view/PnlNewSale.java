package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.model.Sale;
import ec.edu.espe.unistock.model.SaleDetail;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 * Nueva venta: productos a la izquierda, carrito y totales a la derecha.
 */
class PnlNewSale extends Pnl {

    private final JTextField search = new JTextField(16);
    private final DefaultTableModel prodModel = new DefaultTableModel(
            new String[]{"Código", "Producto", "Detalle", "Precio", "Stock"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    private final JTable prodTable = new JTable(prodModel);
    private final DefaultTableModel cartModel = new DefaultTableModel(
            new String[]{"Producto", "Cant.", "P. unit.", "Subtotal"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    private final JTable cartTable = new JTable(cartModel);
    private final JSpinner qty = new JSpinner(new SpinnerNumberModel(1, 1, 9999, 1));
    private final JLabel title = Ui.label("Venta nueva", Ui.H2, Ui.NAVY);
    private final JLabel lSub = Ui.label("$0.00", Ui.BOLD, Ui.TEXT);
    private final JLabel lTax = Ui.label("$0.00", Ui.BOLD, Ui.TEXT);
    private final JLabel lTotal = Ui.label("$0.00", new java.awt.Font("Georgia", java.awt.Font.BOLD, 28), Ui.GREEN);
    private final JLabel msg = new JLabel(" ");
    private List<Product> shown = new ArrayList<>();
    private List<SaleDetail> cart = new ArrayList<>();
    private Sale sale;

    PnlNewSale(AppContext ctx) {
        super(ctx, "Nueva Venta", "Seleccione productos, indique la cantidad y confirme la venta");

        Ui.styleTable(prodTable, 3, 4);
        Ui.styleTable(cartTable, 1, 2, 3);
        prodTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        prodTable.getColumnModel().getColumn(1).setPreferredWidth(170);
        prodTable.getColumnModel().getColumn(2).setPreferredWidth(230);
        cartTable.setAutoCreateRowSorter(false);
        prodTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    addToCart();
                }
            }
        });
        search.setFont(Ui.BODY);
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                loadProducts();
            }

            public void removeUpdate(DocumentEvent e) {
                loadProducts();
            }

            public void changedUpdate(DocumentEvent e) {
                loadProducts();
            }
        });
        qty.setFont(Ui.BODY);
        qty.setPreferredSize(new Dimension(70, 34));

        // ---- izquierda: catálogo
        Ui.Card left = new Ui.Card(Ui.BLUE);
        left.setLayout(new BorderLayout(0, 10));
        JPanel lt = new JPanel(new BorderLayout());
        lt.setOpaque(false);
        lt.add(Ui.label("Productos disponibles", Ui.H2, Ui.NAVY), BorderLayout.WEST);
        JPanel sp = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        sp.setOpaque(false);
        sp.add(Ui.label("Buscar:", Ui.BOLD, Ui.TEXT));
        sp.add(search);
        lt.add(sp, BorderLayout.EAST);
        left.add(lt, BorderLayout.NORTH);
        left.add(Ui.scroll(prodTable), BorderLayout.CENTER);
        JPanel add = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        add.setOpaque(false);
        add.add(Ui.label("Cantidad:", Ui.BOLD, Ui.TEXT));
        add.add(qty);
        add.add(Ui.actionButton("Agregar al carrito", Ui.BLUE, this::addToCart));
        add.add(Ui.label("(o doble clic sobre el producto)", Ui.SMALL, Ui.MUTED));
        left.add(add, BorderLayout.SOUTH);

        // ---- derecha: carrito
        Ui.Card right = new Ui.Card(Ui.GOLD);
        right.setLayout(new BorderLayout(0, 10));
        JPanel rt = new JPanel(new BorderLayout());
        rt.setOpaque(false);
        rt.add(title, BorderLayout.WEST);
        rt.add(Ui.link("Quitar seleccionado", Ui.RED, this::removeSelected), BorderLayout.EAST);
        right.add(rt, BorderLayout.NORTH);
        right.add(Ui.scroll(cartTable), BorderLayout.CENTER);

        JPanel totals = new JPanel(new GridLayout(3, 2, 0, 4));
        totals.setOpaque(false);
        totals.add(Ui.label("Subtotal", Ui.BODY, Ui.MUTED));
        lSub.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totals.add(lSub);
        totals.add(Ui.label("IVA (15%)", Ui.BODY, Ui.MUTED));
        lTax.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totals.add(lTax);
        totals.add(Ui.label("TOTAL", Ui.H2, Ui.NAVY));
        lTotal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totals.add(lTotal);
        msg.setFont(Ui.BOLD);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        actions.setOpaque(false);
        actions.add(Ui.actionButton("Confirmar venta", Ui.GREEN, this::confirm));
        actions.add(Ui.link("Cancelar venta", Ui.MUTED, this::cancel));
        JPanel south = new JPanel(new BorderLayout(0, 8));
        south.setOpaque(false);
        south.add(totals, BorderLayout.NORTH);
        JPanel ms = new JPanel(new BorderLayout(0, 6));
        ms.setOpaque(false);
        ms.add(msg, BorderLayout.NORTH);
        ms.add(actions, BorderLayout.SOUTH);
        south.add(ms, BorderLayout.SOUTH);
        right.add(south, BorderLayout.SOUTH);
        right.setPreferredSize(new Dimension(400, 100));

        JPanel center = new JPanel(new BorderLayout(16, 0));
        center.setOpaque(false);
        center.add(left, BorderLayout.CENTER);
        center.add(right, BorderLayout.EAST);
        add(center, BorderLayout.CENTER);
        loadProducts();
    }

    private void loadProducts() {
        String q = search.getText().trim().toLowerCase();
        shown = new ArrayList<>();
        prodModel.setRowCount(0);
        for (Product p : ctx.productList()) {
            if (!q.isEmpty() && !p.getName().toLowerCase().contains(q) && !p.getDetails().toLowerCase().contains(q)) {
                continue;
            }
            shown.add(p);
            prodModel.addRow(new Object[]{p.getId(), p.getName(), p.getDetails(), Ui.money(p.getPrice()), p.getStock()});
        }
    }

    private void info(String text, boolean ok) {
        msg.setForeground(ok ? Ui.GREEN : Ui.RED);
        msg.setText(text);
    }

    private void addToCart() {
        int row = prodTable.getSelectedRow();
        if (row < 0) {
            info("Seleccione un producto de la lista.", false);
            return;
        }
        Product p = shown.get(prodTable.convertRowIndexToModel(row));
        int n = (Integer) qty.getValue();
        try {
            if (sale == null) {
                sale = ctx.sales.startSale(ctx.user);
                title.setText("Venta #" + sale.getId());
            }
            ctx.sales.addItem(sale, p.getId(), n);
            qty.setValue(1);
            info("Agregado: " + n + " × " + p.getName(), true);
            refreshCart();
        } catch (IllegalStateException | IllegalArgumentException ex) {
            info(ex.getMessage(), false);
        }
    }

    private void removeSelected() {
        int row = cartTable.getSelectedRow();
        if (row < 0 || sale == null) {
            info("Seleccione una línea del carrito.", false);
            return;
        }
        sale.removeItem(cart.get(row));
        refreshCart();
    }

    private void refreshCart() {
        cart = sale == null ? new ArrayList<>() : AppContext.items(sale);
        cartModel.setRowCount(0);
        for (SaleDetail d : cart) {
            cartModel.addRow(new Object[]{d.getProduct().getName(), d.getQuantity(),
                Ui.money(d.getProduct().getPrice()), Ui.money(d.subtotal())});
        }
        lSub.setText(sale == null ? "$0.00" : Ui.money(sale.subtotal()));
        lTax.setText(sale == null ? "$0.00" : Ui.money(sale.tax()));
        lTotal.setText(sale == null ? "$0.00" : Ui.money(sale.total()));
    }

    private void confirm() {
        if (sale == null || sale.isEmpty()) {
            info("El carrito está vacío.", false);
            return;
        }
        try {
            int id = sale.getId();
            String total = Ui.money(sale.total());
            ctx.sales.confirmSale(sale);
            sale = null;
            title.setText("Venta nueva");
            refreshCart();
            loadProducts();
            info("✔ Venta #" + id + " registrada. Total: " + total, true);
        } catch (IllegalStateException ex) {
            info(ex.getMessage(), false);
            loadProducts();
        }
    }

    private void cancel() {
        sale = null;
        title.setText("Venta nueva");
        refreshCart();
        info("Venta cancelada.", false);
    }

    @Override
    void refresh() {
    }
}
