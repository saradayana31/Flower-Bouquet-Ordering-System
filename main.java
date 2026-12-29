import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class main {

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

            MainGui mainGui = new MainGui();
            mainGui.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            mainGui.addWindowListener(new java.awt.event.WindowAdapter() {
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
            // Keep default Look & Feel if unavailable
        }
    }

    private static int showLaunchDialog() {
        Object[] options = { "Start App", "View Constraints", "Exit" };
        JOptionPane pane = new JOptionPane(
                "Flower Bouquet Ordering System\n"
                        + "Entry point (Main.java) — launch MainGui?",
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.YES_NO_CANCEL_OPTION,
                null,
                options,
                options[0]);

        JDialog dialog = pane.createDialog(null, "Application Control");
        dialog.setModal(true);
        dialog.setVisible(true);

        Object selected = pane.getValue();
        if (selected == options[0]) {
            return JOptionPane.YES_OPTION;
        }
        if (selected == options[1]) {
            return JOptionPane.NO_OPTION;
        }
        return JOptionPane.CANCEL_OPTION;
    }

    private static void showConstraintsDialog() {
        JOptionPane.showMessageDialog(
                null,
                "Project Constraints:\n"
                        + "• Flower quantity between 1 and 100.\n"
                        + "• Greeting card adds RM 5.00 if selected.\n"
                        + "• Confirmed orders are recorded in the Shop Staff View tab.",
                "Project Constraints",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showExitDialog() {
        JOptionPane.showMessageDialog(
                null,
                "Application has been closed.",
                "Exit",
                JOptionPane.PLAIN_MESSAGE);
    }

    /*
     * Legacy Malay dialogs kept as comment for reference:
     * Object[] options = { "Mula Aplikasi", "Lihat Constraints", "Keluar" };
     * "Flower Bouquet Ordering System\nTitik masuk utama (Main.java) — lancarkan MainGUI?"
     * "Kuantiti bunga antara 1 hingga 100."
     * "Aplikasi telah ditutup."
     */
}
