package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.controller.Session;
import ec.edu.espe.unistock.model.Role;
import ec.edu.espe.unistock.model.User;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class FrmUniStockApp extends JFrame {

    private final AppContext ctx;
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final Map<String, Ui.NavItem> nav = new LinkedHashMap<>();
    private Ui.NavItem productGroup;
    private JPanel productSub;
    private final Map<String, javax.swing.JComponent> panels = new LinkedHashMap<>();

    public FrmUniStockApp() {
        User user = Session.getCurrentUser();
        if (user == null) {
            this.ctx = null;
            java.awt.EventQueue.invokeLater(() -> {
                dispose();
                new FrmLogIn().setVisible(true);
            });
            return;
        }
        this.ctx = new AppContext(user);
        setTitle("UniStock - " + user.getUsername() + " (" + user.getRole().getLabel() + ")");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 620));
        setSize(1180, 720);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.add(sidebar(), BorderLayout.WEST);
        content.setBackground(Ui.BG);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);
        show("home");
    }

    private JPanel sidebar() {
        Role role = ctx.role();
        Ui.Gradient side = new Ui.Gradient(Ui.NAVY_DARK, Ui.NAVY);
        side.setPreferredSize(new Dimension(240, 100));
        side.setLayout(new BorderLayout());
        side.setBorder(BorderFactory.createEmptyBorder(26, 16, 18, 16));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        JLabel brand = Ui.label("UniStock", new Font("Georgia", Font.BOLD, 30), Color.WHITE);
        JLabel tag = Ui.label("Uniformes y Papelería", new Font("Georgia", Font.ITALIC, 12), Ui.GOLD);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        tag.setAlignmentX(Component.LEFT_ALIGNMENT);
        brand.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 0));
        tag.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 0));
        top.add(brand);
        top.add(tag);
        top.add(Box.createVerticalStrut(28));

        addPanel(top, "home", "Resumen", new PnlDashboard(ctx));
        if (role == Role.CUSTOMER) {
            addPanel(top, "products", "Catálogo", new PnlProducts(ctx));
        } else {
            JPanel sub = new JPanel();
            sub.setOpaque(false);
            sub.setLayout(new BoxLayout(sub, BoxLayout.Y_AXIS));
            sub.setAlignmentX(Component.LEFT_ALIGNMENT);
            sub.setVisible(false);
            productGroup = new Ui.NavItem("Productos", () -> toggleProducts());
            productGroup.setExpandable(false);
            productGroup.setAlignmentX(Component.LEFT_ALIGNMENT);
            productSub = sub;
            top.add(productGroup);
            top.add(sub);
            top.add(Box.createVerticalStrut(4));
            addPanel(sub, "products", "Ver productos", new PnlProducts(ctx), 36);
            if (role.canManageProducts()) {
                addEmbedded(sub, "register", "Registrar producto", 36);
            }
        }
        if (role.canRegisterSales()) {
            addEmbedded(top, "newsale", "Nueva Venta", 18);
            addPanel(top, "sales", role == Role.ADMINISTRATOR ? "Ventas" : "Mis Ventas", new PnlSales(ctx));
            addPanel(top, "low", "Stock Bajo", new PnlLowStock(ctx));
        }
        if (role == Role.ADMINISTRATOR) {
            addEmbedded(top, "catalogs", "Catálogos", 18);
            addEmbedded(top, "users", "Usuarios", 18);
        }
        side.add(top, BorderLayout.NORTH);

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        JPanel who = new JPanel(new BorderLayout(10, 0));
        who.setOpaque(false);
        who.setBorder(BorderFactory.createEmptyBorder(0, 6, 8, 0));
        who.add(new Ui.Avatar(ctx.user.getUsername()), BorderLayout.WEST);
        JPanel names = new JPanel(new java.awt.GridLayout(2, 1));
        names.setOpaque(false);
        names.add(Ui.label(ctx.user.getUsername(), Ui.BOLD, Color.WHITE));
        names.add(Ui.label(role.getLabel(), Ui.SMALL, new Color(160, 184, 220)));
        who.add(names, BorderLayout.CENTER);
        who.setAlignmentX(Component.LEFT_ALIGNMENT);
        bottom.add(who);
        Ui.NavItem out = new Ui.NavItem("Cerrar sesión", this::logout);
        out.setAlignmentX(Component.LEFT_ALIGNMENT);
        bottom.add(out);
        bottom.add(Box.createVerticalStrut(4));

        Ui.NavItem exit = new Ui.NavItem("Salir", this::exitApp);
        exit.setAlignmentX(Component.LEFT_ALIGNMENT);
        bottom.add(exit);

        side.add(bottom, BorderLayout.SOUTH);
        return side;
    }

    private void addPanel(JPanel menu, String key, String label, Pnl panel) {
        addPanel(menu, key, label, panel, 18);
    }

    private void addPanel(JPanel menu, String key, String label, Pnl panel, int indent) {
        Ui.NavItem item = new Ui.NavItem(label, () -> show(key));
        item.setIndent(indent);
        item.setAlignmentX(Component.LEFT_ALIGNMENT);
        menu.add(item);
        menu.add(Box.createVerticalStrut(4));
        nav.put(key, item);
        panels.put(key, panel);
        content.add(panel, key);
    }

    private void addEmbedded(JPanel menu, String key, String label, int indent) {
        Ui.NavItem item = new Ui.NavItem(label, () -> show(key));
        item.setIndent(indent);
        item.setAlignmentX(Component.LEFT_ALIGNMENT);
        menu.add(item);
        menu.add(Box.createVerticalStrut(4));
        nav.put(key, item);
    }

    private void toggleProducts() {
        if (productSub.isVisible()) {
            setProductsOpen(false);
        } else {
            show("products");
        }
    }

    private void setProductsOpen(boolean open) {
        if (productSub != null) {
            productSub.setVisible(open);
            productGroup.setExpandable(open);
            productSub.getParent().revalidate();
        }
    }

    private JComponent buildEmbedded(String key) {
        switch (key) {
            case "newsale":
                return new PnlNewSale(ctx);
            case "register":
                return new PnlRegister(ctx);
            default:
                break;
        }
        JFrame frame;
        if (key.equals("catalogs")) {
            FrmCatalog f = new FrmCatalog();
            f.embed(() -> show("home"));
            frame = f;
        } else {
            FrmUsers f = new FrmUsers();
            f.embed(() -> show("home"));
            frame = f;
        }
        frame.getContentPane().setBackground(Ui.BG);
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(frame.getContentPane());
        sp.setBorder(null);
        sp.getViewport().setBackground(Ui.BG);
        sp.getVerticalScrollBar().setUnitIncrement(16);
        return sp;
    }

    private void show(String key) {
        boolean embedded = key.equals("newsale") || key.equals("catalogs") || key.equals("users") || key.equals("register");
        if (embedded && !allowed(key)) {
            return;
        }
        ctx.reload();
        if (embedded) {
            JComponent old = panels.remove(key);
            if (old != null) {
                content.remove(old);
            }
            JComponent p = buildEmbedded(key);
            panels.put(key, p);
            content.add(p, key);
        } else if (panels.get(key) instanceof Pnl p) {
            p.refresh();
        }
        cards.show(content, key);
        nav.forEach((k, v) -> v.setSelected(k.equals(key)));
        if (productSub != null) {
            setProductsOpen(key.equals("products") || key.equals("register") || productSub.isVisible() && !isTopLevelOther(key));
        }
    }

    private boolean isTopLevelOther(String key) {
        return !(key.equals("products") || key.equals("register"));
    }

    private boolean allowed(String key) {
        return switch (key) {
            case "newsale" ->
                ctx.role().canRegisterSales();
            case "register" ->
                ctx.role().canManageProducts();
            default ->
                ctx.role() == Role.ADMINISTRATOR;
        };
    }

    private void logout() {
        Session.logout();
        dispose();
        new FrmLogIn().setVisible(true);
    }

    private void exitApp() {
        int opt = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que desea salir de UniStock?",
                "Salir del sistema",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE
        );
        if (opt == javax.swing.JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        UiBoot.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new FrmLogIn().setVisible(true));
    }
}
