import javax.swing.SwingUtilities;

public class CineMax {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppState.seedData();
            LoginScreen.show();
        });
    }
}
