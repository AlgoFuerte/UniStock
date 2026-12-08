package ec.edu.espe.unistock.view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/**
 * Estilo visual común de UniStock (colores, fuentes y componentes sin botones
 * tradicionales).
 */
public final class Ui {

    public static final Color NAVY = new Color(10, 35, 81);
    public static final Color NAVY_DARK = new Color(6, 22, 54);
    public static final Color BLUE = new Color(25, 60, 125);
    public static final Color SKY = new Color(59, 130, 246);
    public static final Color GOLD = new Color(245, 166, 35);
    public static final Color BG = new Color(238, 243, 249);
    public static final Color CARD_BORDER = new Color(219, 228, 240);
    public static final Color TEXT = new Color(15, 23, 42);
    public static final Color MUTED = new Color(100, 116, 139);
    public static final Color RED = new Color(220, 38, 38);
    public static final Color GREEN = new Color(22, 163, 74);
    public static final Color ORANGE = new Color(234, 88, 12);
    public static final Color ZEBRA = new Color(246, 249, 253);

    public static final Font TITLE = new Font("Georgia", Font.BOLD, 26);
    public static final Font H2 = new Font("Georgia", Font.BOLD, 15);
    public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font BOLD = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font BIG = new Font("Georgia", Font.BOLD, 30);

    private Ui() {
    }

    public static void antialias(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    }

    public static JLabel label(String text, Font font, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(font);
        l.setForeground(color);
        return l;
    }

    /**
     * Tarjeta blanca con esquinas redondeadas y barra de acento opcional.
     */
    public static class Card extends JPanel {

        private final Color accent;

        public Card(Color accent) {
            this.accent = accent;
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            antialias(g2);
            g2.setColor(new Color(15, 23, 42, 14));
            g2.fillRoundRect(1, 3, getWidth() - 2, getHeight() - 3, 18, 18);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 3, 18, 18);
            g2.setColor(CARD_BORDER);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 3, 18, 18);
            if (accent != null) {
                g2.setColor(accent);
                g2.fillRoundRect(0, 14, 5, Math.max(10, getHeight() - 31), 5, 5);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Panel con degradado vertical.
     */
    public static class Gradient extends JPanel {

        private final Color top;
        private final Color bottom;

        public Gradient(Color top, Color bottom) {
            this.top = top;
            this.bottom = bottom;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setPaint(new GradientPaint(0, 0, top, getWidth() * 0.4f, getHeight(), bottom));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    /**
     * Opción del menú lateral: texto que se resalta al pasar el mouse o al
     * estar seleccionada.
     */
    public static class NavItem extends JComponent {

        private final String text;
        private boolean selected;
        private boolean hover;
        private int indent = 18;
        private Boolean expanded;

        /**
         * Marca el elemento como grupo desplegable (muestra una flecha).
         */
        public void setExpandable(boolean expanded) {
            this.expanded = expanded;
            repaint();
        }

        public void setIndent(int indent) {
            this.indent = indent;
            repaint();
        }

        public NavItem(String text, Runnable onClick) {
            this.text = text;
            setPreferredSize(new Dimension(200, 42));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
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

                @Override
                public void mouseClicked(MouseEvent e) {
                    onClick.run();
                }
            });
        }

        public void setSelected(boolean selected) {
            this.selected = selected;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            antialias(g2);
            if (selected) {
                g2.setColor(new Color(255, 255, 255, 38));
                g2.fillRoundRect(0, 2, getWidth(), getHeight() - 4, 14, 14);
                g2.setColor(GOLD);
                g2.fillRoundRect(0, 10, 4, getHeight() - 20, 4, 4);
            } else if (hover) {
                g2.setColor(new Color(255, 255, 255, 20));
                g2.fillRoundRect(0, 2, getWidth(), getHeight() - 4, 14, 14);
            }
            g2.setFont(new Font("Segoe UI", selected ? Font.BOLD : Font.PLAIN, 15));
            g2.setColor(selected ? Color.WHITE : new Color(203, 218, 240));
            int ty = (getHeight() + g2.getFontMetrics().getAscent() - g2.getFontMetrics().getDescent()) / 2;
            g2.drawString(text, indent, ty);
            if (expanded != null) {
                int cx = getWidth() - 22;
                int cy = getHeight() / 2;
                int[] xs = expanded ? new int[]{cx - 5, cx + 5, cx} : new int[]{cx - 3, cx - 3, cx + 3};
                int[] ys = expanded ? new int[]{cy - 3, cy - 3, cy + 3} : new int[]{cy - 5, cy + 5, cy};
                g2.fillPolygon(xs, ys, 3);
            }
            g2.dispose();
        }
    }

    /**
     * Botón de acción redondeado para formularios.
     */
    public static JComponent actionButton(String text, Color color, Runnable action) {
        JComponent b = new JComponent() {
            private boolean hover;

            {
                setPreferredSize(new Dimension(190, 40));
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

                    @Override
                    public void mouseClicked(MouseEvent e) {
                        action.run();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                antialias(g2);
                g2.setColor(hover ? color.darker() : color);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
                int w = g2.getFontMetrics().stringWidth(text);
                g2.drawString(text, (getWidth() - w) / 2, getHeight() / 2 + 5);
                g2.dispose();
            }
        };
        return b;
    }

    /**
     * Texto clicable (enlace) para acciones como "Exportar PDF".
     */
    public static JLabel link(String text, Color color, Runnable action) {
        JLabel l = new JLabel(text);
        l.setFont(BOLD);
        l.setForeground(color);
        l.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        l.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        l.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                action.run();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                l.setText("<html><u>" + text + "</u></html>");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                l.setText(text);
            }
        });
        return l;
    }

    /**
     * Etiqueta redondeada tipo "chip".
     */
    public static class Chip extends JLabel {

        private final Color bg;

        public Chip(String text, Color bg, Color fg) {
            super(text, SwingConstants.CENTER);
            this.bg = bg;
            setForeground(fg);
            setFont(new Font("Segoe UI", Font.BOLD, 12));
            setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            antialias(g2);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Tabla moderna: encabezado azul, filas alternadas, sin cuadrícula.
     */
    public static void styleTable(JTable table, int... rightAlignedColumns) {
        table.setRowHeight(32);
        table.setFont(BODY);
        table.setForeground(TEXT);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(TEXT);
        table.setFocusable(false);
        table.setAutoCreateRowSorter(true);
        java.util.Set<Integer> right = new java.util.HashSet<>();
        for (int c : rightAlignedColumns) {
            right.add(c);
        }
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, value, sel, false, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                setHorizontalAlignment(right.contains(col) ? SwingConstants.RIGHT : SwingConstants.LEFT);
                if (!sel) {
                    setBackground(row % 2 == 0 ? Color.WHITE : ZEBRA);
                }
                setForeground(TEXT);
                return this;
            }
        });
        JTableHeader h = table.getTableHeader();
        h.setReorderingAllowed(false);
        h.setPreferredSize(new Dimension(100, 36));
        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean sel, boolean foc, int row, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, value, false, false, row, col);
                l.setOpaque(true);
                l.setBackground(BLUE);
                l.setForeground(Color.WHITE);
                l.setFont(BOLD);
                l.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                l.setHorizontalAlignment(right.contains(col) ? SwingConstants.RIGHT : SwingConstants.LEFT);
                return l;
            }
        });
    }

    public static javax.swing.JScrollPane scroll(JTable table) {
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(CARD_BORDER));
        sp.getViewport().setBackground(Color.WHITE);
        return sp;
    }

    public static String money(java.math.BigDecimal v) {
        return String.format(java.util.Locale.US, "$%.2f", v);
    }

    /**
     * Pinta un círculo con inicial (avatar).
     */
    public static class Avatar extends JComponent {

        private final String initial;

        public Avatar(String name) {
            this.initial = name == null || name.isBlank() ? "?" : name.substring(0, 1).toUpperCase();
            setPreferredSize(new Dimension(40, 40));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            antialias(g2);
            g2.setColor(GOLD);
            g2.fillOval(0, 0, 38, 38);
            g2.setColor(NAVY);
            g2.setFont(new Font("Georgia", Font.BOLD, 18));
            int w = g2.getFontMetrics().stringWidth(initial);
            g2.drawString(initial, (38 - w) / 2, 26);
            g2.setStroke(new BasicStroke(1));
            g2.dispose();
        }
    }
}
