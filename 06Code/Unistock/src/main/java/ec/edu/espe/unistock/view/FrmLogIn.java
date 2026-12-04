package ec.edu.espe.unistock.view;

import ec.edu.espe.unistock.controller.Session;
import ec.edu.espe.unistock.model.User;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.AbstractBorder;

/** Pantalla de inicio de sesión. */
public class FrmLogIn extends JFrame {

    private static final int MAX_ATTEMPTS = 5;
    private static final long LOCK_MS = 30_000;

    private final JTextField txtUserName = new JTextField();
    private final JPasswordField pwdPassword = new JPasswordField();
    private final JLabel lblError = new JLabel(" ");
    private int failures;
    private long lockedUntil;
    private boolean authenticating;

    public FrmLogIn() {
        setTitle("UniStock - Iniciar sesión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        JPanel root = new JPanel(new java.awt.GridLayout(1, 2));
        root.add(brandPanel());
        root.add(formPanel());
        setContentPane(root);
        setSize(900, 560);
        setLocationRelativeTo(null);
    }

    private JPanel brandPanel() {
        Ui.Gradient p = new Ui.Gradient(Ui.NAVY_DARK, Ui.BLUE) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                Ui.antialias(g2);
                g2.setColor(new Color(255, 255, 255, 14));
                g2.fillOval(-120, getHeight() - 220, 380, 380);
                g2.fillOval(getWidth() - 160, -100, 300, 300);
                g2.setColor(new Color(245, 166, 35, 60));
                g2.fillOval(getWidth() - 120, getHeight() - 150, 160, 160);
                g2.dispose();
            }
        };
        p.setLayout(new GridBagLayout());
        JPanel box = new JPanel();
        box.setOpaque(false);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        JLabel brand = Ui.label("UniStock", new Font("Georgia", Font.BOLD, 52), Color.WHITE);
        JLabel tag = Ui.label("Uniformes y Papelería", new Font("Georgia", Font.ITALIC, 18), Ui.GOLD);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        tag.setAlignmentX(Component.LEFT_ALIGNMENT);
        box.add(brand);
        box.add(tag);
        box.add(javax.swing.Box.createVerticalStrut(34));
        for (String s : new String[]{"Control de inventario en tiempo real", "Ventas y reportes en PDF", "Alertas de stock bajo"}) {
            JLabel l = Ui.label("●  " + s, new Font("Segoe UI", Font.PLAIN, 15), new Color(214, 227, 245));
            l.setAlignmentX(Component.LEFT_ALIGNMENT);
            l.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            box.add(l);
        }
        p.add(box);
        return p;
    }

    private JPanel formPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        JPanel box = new JPanel();
        box.setOpaque(false);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setPreferredSize(new Dimension(320, 380));

        JLabel hi = Ui.label("Bienvenido", new Font("Georgia", Font.BOLD, 30), Ui.NAVY);
        JLabel sub = Ui.label("Inicie sesión para continuar", Ui.BODY, Ui.MUTED);
        left(hi);
        left(sub);
        box.add(hi);
        box.add(sub);
        box.add(javax.swing.Box.createVerticalStrut(26));

<<<<<<< HEAD
        jPanel1.setBackground(new java.awt.Color(25, 60, 125));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
=======
        box.add(fieldLabel("Usuario"));
        style(txtUserName);
        box.add(txtUserName);
        box.add(javax.swing.Box.createVerticalStrut(14));
        box.add(fieldLabel("Contraseña"));
        style(pwdPassword);
        pwdPassword.setEchoChar('•');
        box.add(pwdPassword);
>>>>>>> d6a789d (Actualización de controladores, vistas y archivos JSON)

        JLabel show = Ui.link("Mostrar contraseña", Ui.BLUE, () -> { });
        for (java.awt.event.MouseListener ml : show.getMouseListeners()) {
            show.removeMouseListener(ml);
        }
        show.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));
        show.setFont(Ui.SMALL);
        show.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                boolean hidden = pwdPassword.getEchoChar() != 0;
                pwdPassword.setEchoChar(hidden ? (char) 0 : '•');
                show.setText(hidden ? "Ocultar contraseña" : "Mostrar contraseña");
            }
        });
        left(show);
        box.add(show);

        lblError.setForeground(Ui.RED);
        lblError.setFont(Ui.SMALL);
        lblError.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        left(lblError);
        box.add(lblError);

        JComponent login = new JComponent() {
            private boolean hover;

            {
                setPreferredSize(new Dimension(320, 46));
                setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        hover = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        hover = false;
                        repaint();
                    }

<<<<<<< HEAD
        btnLogIn.setBackground(new java.awt.Color(30, 64, 124));
        btnLogIn.setFont(new java.awt.Font("Garamond", 1, 14)); // NOI18N
        btnLogIn.setForeground(new java.awt.Color(255, 255, 255));
        btnLogIn.setText("Iniciar Sesión");
        btnLogIn.addActionListener(this::btnLogInActionPerformed);
=======
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        doLogin();
                    }
                });
            }
>>>>>>> d6a789d (Actualización de controladores, vistas y archivos JSON)

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                Ui.antialias(g2);
                g2.setColor(hover ? Ui.BLUE : Ui.NAVY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                g2.setColor(Ui.GOLD);
                g2.fillRoundRect(0, getHeight() - 4, getWidth(), 4, 4, 4);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
                String t = "INICIAR SESIÓN";
                int w = g2.getFontMetrics().stringWidth(t);
                g2.drawString(t, (getWidth() - w) / 2, getHeight() / 2 + 5);
                g2.dispose();
            }
        };
        left(login);
        box.add(login);

        p.add(box);
        java.awt.event.ActionListener enter = e -> doLogin();
        txtUserName.addActionListener(e -> pwdPassword.requestFocusInWindow());
        pwdPassword.addActionListener(enter);
        return p;
    }

    private static void left(JComponent c) {
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private JLabel fieldLabel(String text) {
        JLabel l = Ui.label(text, Ui.BOLD, Ui.TEXT);
        l.setBorder(BorderFactory.createEmptyBorder(0, 2, 5, 0));
        left(l);
        return l;
    }

    private void style(JTextField f) {
        f.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        f.setForeground(Ui.TEXT);
        f.setPreferredSize(new Dimension(320, 44));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        f.setBorder(new RoundBorder(Ui.CARD_BORDER));
        left(f);
        f.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                f.setBorder(new RoundBorder(Ui.SKY));
            }

            @Override
            public void focusLost(FocusEvent e) {
                f.setBorder(new RoundBorder(Ui.CARD_BORDER));
            }
        });
    }

    private static final class RoundBorder extends AbstractBorder {

        private final Color color;

        RoundBorder(Color color) {
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            Ui.antialias(g2);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1.6f));
            g2.drawRoundRect(x + 1, y + 1, w - 3, h - 3, 14, 14);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(8, 14, 8, 14);
        }
    }

    private void doLogin() {
        if (authenticating) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now < lockedUntil) {
            lblError.setText("Demasiados intentos. Espere " + ((lockedUntil - now) / 1000 + 1) + " s.");
            return;
        }
        String username = txtUserName.getText().trim();
        String password = new String(pwdPassword.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Ingrese usuario y contraseña.");
            return;
        }
        authenticating = true;
        lblError.setForeground(Ui.MUTED);
        lblError.setText("Verificando...");
        // el hash PBKDF2 es intencionalmente lento: se calcula fuera del hilo de la interfaz
        new javax.swing.SwingWorker<User, Void>() {
            @Override
            protected User doInBackground() {
                return Session.getUserController().authenticate(username, password);
            }

            @Override
            protected void done() {
                authenticating = false;
                User user = null;
                try {
                    user = get();
                } catch (Exception ex) {
                    lblError.setForeground(Ui.RED);
                    lblError.setText("Error al validar: " + ex.getMessage());
                    return;
                }
                if (user == null) {
                    failures++;
                    pwdPassword.setText("");
                    lblError.setForeground(Ui.RED);
                    if (failures >= MAX_ATTEMPTS) {
                        failures = 0;
                        lockedUntil = System.currentTimeMillis() + LOCK_MS;
                        lblError.setText("Demasiados intentos. Espere 30 segundos.");
                    } else {
                        lblError.setText("Usuario o contraseña incorrectos.");
                    }
                    return;
                }
                Session.setCurrentUser(user);
                setVisible(false);
                dispose();
                new FrmUniStockApp().setVisible(true);
            }
        }.execute();
    }

    public static void main(String[] args) {
        UiBoot.installLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new FrmLogIn().setVisible(true));
    }
}
