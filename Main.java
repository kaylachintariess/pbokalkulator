package pbokalkulator;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            KalkulatorApp app = new KalkulatorApp();
            app.setVisible(true);
        });
    }
}