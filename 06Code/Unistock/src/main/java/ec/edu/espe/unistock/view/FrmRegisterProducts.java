
package ec.edu.espe.unistock.view;
import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.service.ProductService;
import ec.edu.espe.unistock.service.StationeryService;
import ec.edu.espe.unistock.service.UniformService;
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
    private final UniformService uniformService;
    private final StationeryService stationeryService;
    private final ProductService productService;

    public FrmRegisterProducts() {
        initComponents();
        this.uniformService = new UniformService();
        this.stationeryService = new StationeryService();
        this.productService = new ProductService(uniformService, stationeryService);
        loadAllCatalogs();
    }
    private void loadAllCatalogs() {
        fillCombo(cmbSize, uniformService.getRegisteredSizes());
        fillCombo(cmbSchool, uniformService.getRegisteredSchools());
        fillCombo(cbmBrand, stationeryService.getRegisteredBrands());
        fillCombo(cbmStationeryType, stationeryService.getRegisteredTypes());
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

            Product saved = productService.registerUniform(name, price, stock, size, school);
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

            Product saved = productService.registerStationery(name, price, stock, brand, type);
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
        if (cmbSize.getItemCount() > 0) cmbSize.setSelectedIndex(0);
        if (cmbSchool.getItemCount() > 0) cmbSchool.setSelectedIndex(0);
    }

    private void clearStationeryForm() {
        txtStationeryName.setText("");
        txtStationeryPrice.setText("");
        txtStationeryStock.setText("");
        if (cbmBrand.getItemCount() > 0) cbmBrand.setSelectedIndex(0);
        if (cbmStationeryType.getItemCount() > 0) cbmStationeryType.setSelectedIndex(0);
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
        lblTitleUniform = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlCard.setBackground(new java.awt.Color(255, 255, 255));

        pnlUniform.setBackground(new java.awt.Color(255, 255, 255));

        lblUniformName.setText("Nombre");

        lblUniformPrice.setText("Precio");

        lblUniformStock.setText("Stock Inicial");

        lblSize.setText("Talla");

        lblSchool.setText("Institucion");

        cmbSize.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbSchool.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnUniformSave.setText("Save");
        btnUniformSave.addActionListener(this::btnUniformSaveActionPerformed);

        btnUniformCancel.setText("Cancel");
        btnUniformCancel.addActionListener(this::btnUniformCancelActionPerformed);

        javax.swing.GroupLayout pnlUniformLayout = new javax.swing.GroupLayout(pnlUniform);
        pnlUniform.setLayout(pnlUniformLayout);
        pnlUniformLayout.setHorizontalGroup(
            pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUniformLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlUniformLayout.createSequentialGroup()
                        .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUniformPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblSize, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUniformPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                        .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtUniformStock, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(lblUniformStock, javax.swing.GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE)
                                .addComponent(lblSchool, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(88, 88, 88))
                    .addGroup(pnlUniformLayout.createSequentialGroup()
                        .addComponent(btnUniformSave)
                        .addGap(61, 61, 61)
                        .addComponent(btnUniformCancel)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(txtUniformName)
                    .addGroup(pnlUniformLayout.createSequentialGroup()
                        .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUniformName, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlUniformLayout.createSequentialGroup()
                                .addComponent(cmbSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(44, 44, 44)
                                .addComponent(cmbSchool, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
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
                    .addComponent(lblUniformStock))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUniformPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUniformStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSchool)
                    .addComponent(lblSize))
                .addGap(18, 18, 18)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbSchool, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addGroup(pnlUniformLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUniformSave)
                    .addComponent(btnUniformCancel))
                .addContainerGap())
        );

        pnlCard.addTab("Uniforme", pnlUniform);

        pnlStationery.setBackground(new java.awt.Color(255, 255, 255));

        lblStationeryName.setText("Nombre");

        lblStationeryPrice.setText("Precio");

        lblStationeryStock.setText("Stock Inicial");

        lblBrand.setText("Marca");

        lblStationeryType.setText("Material");

        txtStationeryName.addActionListener(this::txtStationeryNameActionPerformed);

        cbmBrand.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbmStationeryType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnStationerySave.setText("Save");
        btnStationerySave.addActionListener(this::btnStationerySaveActionPerformed);

        btnStationeryCancel.setText("Cancel");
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
                                .addComponent(cbmBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                                .addComponent(cbmStationeryType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlStationeryLayout.createSequentialGroup()
                                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtStationeryPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblBrand, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblStationeryType, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtStationeryStock, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(87, 87, 87))
                    .addGroup(pnlStationeryLayout.createSequentialGroup()
                        .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnStationerySave)
                            .addComponent(lblStationeryName, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnStationeryCancel)
                        .addGap(84, 84, 84))
                    .addGroup(pnlStationeryLayout.createSequentialGroup()
                        .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtStationeryName, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlStationeryLayout.createSequentialGroup()
                                .addComponent(lblStationeryPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblStationeryStock, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(lblStationeryStock))
                .addGap(18, 18, 18)
                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtStationeryPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStationeryStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBrand)
                    .addComponent(lblStationeryType, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbmBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbmStationeryType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(pnlStationeryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnStationerySave)
                    .addComponent(btnStationeryCancel))
                .addContainerGap())
        );

        pnlCard.addTab("Papeleria", pnlStationery);

        lblTitleUniform.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitleUniform.setText("Registrar Productos");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlCard, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTitleUniform, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(66, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitleUniform, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlCard, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtStationeryNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStationeryNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStationeryNameActionPerformed

    private void btnUniformSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUniformSaveActionPerformed
        saveUniform();// TODO add your handling code here:
    }//GEN-LAST:event_btnUniformSaveActionPerformed

    private void btnUniformCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUniformCancelActionPerformed
        clearUniformForm();// TODO add your handling code here:
    }//GEN-LAST:event_btnUniformCancelActionPerformed

    private void btnStationerySaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStationerySaveActionPerformed
        saveStationery();// TODO add your handling code here:
    }//GEN-LAST:event_btnStationerySaveActionPerformed

    private void btnStationeryCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStationeryCancelActionPerformed
        clearStationeryForm();// TODO add your handling code here:
    }//GEN-LAST:event_btnStationeryCancelActionPerformed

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
