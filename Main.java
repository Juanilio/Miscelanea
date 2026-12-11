import control.ControlMiscelanea;
import javax.swing.SwingUtilities;
import modelo.Miscelanea;
import vista.VentanaPrincipal;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Miscelanea modelo = new Miscelanea();
            VentanaPrincipal vista = new VentanaPrincipal();
            ControlMiscelanea control = new ControlMiscelanea(modelo, vista);
            control.iniciar();
        });
    }
}
