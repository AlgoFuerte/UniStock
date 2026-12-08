/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ec.edu.espe.unistock.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 *
 * @author Leslye Cuichan, Byte & Fabric Devs, @eESPE
 */
public class FrmCatalog extends javax.swing.JFrame {

    private final ec.edu.espe.unistock.controller.CatalogController catalogController = new ec.edu.espe.unistock.controller.CatalogController();
    private final javax.swing.DefaultListModel<String> listModel = new javax.swing.DefaultListModel<>();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmCatalog.class.getName());
    private static final Color BACKGROUND_COLOR = new Color(240, 245, 250);
    private static final Color PRIMARY_NAVY = new Color(10, 35, 81);
    private static final Color TEXT_DARK = new Color(15, 23, 42);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);
    private static final Color BORDER_SUBTLE = new Color(218, 226, 236);
    private static final Color DANGER_RED = new Color(220, 38, 38);

    public FrmCatalog() {
        initComponents();
        setupResponsiveLayout();
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        lstInv.setModel(listModel);
        lstInv.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loadCatalogData();
    }

    private void setupResponsiveLayout() {
        jPanel5.removeAll();
        jPanel5.setBackground(BACKGROUND_COLOR);
        jPanel5.setLayout(new BorderLayout(24, 24));
        jPanel5.setBorder(new EmptyBorder(28, 32, 32, 32));

        jPanel5.add(buildHeaderPanel(), BorderLayout.NORTH);
        jPanel5.add(buildContentGrid(), BorderLayout.CENTER);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(jPanel5, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private JPanel buildHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JPanel titleContainer = new JPanel(new GridBagLayout());
        titleContainer.setOpaque(false);

        GridBagConstraints titleConstraints = new GridBagConstraints();
        titleConstraints.gridx = 0;
        titleConstraints.gridy = 0;
        titleConstraints.anchor = GridBagConstraints.WEST;

        jLabel1.setFont(new Font("Georgia", Font.BOLD, 28));
        jLabel1.setForeground(TEXT_DARK);
        jLabel1.setText("Catálogos");
        titleContainer.add(jLabel1, titleConstraints);

        titleConstraints.gridy = 1;
        titleConstraints.insets = new Insets(4, 0, 0, 0);
        JLabel subtitleLabel = new JLabel("Administración de marcas, tipos, colegios y tallas");
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitleLabel.setForeground(TEXT_MUTED);
        titleContainer.add(subtitleLabel, titleConstraints);

        stylePrimaryButton(btnMainMenu, "Menú Principal");

        JPanel actionContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        actionContainer.setOpaque(false);
        actionContainer.add(btnMainMenu);

        headerPanel.add(titleContainer, BorderLayout.WEST);
        headerPanel.add(actionContainer, BorderLayout.EAST);
        return headerPanel;
    }

    private JPanel buildContentGrid() {
        JPanel gridPanel = new JPanel(new GridBagLayout());
        gridPanel.setOpaque(false);

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridy = 0;
        constraints.fill = GridBagConstraints.BOTH;
        constraints.weighty = 1.0;

        constraints.gridx = 0;
        constraints.weightx = 0.5;
        constraints.insets = new Insets(0, 0, 0, 14);
        gridPanel.add(buildRegistrationCard(), constraints);

        constraints.gridx = 1;
        constraints.weightx = 0.5;
        constraints.insets = new Insets(0, 14, 0, 0);
        gridPanel.add(buildInventoryCard(), constraints);

        return gridPanel;
    }

    private JPanel buildRegistrationCard() {
        JPanel cardPanel = createCardContainer();
        cardPanel.setLayout(new BorderLayout(0, 20));

        JLabel cardTitle = new JLabel("Nuevo registro");
        cardTitle.setFont(new Font("Georgia", Font.BOLD, 18));
        cardTitle.setForeground(TEXT_DARK);

        pnlCatalogs.removeAll();
        pnlCatalogs.setFont(new Font("SansSerif", Font.BOLD, 13));
        pnlCatalogs.setBackground(Color.WHITE);

        configureTabForm(pnlBrands, txtbrand, "Ingresar una marca nueva", txtBrands);
        configureTabForm(pnlTypes, txtType, "Ingresar tipos de artículos", txtTypes);
        configureTabForm(pnlSchools, txtSchool, "Ingresar una nueva institución", txtSchools);
        pnlSizes.setOpaque(false);
        configureTabForm(jPanel1, txtSize, "Ingresar valor para talla", txtSizes);

        pnlCatalogs.addTab("Marcas", pnlBrands);
        pnlCatalogs.addTab("Tipos", pnlTypes);
        pnlCatalogs.addTab("Colegios", pnlSchools);
        pnlCatalogs.addTab("Tallas", jPanel1);

        JPanel buttonBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonBar.setOpaque(false);

        styleSecondaryButton(btnCancel, "Cancelar");
        stylePrimaryButton(btnSave, "Guardar");

        buttonBar.add(btnCancel);
        buttonBar.add(btnSave);

        cardPanel.add(cardTitle, BorderLayout.NORTH);
        cardPanel.add(pnlCatalogs, BorderLayout.CENTER);
        cardPanel.add(buttonBar, BorderLayout.SOUTH);
        return cardPanel;
    }

    private void configureTabForm(JPanel container, JLabel label, String labelText, JTextField textField) {
        container.removeAll();
        container.setBackground(Color.WHITE);
        container.setLayout(new GridBagLayout());
        container.setBorder(new EmptyBorder(24, 20, 24, 20));

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.weightx = 1.0;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.anchor = GridBagConstraints.NORTHWEST;

        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(TEXT_DARK);
        label.setText(labelText);
        container.add(label, constraints);

        constraints.gridy = 1;
        constraints.insets = new Insets(10, 0, 0, 0);
        styleTextField(textField);
        container.add(textField, constraints);

        constraints.gridy = 2;
        constraints.weighty = 1.0;
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        container.add(spacer, constraints);
    }

    private JPanel buildInventoryCard() {
        jPanel4.removeAll();
        jPanel4.setBackground(Color.WHITE);
        jPanel4.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_SUBTLE, 1, true),
                new EmptyBorder(24, 24, 24, 24)));
        jPanel4.setLayout(new BorderLayout(0, 16));

        JPanel topSection = new JPanel(new BorderLayout(12, 12));
        topSection.setOpaque(false);

        jLabel5.setFont(new Font("Georgia", Font.BOLD, 18));
        jLabel5.setForeground(TEXT_DARK);
        jLabel5.setText("Inventario de catálogos");

        JPanel filterBar = new JPanel(new GridBagLayout());
        filterBar.setOpaque(false);
        GridBagConstraints filterConstraints = new GridBagConstraints();

        JLabel filterLabel = new JLabel("Categoría:");
        filterLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        filterLabel.setForeground(TEXT_DARK);
        filterConstraints.gridx = 0;
        filterConstraints.insets = new Insets(0, 0, 0, 10);
        filterBar.add(filterLabel, filterConstraints);

        cmbCat.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cmbCat.setBackground(Color.WHITE);
        cmbCat.setForeground(TEXT_DARK);
        cmbCat.setPreferredSize(new Dimension(200, 36));
        cmbCat.setModel(new DefaultComboBoxModel<>(new String[]{"Marcas", "Tipos", "Colegios", "Tallas"}));
        cmbCat.addActionListener(e -> loadCatalogData());
        filterConstraints.gridx = 1;
        filterConstraints.weightx = 1.0;
        filterConstraints.fill = GridBagConstraints.HORIZONTAL;
        filterBar.add(cmbCat, filterConstraints);

        stylePrimaryButton(jButton1, "Buscar");
        filterConstraints.gridx = 2;
        filterConstraints.weightx = 0;
        filterConstraints.fill = GridBagConstraints.NONE;
        filterConstraints.insets = new Insets(0, 10, 0, 0);
        filterBar.add(jButton1, filterConstraints);

        topSection.add(jLabel5, BorderLayout.NORTH);
        topSection.add(filterBar, BorderLayout.SOUTH);

        lstInv.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lstInv.setForeground(TEXT_DARK);
        lstInv.setFixedCellHeight(36);
        lstInv.setBorder(new EmptyBorder(4, 10, 4, 10));
        jScrollPane2.setViewportView(lstInv);
        jScrollPane2.setBorder(new LineBorder(BORDER_SUBTLE, 1, true));

        JPanel footerBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footerBar.setOpaque(false);
        styleDangerButton(btnDelete, "Eliminar seleccionado");
        footerBar.add(btnDelete);

        jPanel4.add(topSection, BorderLayout.NORTH);
        jPanel4.add(jScrollPane2, BorderLayout.CENTER);
        jPanel4.add(footerBar, BorderLayout.SOUTH);
        return jPanel4;
    }

    private JPanel createCardContainer() {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_SUBTLE, 1, true),
                new EmptyBorder(24, 24, 24, 24)));
        return card;
    }

    private void styleTextField(JTextField textField) {
        textField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        textField.setForeground(TEXT_DARK);
        textField.setPreferredSize(new Dimension(0, 38));
        textField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_SUBTLE, 1, true),
                new EmptyBorder(6, 12, 6, 12)));
    }

    private void stylePrimaryButton(JButton button, String text) {
        button.setText(text);
        button.setBackground(PRIMARY_NAVY);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(130, 36));
    }

    private void styleSecondaryButton(JButton button, String text) {
        button.setText(text);
        button.setBackground(Color.WHITE);
        button.setForeground(TEXT_DARK);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new LineBorder(BORDER_SUBTLE, 1, true));
        button.setPreferredSize(new Dimension(120, 36));
    }

    private void styleDangerButton(JButton button, String text) {
        button.setText(text);
        button.setBackground(DANGER_RED);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 36));
    }

    private void loadCatalogData() {
        listModel.clear();
        var items = catalogController.getByIndex(cmbCat.getSelectedIndex());
        items.resetIteration();
        while (items.hasNext()) {
            listModel.addElement(items.next());
        }
    }

    private void clearCurrentTab() {
        switch (pnlCatalogs.getSelectedIndex()) {
            case 0 ->
                txtBrands.setText("");
            case 1 ->
                txtTypes.setText("");
            case 2 ->
                txtSchools.setText("");
            case 3 ->
                txtSizes.setText("");
        }
    }

    private void saveCurrentTab() {
        int tab = pnlCatalogs.getSelectedIndex();
        String value = switch (tab) {
            case 0 ->
                txtBrands.getText().trim();
            case 1 ->
                txtTypes.getText().trim();
            case 2 ->
                txtSchools.getText().trim();
            case 3 ->
                txtSizes.getText().trim();
            default ->
                "";
        };

        if (value.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ingrese un valor antes de guardar.");
            return;
        }
        if (!catalogController.addByIndex(tab, value)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ese elemento ya existe.");
            return;
        }
        clearCurrentTab();
        javax.swing.JOptionPane.showMessageDialog(this, "Guardado correctamente: " + value);
    }

    private void deleteSelectedItem() {
        String selected = lstInv.getSelectedValue();
        if (selected == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Seleccione un elemento de la lista.");
            return;
        }
        int confirm = javax.swing.JOptionPane.showConfirmDialog(
                this, "¿Eliminar \"" + selected + "\"?", "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            catalogController.removeByIndex(cmbCat.getSelectedIndex(), selected);
            loadCatalogData();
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

        jPanel6 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnMainMenu = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        lstInv = new javax.swing.JList<>();
        scrInv = new javax.swing.JScrollBar();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        pnlCatalogs = new javax.swing.JTabbedPane();
        pnlBrands = new javax.swing.JPanel();
        txtbrand = new javax.swing.JLabel();
        txtBrands = new javax.swing.JTextField();
        pnlTypes = new javax.swing.JPanel();
        txtType = new javax.swing.JLabel();
        txtTypes = new javax.swing.JTextField();
        pnlSchools = new javax.swing.JPanel();
        txtSchool = new javax.swing.JLabel();
        txtSchools = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        pnlSizes = new javax.swing.JPanel();
        txtSize = new javax.swing.JLabel();
        txtSizes = new javax.swing.JTextField();
        btnSave = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        cmbCat = new javax.swing.JComboBox<>();
        btnDelete = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel5.setBackground(new java.awt.Color(232, 241, 248));

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(15, 23, 42));
        jLabel1.setText("Catálogos");

        btnMainMenu.setBackground(new java.awt.Color(10, 35, 81));
        btnMainMenu.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        btnMainMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnMainMenu.setText("Menú Principal");
        btnMainMenu.addActionListener(this::btnMainMenuActionPerformed);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel5.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(15, 23, 42));
        jLabel5.setText("Inventario");

        lstInv.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(lstInv);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(scrInv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(13, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(scrInv, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pnlCatalogs.setBackground(new java.awt.Color(255, 255, 255));

        pnlBrands.setBackground(new java.awt.Color(255, 255, 255));

        txtbrand.setText("Ingresar una marca nueva");

        javax.swing.GroupLayout pnlBrandsLayout = new javax.swing.GroupLayout(pnlBrands);
        pnlBrands.setLayout(pnlBrandsLayout);
        pnlBrandsLayout.setHorizontalGroup(
            pnlBrandsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBrandsLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnlBrandsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtbrand, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtBrands, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(54, Short.MAX_VALUE))
        );
        pnlBrandsLayout.setVerticalGroup(
            pnlBrandsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBrandsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtbrand)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtBrands, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pnlCatalogs.addTab("Marcas", pnlBrands);

        pnlTypes.setBackground(new java.awt.Color(255, 255, 255));

        txtType.setText("Ingresar tipos de articulos");

        javax.swing.GroupLayout pnlTypesLayout = new javax.swing.GroupLayout(pnlTypes);
        pnlTypes.setLayout(pnlTypesLayout);
        pnlTypesLayout.setHorizontalGroup(
            pnlTypesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTypesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTypesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtType, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTypes, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        pnlTypesLayout.setVerticalGroup(
            pnlTypesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTypesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtType)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtTypes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pnlCatalogs.addTab("Tipos", pnlTypes);

        pnlSchools.setBackground(new java.awt.Color(255, 255, 255));

        txtSchool.setText("Ingresar una nueva institucion");

        javax.swing.GroupLayout pnlSchoolsLayout = new javax.swing.GroupLayout(pnlSchools);
        pnlSchools.setLayout(pnlSchoolsLayout);
        pnlSchoolsLayout.setHorizontalGroup(
            pnlSchoolsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSchoolsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlSchoolsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtSchool)
                    .addComponent(txtSchools, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlSchoolsLayout.setVerticalGroup(
            pnlSchoolsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSchoolsLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(txtSchool)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSchools, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(13, Short.MAX_VALUE))
        );

        pnlCatalogs.addTab("Colegios", pnlSchools);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        pnlSizes.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout pnlSizesLayout = new javax.swing.GroupLayout(pnlSizes);
        pnlSizes.setLayout(pnlSizesLayout);
        pnlSizesLayout.setHorizontalGroup(
            pnlSizesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 170, Short.MAX_VALUE)
        );
        pnlSizesLayout.setVerticalGroup(
            pnlSizesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 42, Short.MAX_VALUE)
        );

        txtSize.setText("Ingresar valor para talla");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(txtSizes, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlSizes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtSize, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtSize)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(pnlSizes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtSizes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        pnlCatalogs.addTab("Tallas", jPanel1);

        btnSave.setBackground(new java.awt.Color(10, 35, 81));
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Guardar ");
        btnSave.addActionListener(this::btnSaveActionPerformed);

        btnCancel.setBackground(new java.awt.Color(10, 35, 81));
        btnCancel.setForeground(new java.awt.Color(255, 255, 255));
        btnCancel.setText("Cancelar ");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        jButton1.setBackground(new java.awt.Color(10, 35, 81));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Buscar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        cmbCat.setBackground(new java.awt.Color(10, 35, 81));
        cmbCat.setForeground(new java.awt.Color(255, 255, 255));
        cmbCat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Marcas", "Tipos", "Colegios", "Tallas" }));

        btnDelete.setBackground(new java.awt.Color(10, 35, 81));
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Borrar categoria");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(btnSave)
                                .addGap(26, 26, 26)
                                .addComponent(btnCancel))
                            .addComponent(pnlCatalogs, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(53, 53, 53)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(cmbCat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton1))
                            .addComponent(btnDelete))
                        .addGap(1, 1, 1))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)
                        .addGap(226, 226, 226)
                        .addComponent(btnMainMenu)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(btnMainMenu))
                .addGap(27, 27, 27)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(pnlCatalogs, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnSave)
                                    .addComponent(btnCancel))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbCat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDelete)
                        .addGap(0, 65, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 519, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private Runnable onBack;

    /**
     * Permite mostrar esta pantalla dentro del menú principal en lugar de una
     * ventana aparte.
     */
    public void embed(Runnable onBack) {
        this.onBack = onBack;
        btnMainMenu.setVisible(false);
    }

    private void btnMainMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMainMenuActionPerformed
        if (onBack != null) {
            onBack.run();
            return;
        }
        FrmUniStockApp frmUniStock = new FrmUniStockApp();
        this.setVisible(false);
        frmUniStock.setVisible(true);
    }//GEN-LAST:event_btnMainMenuActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        saveCurrentTab();        // TODO add your handling code here:
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        clearCurrentTab();
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCancelActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        loadCatalogData();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        deleteSelectedItem();
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDeleteActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrmCatalog().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnMainMenu;
    private javax.swing.JButton btnSave;
    private javax.swing.JComboBox<String> cmbCat;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JList<String> lstInv;
    private javax.swing.JPanel pnlBrands;
    private javax.swing.JTabbedPane pnlCatalogs;
    private javax.swing.JPanel pnlSchools;
    private javax.swing.JPanel pnlSizes;
    private javax.swing.JPanel pnlTypes;
    private javax.swing.JScrollBar scrInv;
    private javax.swing.JTextField txtBrands;
    private javax.swing.JLabel txtSchool;
    private javax.swing.JTextField txtSchools;
    private javax.swing.JLabel txtSize;
    private javax.swing.JTextField txtSizes;
    private javax.swing.JLabel txtType;
    private javax.swing.JTextField txtTypes;
    private javax.swing.JLabel txtbrand;
    // End of variables declaration//GEN-END:variables
}
