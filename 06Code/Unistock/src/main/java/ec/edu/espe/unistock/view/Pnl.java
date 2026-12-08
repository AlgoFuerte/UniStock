package ec.edu.espe.unistock.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Component;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Base de las pantallas internas: encabezado (título + acciones) y utilidades
 * de exportación.
 */
abstract class Pnl extends JPanel {

    protected final AppContext ctx;
    private final JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));

    Pnl(AppContext ctx, String title, String subtitle) {
        this.ctx = ctx;
        setLayout(new BorderLayout(0, 14));
        setBackground(Ui.BG);
        setBorder(BorderFactory.createEmptyBorder(24, 28, 22, 28));

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new javax.swing.BoxLayout(titles, javax.swing.BoxLayout.Y_AXIS));
        titles.add(Ui.label(title, Ui.TITLE, Ui.TEXT));
        JLabel sub = Ui.label(subtitle, Ui.SMALL, Ui.MUTED);
        sub.setBorder(BorderFactory.createEmptyBorder(2, 2, 0, 0));
        titles.add(sub);
        actions.setOpaque(false);
        head.add(titles, BorderLayout.WEST);
        head.add(actions, BorderLayout.EAST);
        add(head, BorderLayout.NORTH);
    }

    protected void addAction(Component c) {
        actions.add(c);
    }

    protected JLabel pdfLink(Runnable r) {
        return Ui.link("Exportar PDF", Ui.RED, r);
    }

    protected JLabel csvLink(Runnable r) {
        return Ui.link("Exportar CSV", Ui.GREEN, r);
    }

    abstract void refresh();

    /**
     * Pide dónde guardar y devuelve el archivo (o null si se canceló).
     */
    protected File chooseFile(String suggested, String ext) {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Guardar " + ext.toUpperCase());
        fc.setFileFilter(new FileNameExtensionFilter(ext.toUpperCase(), ext));
        fc.setSelectedFile(new File(suggested));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File f = fc.getSelectedFile();
        if (!f.getName().toLowerCase().endsWith("." + ext)) {
            f = new File(f.getParentFile(), f.getName() + "." + ext);
        }
        if (f.exists() && JOptionPane.showConfirmDialog(this, "El archivo ya existe. ¿Reemplazarlo?",
                "Confirmar", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return null;
        }
        return f;
    }

    protected void done(File f) {
        JOptionPane.showMessageDialog(this, "Archivo guardado en:\n" + f.getAbsolutePath(),
                "Exportación lista", JOptionPane.INFORMATION_MESSAGE);
        try {
            if (java.awt.Desktop.isDesktopSupported()
                    && java.awt.Desktop.getDesktop().isSupported(java.awt.Desktop.Action.OPEN)) {
                java.awt.Desktop.getDesktop().open(f);
            }
        } catch (Exception ignored) {
            // abrir el archivo es opcional
        }
    }

    protected void fail(Exception ex) {
        JOptionPane.showMessageDialog(this, "No se pudo exportar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    protected static Color tone(int stock) {
        return stock <= 3 ? Ui.RED : Ui.ORANGE;
    }
}
