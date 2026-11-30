package view;

import controller.ControladorEmpleado;
import javax.swing.SwingUtilities;
import model.RegistroEmpleados;

public class Main {
    public static void main(String[] argumentos) {
        // Crea la vista y el modelo, luego los conecta con el controlador.
        SwingUtilities.invokeLater(() -> {
            VentanaEmpleado ventanaEmpleado = new VentanaEmpleado();
            RegistroEmpleados registroEmpleados = new RegistroEmpleados();
            new ControladorEmpleado(ventanaEmpleado, registroEmpleados);
            ventanaEmpleado.setVisible(true);
        });
    }
}
