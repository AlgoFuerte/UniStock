package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.controller.ProductController;
import ec.edu.espe.unistock.controller.StationeryController;
import ec.edu.espe.unistock.controller.UniformController;
import ec.edu.espe.unistock.model.Product;

import ec.edu.espe.unistock.structure.SimpleList;
import java.math.BigDecimal;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

/**
 *
 * @author Leslye Cuichan, Byte & Fabric Devs, @eESPE
 */
public class FrmRegisterProducts extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmRegisterProducts.class.getName());

    /**
     * Creates new form FrmRegisterProducts
     */
    private final UniformController uniformController;
    private final StationeryController stationeryController;
    private final ProductController productController;

    public FrmRegisterProducts() {
        initComponents();
        this.uniformController = new UniformController();
        this.stationeryController = new StationeryController();
        this.productController = new ProductController(uniformController, stationeryController);
        loadAllCatalogs();
    }

    private void loadAllCatalogs() {
        fillCombo(cmbSize, uniformController.getRegisteredSizes());
        fillCombo(cmbSchool, uniformController.getRegisteredSchools());
        fillCombo(cbmBrand1, stationeryController.getRegisteredBrands());
        fillCombo(cbmStationeryType1, stationeryController.getRegisteredTypes());
    }

    private void fillCombo(JComboBox<String> combo, SimpleList<String> list) {
        combo.removeAllItems();
        if (list == null) {
            return;
        }
        list.resetIteration();
        while (list.hasNext()) {
            combo.addItem(list.next());
        }
    }

    private void saveUniform() {
        String name = txtUniformName.getText().trim();
        String rawPrice = txtUniformPrice.getText().trim();
        String rawStock = txtUniformStock.getText().trim();

        if (name.isEmpty() || rawPrice.isEmpty() || rawStock.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cmbSize.getSelectedItem() == null || cmbSchool.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Registre primero tallas y colegios en Catálogos.", "Catálogo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            BigDecimal price = new BigDecimal(rawPrice);
            int stock = Integer.parseInt(rawStock);
            String size = cmbSize.getSelectedItem().toString();
            String school = cmbSchool.getSelectedItem().toString();

            Product saved = productController.registerUniform(name, price, stock, size, school);
            if (saved != null) {
                JOptionPane.showMessageDialog(this, "Uniforme guardado:\n" + saved, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                clearUniformForm();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio o stock inválido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveStationery() {
        String name = txtStationeryName1.getText().trim();
        String rawPrice = txtStationeryPrice1.getText().trim();
        String rawStock = txtStationeryStock1.getText().trim();

        if (name.isEmpty() || rawPrice.isEmpty() || rawStock.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cbmBrand1.getSelectedItem() == null || cbmStationeryType1.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Registre primero marcas y materiales en Catálogos.", "Catálogo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            BigDecimal price = new BigDecimal(rawPrice);
            int stock = Integer.parseInt(rawStock);
            String brand = cbmBrand1.getSelectedItem().toString();
            String type = cbmStationeryType1.getSelectedItem().toString();

            Product saved = productController.registerStationery(name, price, stock, brand, type);
            if (saved != null) {
                JOptionPane.showMessageDialog(this, "Papelería guardada:\n" + saved, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                clearStationeryForm();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio o stock inválido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearUniformForm() {
        txtUniformName.setText("");
        txtUniformPrice.setText("");
        txtUniformStock.setText("");
        if (cmbSize.getItemCount() > 0) {
            cmbSize.setSelectedIndex(0);
        }
        if (cmbSchool.getItemCount() > 0) {
            cmbSchool.setSelectedIndex(0);
        }
    }

    private void clearStationeryForm() {
        txtStationeryName1.setText("");
        txtStationeryPrice1.setText("");
        txtStationeryStock1.setText("");
        if (cbmBrand1.getItemCount() > 0) {
            cbmBrand1.setSelectedIndex(0);
        }
        if (cbmStationeryType1.getItemCount() > 0) {
            cbmStationeryType1.setSelectedIndex(0);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlRegisterProduct = new javax.swing.JPanel();
        lblTitleUniform = new javax.swing.JLabel();
        pnlCard1 = new javax.swing.JTabbedPane();
        pnlStationery1 = new javax.swing.JPanel();
        lblStationeryName1 = new javax.swing.JLabel();
        lblStationeryPrice1 = new javax.swing.JLabel();
        lblStationeryStock1 = new javax.swing.JLabel();
        lblBrand1 = new javax.swing.JLabel();
        lblStationeryType1 = new javax.swing.JLabel();
        txtStationeryName1 = new javax.swing.JTextField();
        txtStationeryPrice1 = new javax.swing.JTextField();
        txtStationeryStock1 = new javax.swing.JTextField();
        cbmBrand1 = new javax.swing.JComboBox<>();
        cbmStationeryType1 = new javax.swing.JComboBox<>();
        btnStationerySave1 = new javax.swing.JButton();
        btnStationeryCancel1 = new javax.swing.JButton();
        pnlUniform = new javax.swing.JPanel();
        lblUniformName = new javax.swing.JLabel();
        lblUniformPrice = new javax.swing.JLabel();
        lblUniformStock = new javax.swing.JLabel();
        lblSize = new javax.swing.JLabel();
        lblSchool = new javax.swing.JLabel();
        txtUniformPrice = new javax.swing.JTextField();
        txtUniformStock = new javax.swing.JTextField();
        txtUniformName = new javax.swing.JTextField();
        cmbSize = new javax.swing.JComboBox<>();
        cmbSchool = new javax.swing.JComboBox<>();
        btnUniformSave = new javax.swing.JButton();
        btnUniformCancel = new javax.swing.JButton();
        btnReturn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(250, 252, 255));

        pnlRegisterProduct.setBackground(new java.awt.Color(232, 241, 248));

        lblTitleUniform.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        lblTitleUniform.setText("Registrar Producto");

        pnlCard1.setBackground(new java.awt.Color(255, 255, 255));
        pnlCard1.setForeground(new java.awt.Color(10, 35, 81));
        pnlCard1.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N

        pnlStationery1.setBackground(new java.awt.Color(255, 255, 255));

        lblStationeryName1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblStationeryName1.setForeground(new java.awt.Color(15, 23, 42));
        lblStationeryName1.setText("Nombre");

        lblStationeryPrice1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblStationeryPrice1.setForeground(new java.awt.Color(15, 23, 42));
        lblStationeryPrice1.setText("Precio");

        lblStationeryStock1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblStationeryStock1.setForeground(new java.awt.Color(15, 23, 42));
        lblStationeryStock1.setText("Stock Inicial");

        lblBrand1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblBrand1.setForeground(new java.awt.Color(15, 23, 42));
        lblBrand1.setText("Marca");

        lblStationeryType1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblStationeryType1.setForeground(new java.awt.Color(15, 23, 42));
        lblStationeryType1.setText("Material");

        txtStationeryName1.addActionListener(this::txtStationeryNameActionPerformed);

        cbmBrand1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cbmBrand1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbmStationeryType1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cbmStationeryType1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnStationerySave1.setBackground(new java.awt.Color(25, 60, 125));
        btnStationerySave1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        btnStationerySave1.setForeground(new java.awt.Color(255, 255, 255));
        btnStationerySave1.setText("Guardar");
        btnStationerySave1.addActionListener(this::btnStationerySaveActionPerformed);

        btnStationeryCancel1.setBackground(new java.awt.Color(25, 60, 125));
        btnStationeryCancel1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        btnStationeryCancel1.setForeground(new java.awt.Color(255, 255, 255));
        btnStationeryCancel1.setText("Cancelar");
        btnStationeryCancel1.addActionListener(this::btnStationeryCancelActionPerformed);

        javax.swing.GroupLayout pnlStationery1Layout = new javax.swing.GroupLayout(pnlStationery1);
        pnlStationery1.setLayout(pnlStationery1Layout);
        pnlStationery1Layout.setHorizontalGroup(
            pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStationery1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlStationery1Layout.createSequentialGroup()
                        .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlStationery1Layout.createSequentialGroup()
                                .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlStationery1Layout.createSequentialGroup()
                                        .addComponent(txtStationeryStock1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(223, 223, 223))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlStationery1Layout.createSequentialGroup()
                                        .addComponent(btnStationerySave1)
                                        .addGap(18, 18, 18)))
                                .addComponent(btnStationeryCancel1)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(pnlStationery1Layout.createSequentialGroup()
                                .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtStationeryPrice1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblStationeryStock1, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(16, 327, Short.MAX_VALUE)))
                        .addGap(87, 87, 87))
                    .addGroup(pnlStationery1Layout.createSequentialGroup()
                        .addComponent(lblStationeryPrice1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(94, 94, 94)
                        .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlStationery1Layout.createSequentialGroup()
                                .addComponent(cbmBrand1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbmStationeryType1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlStationery1Layout.createSequentialGroup()
                                .addComponent(lblBrand1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(64, 64, 64)
                                .addComponent(lblStationeryType1, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(130, Short.MAX_VALUE))
                    .addGroup(pnlStationery1Layout.createSequentialGroup()
                        .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtStationeryName1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlStationery1Layout.createSequentialGroup()
                                .addComponent(lblStationeryName1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(84, 84, 84))))
        );
        pnlStationery1Layout.setVerticalGroup(
            pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStationery1Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(lblStationeryName1)
                .addGap(18, 18, 18)
                .addComponent(txtStationeryName1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStationeryPrice1)
                    .addComponent(lblBrand1)
                    .addComponent(lblStationeryType1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbmBrand1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtStationeryPrice1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbmStationeryType1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblStationeryStock1)
                .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlStationery1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(txtStationeryStock1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(55, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlStationery1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlStationery1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnStationeryCancel1)
                            .addComponent(btnStationerySave1))
                        .addGap(15, 15, 15))))
        );

        pnlCard1.addTab("Papeleria", pnlStationery1);

        pnlUniform.setBackground(new java.awt.Color(255, 255, 255));
        pnlUniform.setForeground(new java.awt.Color(15, 23, 42));

        lblUniformName.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblUniformName.setForeground(new java.awt.Color(15, 23, 42));
        lblUniformName.setText("Nombre");

        lblUniformPrice.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblUniformPrice.setForeground(new java.awt.Color(15, 23, 42));
        lblUniformPrice.setText("Precio");

        lblUniformStock.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblUniformStock.setForeground(new java.awt.Color(15, 23, 42));
        lblUniformStock.setText("Stock Inicial");

        lblSize.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblSize.setForeground(new java.awt.Color(15, 23, 42));
        lblSize.setText("Talla");

        lblSchool.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblSchool.setForeground(new java.awt.Color(15, 23, 42));
        lblSchool.setText("Institución");

        cmbSize.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cmbSize.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbSchool.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cmbSchool.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnUniformSave.setBackground(new java.awt.Color(25, 60, 125));
        btnUniformSave.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        btnUniformSave.setText("Guardar");
        btnUniformSave.addActionListener(this::btnUniformSaveActionPerformed);

        btnUniformCancel.setBackground(new java.awt.Color(25, 60, 125));
        btnUniformCancel.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        btnUniformCancel.setText("Cancelar");
        btnUniformCancel.addActionListener(this::btnUniformCancelActionPerformed);

        javax.swing.GroupLayout pnlUniformLayout = new javax.swing.GroupLayout(pnlUniform);
        pnlUniform.setLayout(pnlUniformLayout);
        pnlUniformLayout.setHorizontalGroup(
            pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUniformLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlUniformLayout.createSequentialGroup()
                        .addComponent(lblUniformStock, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(450, 450, 450))
                    .addGroup(pnlUniformLayout.createSequentialGroup()
                        .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtUniformStock, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblUniformName, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlUniformLayout.createSequentialGroup()
                                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlUniformLayout.createSequentialGroup()
                                        .addComponent(lblUniformPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(150, 150, 150)
                                        .addComponent(lblSize, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnlUniformLayout.createSequentialGroup()
                                        .addComponent(txtUniformPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(74, 74, 74)
                                        .addComponent(cmbSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(97, 97, 97)
                                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbSchool, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblSchool, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(pnlUniformLayout.createSequentialGroup()
                                .addGap(205, 205, 205)
                                .addComponent(btnUniformSave, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnUniformCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtUniformName, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        pnlUniformLayout.setVerticalGroup(
            pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUniformLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblUniformName)
                .addGap(19, 19, 19)
                .addComponent(txtUniformName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUniformPrice)
                    .addComponent(lblSize)
                    .addComponent(lblSchool))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUniformPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbSchool, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                .addComponent(lblUniformStock)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUniformStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUniformSave)
                    .addComponent(btnUniformCancel))
                .addGap(17, 17, 17))
        );

        pnlCard1.addTab("Uniforme", pnlUniform);

        btnReturn.setBackground(new java.awt.Color(25, 60, 125));
        btnReturn.setFont(new java.awt.Font("Georgia", 1, 18)); // NOI18N
        btnReturn.setForeground(new java.awt.Color(255, 255, 255));
        btnReturn.setText("Regresar");
        btnReturn.addActionListener(this::btnReturnActionPerformed);

        javax.swing.GroupLayout pnlRegisterProductLayout = new javax.swing.GroupLayout(pnlRegisterProduct);
        pnlRegisterProduct.setLayout(pnlRegisterProductLayout);
        pnlRegisterProductLayout.setHorizontalGroup(
            pnlRegisterProductLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRegisterProductLayout.createSequentialGroup()
                .addGroup(pnlRegisterProductLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlRegisterProductLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(pnlRegisterProductLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnlCard1, javax.swing.GroupLayout.PREFERRED_SIZE, 559, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTitleUniform, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlRegisterProductLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(btnReturn, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        pnlRegisterProductLayout.setVerticalGroup(
            pnlRegisterProductLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRegisterProductLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitleUniform, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlCard1, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnReturn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(40, 40, 40))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlRegisterProduct, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlRegisterProduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnReturnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReturnActionPerformed
        FrmProducts frmProducts = new FrmProducts();
        this.setVisible(false);
        frmProducts.setVisible(true);
    }//GEN-LAST:event_btnReturnActionPerformed

    private void btnUniformCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUniformCancelActionPerformed
        clearUniformForm();
    }//GEN-LAST:event_btnUniformCancelActionPerformed

    private void btnUniformSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUniformSaveActionPerformed
        saveUniform();
    }//GEN-LAST:event_btnUniformSaveActionPerformed

    private void btnStationeryCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStationeryCancelActionPerformed
        clearStationeryForm();
    }//GEN-LAST:event_btnStationeryCancelActionPerformed

    private void btnStationerySaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStationerySaveActionPerformed
        saveStationery();
    }//GEN-LAST:event_btnStationerySaveActionPerformed

    private void txtStationeryNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStationeryNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStationeryNameActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmRegisterProducts().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnReturn;
    private javax.swing.JButton btnStationeryCancel;
    private javax.swing.JButton btnStationeryCancel1;
    private javax.swing.JButton btnStationerySave;
    private javax.swing.JButton btnStationerySave1;
    private javax.swing.JButton btnUniformCancel;
    private javax.swing.JButton btnUniformSave;
    private javax.swing.JComboBox<String> cbmBrand;
    private javax.swing.JComboBox<String> cbmBrand1;
    private javax.swing.JComboBox<String> cbmStationeryType;
    private javax.swing.JComboBox<String> cbmStationeryType1;
    private javax.swing.JComboBox<String> cmbSchool;
    private javax.swing.JComboBox<String> cmbSize;
    private javax.swing.JLabel lblBrand;
    private javax.swing.JLabel lblBrand1;
    private javax.swing.JLabel lblSchool;
    private javax.swing.JLabel lblSize;
    private javax.swing.JLabel lblStationeryName;
    private javax.swing.JLabel lblStationeryName1;
    private javax.swing.JLabel lblStationeryPrice;
    private javax.swing.JLabel lblStationeryPrice1;
    private javax.swing.JLabel lblStationeryStock;
    private javax.swing.JLabel lblStationeryStock1;
    private javax.swing.JLabel lblStationeryType;
    private javax.swing.JLabel lblStationeryType1;
    private javax.swing.JLabel lblTitleUniform;
    private javax.swing.JLabel lblUniformName;
    private javax.swing.JLabel lblUniformPrice;
    private javax.swing.JLabel lblUniformStock;
    private javax.swing.JTabbedPane pnlCard;
    private javax.swing.JTabbedPane pnlCard1;
    private javax.swing.JPanel pnlRegisterProduct;
    private javax.swing.JPanel pnlStationery;
    private javax.swing.JPanel pnlStationery1;
    private javax.swing.JPanel pnlUniform;
    private javax.swing.JTextField txtStationeryName;
    private javax.swing.JTextField txtStationeryName1;
    private javax.swing.JTextField txtStationeryPrice;
    private javax.swing.JTextField txtStationeryPrice1;
    private javax.swing.JTextField txtStationeryStock;
    private javax.swing.JTextField txtStationeryStock1;
    private javax.swing.JTextField txtUniformName;
    private javax.swing.JTextField txtUniformPrice;
    private javax.swing.JTextField txtUniformStock;
    // End of variables declaration//GEN-END:variables
}
