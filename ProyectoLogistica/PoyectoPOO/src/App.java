

import javax.swing.SwingUtilities;
import vista.VentanaLogistica;


public class App {
    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(() -> {
            VentanaLogistica ventana = new VentanaLogistica();
            ventana.setVisible(true);
        });
    }
}
