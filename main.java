import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            applySystemLookAndFeel();

            int action = showLaunchDialog();
            if (action == JOptionPane.NO_OPTION) {
                showConstraintsDialog();
            } else if (action != JOptionPane.YES_OPTION) {
                showExitDialog();
                return;
            }

            MainGUI mainGui = new MainGUI();
            mainGui.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            mainGui.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    showExitDialog();
                }
            });
            mainGui.setLocationRelativeTo(null);
            mainGui.setVisible(true);
        });
    }

    private static void applySystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Gunakan Look & Feel lalai jika gagal
        }
    }

    private static int showLaunchDialog() {
        Object[] options = {"Mula Aplikasi", "Lihat Constraints", "Keluar"};
        JOptionPane pane = new JOptionPane(
                "Flower Bouquet Ordering System\n"
                        + "Titik masuk utama (Main.java) — lancarkan MainGUI?",
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.YES_NO_CANCEL_OPTION,
                null,
                options,
                options[0]
        );

        JDialog dialog = pane.createDialog(null, "Kawalan Aplikasi");
        dialog.setModal(true);
        dialog.setVisible(true);

        Object selected = pane.getValue();
        if (selected == options[0]) return JOptionPane.YES_OPTION;
        if (selected == options[1]) return JOptionPane.NO_OPTION;
        return JOptionPane.CANCEL_OPTION;
    }

    private static void showConstraintsDialog() {
        JOptionPane.showMessageDialog(
                null,
                "Project Constraints:\n"
                        + "• Kuantiti bunga antara 1 hingga 100.\n"
                        + "• Kad ucapan menambah RM 5.00 jika dipilih.\n"
                        + "• Tempahan yang disahkan direkodkan ke tab Shop Staff View.",
                "Project Constraints",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private static void showExitDialog() {
        JOptionPane.showMessageDialog(
                null,
                "Aplikasi telah ditutup.",
                "Keluar",
                JOptionPane.PLAIN_MESSAGE
        );
    }
}
