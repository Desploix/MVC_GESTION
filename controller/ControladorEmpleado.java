package controller;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Empleado;
import model.RegistroEmpleados;
import view.VentanaEmpleado;

public class ControladorEmpleado {

    private final VentanaEmpleado ventanaEmpleado;
    private final RegistroEmpleados registroEmpleados;

    public ControladorEmpleado(VentanaEmpleado ventanaEmpleado, RegistroEmpleados registroEmpleados) {
        this.ventanaEmpleado = ventanaEmpleado;
        this.registroEmpleados = registroEmpleados;

        // Cada botón ejecuta la operación que le corresponde.
        ventanaEmpleado.getBotonAgregar().addActionListener(evento -> ejecutarAccion(this::agregarRegistro));
        ventanaEmpleado.getBotonConsultar().addActionListener(evento -> ejecutarAccion(this::consultarRegistro));
        ventanaEmpleado.getBotonModificar().addActionListener(evento -> ejecutarAccion(this::modificarRegistro));
        ventanaEmpleado.getBotonEliminar().addActionListener(evento -> ejecutarAccion(this::eliminarRegistro));
        cargarRegistros();
    }

    public void agregarRegistro() {
        Empleado empleado = leerFormulario();
        if (!registroEmpleados.agregarEmpleado(empleado)) {
            throw new IllegalArgumentException("Ya existe un empleado con ese ID.");
        }
        cargarRegistros();
    }

    // Con el ID basta para buscar y mostrar los datos en el formulario.
    public void consultarRegistro() {
        Empleado empleado = registroEmpleados.buscarEmpleado(leerIdEmpleado());
        if (empleado == null) {
            throw new IllegalArgumentException("No existe un empleado con ese ID.");
        }

        ventanaEmpleado.getCampoNombreEmpleado().setText(empleado.getNombreEmpleado());
        ventanaEmpleado.getCampoFechaInicio().setText(empleado.getFechaInicio().toString());
        ventanaEmpleado.getCampoFechaTermino().setText(empleado.getFechaTermino().toString());
        ventanaEmpleado.getSelectorTipoContrato().select(empleado.getTipoContrato());
        ventanaEmpleado.getCasillaPlanSalud().setState(empleado.isPlanSalud());
        ventanaEmpleado.getCasillaAfp().setState(empleado.isAfp());
    }

    public void modificarRegistro() {
        Empleado empleadoActualizado = leerFormulario();
        if (!registroEmpleados.modificarEmpleado(empleadoActualizado)) {
            throw new IllegalArgumentException("No existe un empleado con ese ID.");
        }
        cargarRegistros();
    }

    public void eliminarRegistro() {
        int idEmpleado = leerIdEmpleado();
        if (!registroEmpleados.eliminarEmpleado(idEmpleado)) {
            throw new IllegalArgumentException("No existe un empleado con ese ID.");
        }
        cargarRegistros();
    }

    // Vuelve a mostrar la lista completa después de cada cambio.
    public void cargarRegistros() {
        DefaultTableModel modeloTabla = ventanaEmpleado.getModeloTabla();
        modeloTabla.setRowCount(0);
        for (Empleado empleado : registroEmpleados.obtenerEmpleados()) {
            modeloTabla.addRow(new Object[]{
                empleado.getIdEmpleado(), empleado.getNombreEmpleado(),
                empleado.getFechaInicio(), empleado.getFechaTermino(),
                empleado.getTipoContrato(), empleado.isPlanSalud() ? "Sí" : "No",
                empleado.isAfp() ? "Sí" : "No"
            });
        }
    }

    // Valida los campos obligatorios antes de crear el objeto Empleado.
    private Empleado leerFormulario() {
        int idEmpleado = leerIdEmpleado();
        String nombreEmpleado = ventanaEmpleado.getCampoNombreEmpleado().getText().trim();
        if (nombreEmpleado.isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre del empleado.");
        }

        Date fechaInicio = leerFecha(ventanaEmpleado.getCampoFechaInicio().getText(), "Fecha Inicio");
        Date fechaTermino = leerFecha(ventanaEmpleado.getCampoFechaTermino().getText(), "Fecha Término");
        if (fechaTermino.before(fechaInicio)) {
            throw new IllegalArgumentException("La fecha de término debe ser igual o posterior a la de inicio.");
        }

        String tipoContrato = ventanaEmpleado.getSelectorTipoContrato().getSelectedItem();
        if (tipoContrato == null || tipoContrato.isEmpty()) {
            throw new IllegalArgumentException("Selecciona el tipo de contrato.");
        }

        // Las casillas son opcionales. Desmarcada equivale a false.
        boolean planSalud = ventanaEmpleado.getCasillaPlanSalud().getState();
        boolean afp = ventanaEmpleado.getCasillaAfp().getState();
        return new Empleado(idEmpleado, nombreEmpleado, fechaInicio, fechaTermino, tipoContrato, planSalud, afp);
    }

    private int leerIdEmpleado() {
        String textoId = ventanaEmpleado.getCampoIdEmpleado().getText().trim();
        if (textoId.isEmpty()) {
            throw new IllegalArgumentException("Ingresa el ID del empleado.");
        }

        int idEmpleado;
        try {
            idEmpleado = Integer.parseInt(textoId);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("El ID debe ser un número entero positivo.");
        }
        if (idEmpleado <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número entero positivo.");
        }
        return idEmpleado;
    }

    // LocalDate comprueba que la fecha exista, por ejemplo, que febrero tenga el día indicado.
    private Date leerFecha(String texto, String nombreCampo) {
        String textoFecha = texto.trim();
        if (textoFecha.isEmpty()) {
            throw new IllegalArgumentException("Completa el campo " + nombreCampo + ".");
        }
        try {
            if (textoFecha.length() != 10 || textoFecha.startsWith("0000")) {
                throw new IllegalArgumentException(nombreCampo + " debe usar el formato YYYY-MM-DD.");
            }
            return Date.valueOf(LocalDate.parse(textoFecha));
        } catch (DateTimeParseException error) {
            throw new IllegalArgumentException(nombreCampo + " debe ser una fecha válida en formato YYYY-MM-DD.");
        }
    }

    // Muestra un popup para los errores de validación de cualquiera de los botones.
    private void ejecutarAccion(Runnable accion) {
        try {
            accion.run();
        } catch (IllegalArgumentException error) {
            JOptionPane.showMessageDialog(ventanaEmpleado, error.getMessage(), "Revisa los datos",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
}
