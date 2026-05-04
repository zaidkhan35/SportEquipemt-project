import gui.LoginFrame;
import gui.utils.UITheme;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        UITheme.applyGlobalLook();
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
