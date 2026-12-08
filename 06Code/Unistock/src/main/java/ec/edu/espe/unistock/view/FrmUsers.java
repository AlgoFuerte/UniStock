/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.unistock.view;

/**
 *
 * @author Dennis Criollo
 */
import ec.edu.espe.unistock.controller.Session;
import ec.edu.espe.unistock.controller.UserController;
import ec.edu.espe.unistock.model.Role;
import ec.edu.espe.unistock.model.User;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class FrmUsers extends JFrame {

    private static final Color NAVY = new Color(10, 35, 81);

    private final UserController userController = Session.getUserController();

    private final JTextField txtUserName = new JTextField(15);
    private final JPasswordField pwdPassword = new JPasswordField(15);
    private final JComboBox<Role> cmbRole = new JComboBox<>(Role.values());
    private final DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"Usuario", "Rol"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tblUsers = new JTable(tableModel);
    private JButton btnClose;
    private Runnable onBack;

    /**
     * Permite mostrar esta pantalla dentro del menú principal en lugar de una
     * ventana aparte.
     */
    public void embed(Runnable onBack) {
        this.onBack = onBack;
        btnClose.setVisible(false);
    }

    public FrmUsers() {
        initUI();
        loadUsers();
    }

    private void initUI() {
        setTitle("UniStock - Usuarios");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Gestión de usuarios");
        title.setFont(new Font("Garamond", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        JLabel source = new JLabel(userController.isUsingMongo()
                ? "Base de datos: MongoDB (Unistock)" : "Modo local (users.json) - sin conexión a MongoDB");
        source.setForeground(userController.isUsingMongo() ? new Color(144, 238, 144) : new Color(255, 210, 120));
        header.add(title, BorderLayout.WEST);
        header.add(source, BorderLayout.EAST);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Nuevo usuario"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        c.gridy = 0;
        form.add(new JLabel("Usuario"), c);
        c.gridx = 1;
        form.add(txtUserName, c);
        c.gridx = 0;
        c.gridy = 1;
        form.add(new JLabel("Contraseña"), c);
        c.gridx = 1;
        form.add(pwdPassword, c);
        c.gridx = 0;
        c.gridy = 2;
        form.add(new JLabel("Rol"), c);
        c.gridx = 1;
        form.add(cmbRole, c);

        cmbRole.setRenderer(new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Role role) {
                    setText(role.getLabel());
                }
                return this;
            }
        });

        JButton btnAdd = styledButton("Agregar");
        btnAdd.addActionListener(e -> addUser());
        c.gridx = 1;
        c.gridy = 3;
        c.anchor = GridBagConstraints.EAST;
        form.add(btnAdd, c);

        tblUsers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblUsers.setRowHeight(24);
        JScrollPane scroll = new JScrollPane(tblUsers);
        scroll.setBorder(BorderFactory.createTitledBorder("Usuarios registrados"));

        JButton btnDelete = styledButton("Eliminar seleccionado");
        btnDelete.addActionListener(e -> deleteSelected());
        btnClose = styledButton("Cerrar");
        btnClose.addActionListener(e -> {
            if (onBack != null) {
                onBack.run();
            } else {
                dispose();
            }
        });
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(btnDelete);
        bottom.add(btnClose);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        center.add(form, BorderLayout.WEST);
        center.add(scroll, BorderLayout.CENTER);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(header, BorderLayout.NORTH);
        getContentPane().add(center, BorderLayout.CENTER);
        getContentPane().add(bottom, BorderLayout.SOUTH);

        setSize(720, 420);
        setLocationRelativeTo(null);
    }

    private JButton styledButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(NAVY);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Garamond", Font.BOLD, 14));
        return b;
    }

    private void loadUsers() {
        tableModel.setRowCount(0);
        var users = userController.getUsers();
        users.resetIteration();
        while (users.hasNext()) {
            User u = users.next();
            tableModel.addRow(new Object[]{u.getUsername(), u.getRole().getLabel()});
        }
    }

    private void addUser() {
        String username = txtUserName.getText().trim();
        String password = new String(pwdPassword.getPassword());
        Role role = (Role) cmbRole.getSelectedItem();
        try {
            userController.registerUser(username, password, role);
            txtUserName.setText("");
            pwdPassword.setText("");
            cmbRole.setSelectedIndex(0);
            loadUsers();
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el usuario: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelected() {
        int row = tblUsers.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla.");
            return;
        }
        String username = (String) tableModel.getValueAt(row, 0);
        User current = Session.getCurrentUser();
        if (current != null && current.getUsername().equalsIgnoreCase(username)) {
            JOptionPane.showMessageDialog(this, "No puede eliminar el usuario con el que inició sesión.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar al usuario \"" + username + "\"?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                userController.remove(username);
                loadUsers();
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new FrmUsers().setVisible(true));
    }
}
