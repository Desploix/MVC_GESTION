package model;

import java.util.ArrayList;

public class RegistroEmpleados {

    // La lista guarda los empleados mientras la aplicación está abierta.
    private final ArrayList<Empleado> empleados = new ArrayList<>();

    // Devuelve null si ningún empleado tiene el ID buscado.
    public Empleado buscarEmpleado(int idEmpleado) {
        for (Empleado empleado : empleados) {
            if (empleado.getIdEmpleado() == idEmpleado) {
                return empleado;
            }
        }
        return null;
    }

    // El ID identifica a cada empleado y debe ser único.
    public boolean agregarEmpleado(Empleado empleado) {
        if (buscarEmpleado(empleado.getIdEmpleado()) != null) {
            return false;
        }
        empleados.add(empleado);
        return true;
    }

    // Reemplaza el registro del mismo ID con los datos nuevos.
    public boolean modificarEmpleado(Empleado empleadoActualizado) {
        Empleado empleadoRegistrado = buscarEmpleado(empleadoActualizado.getIdEmpleado());
        if (empleadoRegistrado == null) {
            return false;
        }
        int posicionEmpleado = empleados.indexOf(empleadoRegistrado);
        empleados.set(posicionEmpleado, empleadoActualizado);
        return true;
    }

    // remove devuelve false si el empleado buscado no existe en la lista.
    public boolean eliminarEmpleado(int idEmpleado) {
        Empleado empleadoRegistrado = buscarEmpleado(idEmpleado);
        return empleados.remove(empleadoRegistrado);
    }

    // Entrega una copia de la lista para cargar la tabla.
    public ArrayList<Empleado> obtenerEmpleados() {
        return new ArrayList<>(empleados);
    }
}
