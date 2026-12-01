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
        fillCombo(cbmBrand, stationeryController.getRegisteredBrands());
        fillCombo(cbmStationeryType, stationeryController.getRegisteredTypes());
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
        String name = txtStationeryName.getText().trim();
        String rawPrice = txtStationeryPrice.getText().trim();
        String rawStock = txtStationeryStock.getText().trim();
        
        if (name.isEmpty() || rawPrice.isEmpty() || rawStock.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cbmBrand.getSelectedItem() == null || cbmStationeryType.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Registre primero marcas y materiales en Catálogos.", "Catálogo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            BigDecimal price = new BigDecimal(rawPrice);
            int stock = Integer.parseInt(rawStock);
            String brand = cbmBrand.getSelectedItem().toString();
            String type = cbmStationeryType.getSelectedItem().toString();
            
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
        txtStationeryName.setText("");
        txtStationeryPrice.setText("");
        txtStationeryStock.setText("");
        if (cbmBrand.getItemCount() > 0) {
            cbmBrand.setSelectedIndex(0);
        }
        if (cbmStationeryType.getItemCount() > 0) {
            cbmStationeryType.setSelectedIndex(0);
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

        pnlCard = new javax.swing.JTabbedPane();
        pnlStationery = new javax.swing.JPanel();
        lblStationeryName = new javax.swing.JLabel();
        lblStationeryPrice = new javax.swing.JLabel();
        lblStationeryStock = new javax.swing.JLabel();
        lblBrand = new javax.swing.JLabel();
        lblStationeryType = new javax.swing.JLabel();
        txtStationeryName = new javax.swing.JTextField();
        txtStationeryPrice = new javax.swing.JTextField();
        txtStationeryStock = new javax.swing.JTextField();
        cbmBrand = new javax.swing.JComboBox<>();
        cbmStationeryType = new javax.swing.JComboBox<>();
        btnStationerySave = new javax.swing.JButton();
        btnStationeryCancel = new javax.swing.JButton();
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
        lblTitleUniform = new javax.swing.JLabel();
        btnReturn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlCard.setBackground(new java.awt.Color(244, 246, 250));
        pnlCard.setForeground(new java.awt.Color(10, 35, 81));
        pnlCard.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N

        pnlStationery.setBackground(new java.awt.Color(10, 35, 81));

        lblStationeryName.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblStationeryName.setForeground(new java.awt.Color(255, 255, 255));
        lblStationeryName.setText("Nombre");

        lblStationeryPrice.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblStationeryPrice.setForeground(new java.awt.Color(255, 255, 255));
        lblStationeryPrice.setText("Precio");

        lblStationeryStock.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblStationeryStock.setForeground(new java.awt.Color(255, 255, 255));
        lblStationeryStock.setText("Stock Inicial");

        lblBrand.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblBrand.setForeground(new java.awt.Color(255, 255, 255));
        lblBrand.setText("Marca");

        lblStationeryType.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblStationeryType.setForeground(new java.awt.Color(255, 255, 255));
        lblStationeryType.setText("Material");

        txtStationeryName.addActionListener(this::txtStationeryNameActionPerformed);

        cbmBrand.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cbmBrand.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbmStationeryType.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cbmStationeryType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnStationerySave.setBackground(new java.awt.Color(25, 60, 125));
        btnStationerySave.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        btnStationerySave.setText("Guardar");
        btnStationerySave.addActionListener(this::btnStationerySaveActionPerformed);

        btnStationeryCancel.setBackground(new java.awt.Color(25, 60, 125));
        btnStationeryCancel.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        btnStationeryCancel.setText("Cancelar");
        btnStationeryCancel.addActionListener(this::btnStationeryCancelActionPerformed);

        javax.swing.GroupLayout pnlStationeryLayout = new javax.swing.GroupLayout(pnlStationery);
        pnlStationery.setLayout(pnlStationeryLayout);
        pnlStationeryLayout.setHorizontalGroup(
            pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStationeryLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlStationeryLayout.createSequentialGroup()
                        .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlStationeryLayout.createSequentialGroup()
                                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlStationeryLayout.createSequentialGroup()
                                        .addComponent(txtStationeryStock, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(223, 223, 223))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlStationeryLayout.createSequentialGroup()
                                        .addComponent(btnStationerySave)
                                        .addGap(18, 18, 18)))
                                .addComponent(btnStationeryCancel)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(pnlStationeryLayout.createSequentialGroup()
                                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtStationeryPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblStationeryStock, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(16, 327, Short.MAX_VALUE)))
                        .addGap(87, 87, 87))
                    .addGroup(pnlStationeryLayout.createSequentialGroup()
                        .addComponent(lblStationeryPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(94, 94, 94)
                        .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlStationeryLayout.createSequentialGroup()
                                .addComponent(cbmBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbmStationeryType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlStationeryLayout.createSequentialGroup()
                                .addComponent(lblBrand, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(64, 64, 64)
                                .addComponent(lblStationeryType, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(130, Short.MAX_VALUE))
                    .addGroup(pnlStationeryLayout.createSequentialGroup()
                        .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtStationeryName, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlStationeryLayout.createSequentialGroup()
                                .addComponent(lblStationeryName, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(84, 84, 84))))
        );
        pnlStationeryLayout.setVerticalGroup(
            pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStationeryLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(lblStationeryName)
                .addGap(18, 18, 18)
                .addComponent(txtStationeryName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStationeryPrice)
                    .addComponent(lblBrand)
                    .addComponent(lblStationeryType, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtStationeryPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbmBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbmStationeryType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblStationeryStock)
                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlStationeryLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(txtStationeryStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(55, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlStationeryLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnStationeryCancel)
                            .addComponent(btnStationerySave))
                        .addGap(15, 15, 15))))
        );

        pnlCard.addTab("Papeleria", pnlStationery);

        pnlUniform.setBackground(new java.awt.Color(10, 35, 81));

        lblUniformName.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblUniformName.setForeground(new java.awt.Color(255, 255, 255));
        lblUniformName.setText("Nombre");

        lblUniformPrice.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblUniformPrice.setForeground(new java.awt.Color(255, 255, 255));
        lblUniformPrice.setText("Precio");

        lblUniformStock.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblUniformStock.setForeground(new java.awt.Color(255, 255, 255));
        lblUniformStock.setText("Stock Inicial");

        lblSize.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblSize.setForeground(new java.awt.Color(255, 255, 255));
        lblSize.setText("Talla");

        lblSchool.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblSchool.setForeground(new java.awt.Color(255, 255, 255));
        lblSchool.setText("Institucion");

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

        pnlCard.addTab("Uniforme", pnlUniform);

        lblTitleUniform.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        lblTitleUniform.setText("Registrar Producto");

        btnReturn.setBackground(new java.awt.Color(25, 60, 125));
        btnReturn.setFont(new java.awt.Font("Georgia", 1, 18)); // NOI18N
        btnReturn.setForeground(new java.awt.Color(255, 255, 255));
        btnReturn.setText("Regresar");
        btnReturn.addActionListener(this::btnReturnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlCard, javax.swing.GroupLayout.PREFERRED_SIZE, 559, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTitleUniform, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReturn, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitleUniform, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlCard, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnReturn, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtStationeryNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStationeryNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStationeryNameActionPerformed

    private void btnUniformSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUniformSaveActionPerformed
        saveUniform();
    }//GEN-LAST:event_btnUniformSaveActionPerformed

    private void btnUniformCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUniformCancelActionPerformed
        clearUniformForm();
    }//GEN-LAST:event_btnUniformCancelActionPerformed

    private void btnStationerySaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStationerySaveActionPerformed
        saveStationery();
    }//GEN-LAST:event_btnStationerySaveActionPerformed

    private void btnStationeryCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStationeryCancelActionPerformed
        clearStationeryForm();
    }//GEN-LAST:event_btnStationeryCancelActionPerformed

    private void btnReturnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReturnActionPerformed
        FrmProducts frmProducts = new FrmProducts();
        this.setVisible(false);
        frmProducts.setVisible(true);
    }//GEN-LAST:event_btnReturnActionPerformed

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
    private javax.swing.JButton btnStationerySave;
    private javax.swing.JButton btnUniformCancel;
    private javax.swing.JButton btnUniformSave;
    private javax.swing.JComboBox<String> cbmBrand;
    private javax.swing.JComboBox<String> cbmStationeryType;
    private javax.swing.JComboBox<String> cmbSchool;
    private javax.swing.JComboBox<String> cmbSize;
    private javax.swing.JLabel lblBrand;
    private javax.swing.JLabel lblSchool;
    private javax.swing.JLabel lblSize;
    private javax.swing.JLabel lblStationeryName;
    private javax.swing.JLabel lblStationeryPrice;
    private javax.swing.JLabel lblStationeryStock;
    private javax.swing.JLabel lblStationeryType;
    private javax.swing.JLabel lblTitleUniform;
    private javax.swing.JLabel lblUniformName;
    private javax.swing.JLabel lblUniformPrice;
    private javax.swing.JLabel lblUniformStock;
    private javax.swing.JTabbedPane pnlCard;
    private javax.swing.JPanel pnlStationery;
    private javax.swing.JPanel pnlUniform;
    private javax.swing.JTextField txtStationeryName;
    private javax.swing.JTextField txtStationeryPrice;
    private javax.swing.JTextField txtStationeryStock;
    private javax.swing.JTextField txtUniformName;
    private javax.swing.JTextField txtUniformPrice;
    private javax.swing.JTextField txtUniformStock;
    // End of variables declaration//GEN-END:variables
}
