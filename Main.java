import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PlayerManagerGUI gui = new PlayerManagerGUI();
            gui.setVisible(true);
        });
    }
}