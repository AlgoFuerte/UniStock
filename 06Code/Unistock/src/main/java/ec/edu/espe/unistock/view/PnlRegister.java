package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.structure.SimpleList;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Registro de productos (uniformes y papelería) con formulario propio dentro de
 * la ventana principal.
 */
class PnlRegister extends Pnl {

    private final JComboBox<String> type = new JComboBox<>(new String[]{"Uniforme", "Papelería"});
    private final JTextField name = new JTextField(22);
    private final JTextField price = new JTextField(10);
    private final JTextField stock = new JTextField(10);
    private final JComboBox<String> size = new JComboBox<>();
    private final JComboBox<String> school = new JComboBox<>();
    private final JComboBox<String> brand = new JComboBox<>();
    private final JComboBox<String> kind = new JComboBox<>();
    private final JPanel extra = new JPanel(new CardLayout());
    private final JLabel msg = new JLabel(" ");

    PnlRegister(AppContext ctx) {
        super(ctx, "Registrar producto", "Agregue uniformes o artículos de papelería al inventario");
        fill(size, ctx.uniforms.getRegisteredSizes());
        fill(school, ctx.uniforms.getRegisteredSchools());
        fill(brand, ctx.stationery.getRegisteredBrands());
        fill(kind, ctx.stationery.getRegisteredTypes());

        Ui.Card card = new Ui.Card(Ui.GOLD);
        card.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 6, 8, 14);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;
        row = addRow(card, c, row, "Tipo de producto", type);
        row = addRow(card, c, row, "Nombre", name);
        row = addRow(card, c, row, "Precio (USD)", price);
        row = addRow(card, c, row, "Stock inicial", stock);

        JPanel uni = new JPanel(new GridBagLayout());
        uni.setOpaque(false);
        GridBagConstraints u = (GridBagConstraints) c.clone();
        addRow(uni, u, 0, "Talla", size);
        addRow(uni, u, 1, "Institución", school);
        JPanel sta = new JPanel(new GridBagLayout());
        sta.setOpaque(false);
        GridBagConstraints t = (GridBagConstraints) c.clone();
        addRow(sta, t, 0, "Marca", brand);
        addRow(sta, t, 1, "Material / tipo", kind);
        extra.setOpaque(false);
        extra.add(uni, "0");
        extra.add(sta, "1");
        c.gridx = 0;
        c.gridy = row++;
        c.gridwidth = 2;
        card.add(extra, c);
        type.addActionListener(e -> ((CardLayout) extra.getLayout()).show(extra, String.valueOf(type.getSelectedIndex())));

        msg.setFont(Ui.BOLD);
        c.gridy = row++;
        card.add(msg, c);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        buttons.setOpaque(false);
        buttons.add(Ui.actionButton("Guardar producto", Ui.GREEN, this::save));
        buttons.add(Ui.link("Limpiar", Ui.MUTED, this::clear));
        c.gridy = row;
        card.add(buttons, c);

        for (JTextField f : new JTextField[]{name, price, stock}) {
            f.setFont(Ui.BODY);
            f.setPreferredSize(new Dimension(f.getPreferredSize().width, 32));
        }
        for (JComboBox<String> b : java.util.List.of(type, size, school, brand, kind)) {
            b.setFont(Ui.BODY);
            b.setPreferredSize(new Dimension(220, 32));
        }

        JPanel wrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        wrap.setOpaque(false);
        wrap.add(card);
        add(wrap, BorderLayout.CENTER);
    }

    private int addRow(JPanel p, GridBagConstraints c, int row, String label, java.awt.Component field) {
        c.gridwidth = 1;
        c.gridx = 0;
        c.gridy = row;
        c.weightx = 0;
        p.add(Ui.label(label, Ui.BOLD, Ui.TEXT), c);
        c.gridx = 1;
        p.add(field, c);
        return row + 1;
    }

    private static void fill(JComboBox<String> combo, SimpleList<String> list) {
        combo.removeAllItems();
        if (list == null) {
            return;
        }
        list.resetIteration();
        while (list.hasNext()) {
            combo.addItem(list.next());
        }
    }

    private void error(String text) {
        msg.setForeground(Ui.RED);
        msg.setText(text);
    }

    private void save() {
        String n = name.getText().trim();
        if (n.isEmpty() || price.getText().isBlank() || stock.getText().isBlank()) {
            error("Complete nombre, precio y stock.");
            return;
        }
        try {
            BigDecimal p = new BigDecimal(price.getText().trim().replace(',', '.'));
            int s = Integer.parseInt(stock.getText().trim());
            if (type.getSelectedIndex() == 0) {
                if (size.getSelectedItem() == null || school.getSelectedItem() == null) {
                    error("Registre primero tallas e instituciones en Catálogos (administrador).");
                    return;
                }
                ctx.products.registerUniform(n, p, s, size.getSelectedItem().toString(), school.getSelectedItem().toString());
            } else {
                if (brand.getSelectedItem() == null || kind.getSelectedItem() == null) {
                    error("Registre primero marcas y materiales en Catálogos (administrador).");
                    return;
                }
                ctx.products.registerStationery(n, p, s, brand.getSelectedItem().toString(), kind.getSelectedItem().toString());
            }
            clear();
            msg.setForeground(Ui.GREEN);
            msg.setText("✔ Producto \"" + n + "\" guardado correctamente.");
        } catch (NumberFormatException ex) {
            error("Precio o stock inválido.");
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        }
    }

    private void clear() {
        name.setText("");
        price.setText("");
        stock.setText("");
        msg.setText(" ");
    }

    @Override
    void refresh() {
    }
}
