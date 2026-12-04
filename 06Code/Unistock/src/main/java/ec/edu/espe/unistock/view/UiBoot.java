package ec.edu.espe.unistock.view;

import javax.swing.UIManager;

final class UiBoot {

    private UiBoot() {
    }

    static void installLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            System.err.println("No se pudo aplicar el estilo: " + ex.getMessage());
        }
    }
}
