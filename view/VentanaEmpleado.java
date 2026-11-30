package view;

//Librerias de Java AWT y Swing
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaEmpleado extends Frame {

    // Componentes de la interfaz gráfica
    private TextField campoIdEmpleado;
    private TextField campoNombreEmpleado;
    private TextField campoFechaInicio;
    private TextField campoFechaTermino;

    private Choice selectorTipoContrato;

    private Checkbox casillaPlanSalud;
    private Checkbox casillaAfp;

    private Button botonAgregar;
    private Button botonConsultar;
    private Button botonModificar;
    private Button botonEliminar;


    private JTable tablaEmpleados;
    private DefaultTableModel modeloTabla;


    // Constructor de la ventana
    public VentanaEmpleado() {
        setLayout(null);
        setSize(1000, 400);
        setTitle("Sistema de Pago - MVP");
        setBackground(Color.PINK);
        setLocationRelativeTo(null);
        configurarCamposDeEntradas();
        configurarBotonesDeEventos();
        configurarTablaDeDatos();
        configurarEventos();
    }

    // Método de configuración para los campos de entrada
    private void configurarCamposDeEntradas() {
        Label etiquetaTitulo = new Label("Sistema de Gestión de Pagos");
        etiquetaTitulo.setBounds(30, 30, 300, 30);
        etiquetaTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(etiquetaTitulo);

        Label etiquetaIdEmpleado = new Label("ID Empleado:");
        etiquetaIdEmpleado.setBounds(30, 70, 100, 25);
        add(etiquetaIdEmpleado);

        campoIdEmpleado = new TextField();
        campoIdEmpleado.setBounds(130, 70, 150, 25);
        add(campoIdEmpleado);

        Label etiquetaNombre = new Label("Nombre:");
        etiquetaNombre.setBounds(30, 105, 100, 25);
        add(etiquetaNombre);

        campoNombreEmpleado = new TextField();
        campoNombreEmpleado.setBounds(130, 105, 150, 25);
        add(campoNombreEmpleado);

        Label etiquetaFechaInicio = new Label("Fecha Inicio:");
        etiquetaFechaInicio.setBounds(30, 140, 100, 25);
        add(etiquetaFechaInicio);

        campoFechaInicio = new TextField();
        campoFechaInicio.setBounds(130, 140, 150, 25);
        add(campoFechaInicio);

        Label etiquetaFechaTermino = new Label("Fecha Término:");
        etiquetaFechaTermino.setBounds(30, 175, 100, 25);
        add(etiquetaFechaTermino);

        campoFechaTermino = new TextField();
        campoFechaTermino.setBounds(130, 175, 150, 25);
        add(campoFechaTermino);

        Label etiquetaTipoContrato = new Label("Tipo Contrato:");
        etiquetaTipoContrato.setBounds(30, 210, 100, 25);
        add(etiquetaTipoContrato);

        selectorTipoContrato = new Choice();
        selectorTipoContrato.add("Indefinido");
        selectorTipoContrato.add("Plazo fijo");
        selectorTipoContrato.add("Por obra");

        selectorTipoContrato.setBounds(130, 210, 150, 25);
        add(selectorTipoContrato);

        casillaPlanSalud = new Checkbox("Plan de Salud");
        casillaPlanSalud.setBounds(30, 245, 120, 25);
        add(casillaPlanSalud);

        casillaAfp = new Checkbox("AFP");
        casillaAfp.setBounds(160, 245, 80, 25);
        add(casillaAfp);
    }

    // Método para configurar la tabla de datos
    private void configurarTablaDeDatos() {
        String[] columnas = {
            "ID", "Nombre", "Fecha Inicio", "Fecha Término",
            "Tipo Contrato", "Plan Salud", "AFP"
        };
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEmpleados = new JTable(modeloTabla);
        // Los cambios se hacen con los botones del formulario.
        tablaEmpleados.setDefaultEditor(Object.class, null);

        JScrollPane recuadro = new JScrollPane(tablaEmpleados);
        recuadro.setBounds(300, 70, 670, 285);
        recuadro.getViewport().setBackground(Color.WHITE);
        add(recuadro);
    }

    // Método para configurar los botones y sus eventos
    private void configurarBotonesDeEventos() {
        botonAgregar = new Button("Agregar");
        botonAgregar.setBounds(30, 280, 120, 30);
        add(botonAgregar);

        botonConsultar = new Button("Consultar");
        botonConsultar.setBounds(160, 280, 120, 30);
        add(botonConsultar);

        botonModificar = new Button("Modificar");
        botonModificar.setBounds(30, 320, 120, 30);
        add(botonModificar);

        botonEliminar = new Button("Eliminar");
        botonEliminar.setBounds(160, 320, 120, 30);
        add(botonEliminar);
    }

    // Método para los eventos de los botones
    private void configurarEventos() {


        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent evento) {
                System.exit(0);
            }
        });
    }
    // Permiten al controlador leer el formulario y conectar los botones.
    public TextField getCampoIdEmpleado() {
        return campoIdEmpleado;
    }

    public TextField getCampoNombreEmpleado() {
        return campoNombreEmpleado;
    }

    public TextField getCampoFechaInicio() {
        return campoFechaInicio;
    }

    public TextField getCampoFechaTermino() {
        return campoFechaTermino;
    }

    public Choice getSelectorTipoContrato() {
        return selectorTipoContrato;
    }

    public Checkbox getCasillaPlanSalud() {
        return casillaPlanSalud;
    }

    public Checkbox getCasillaAfp() {
        return casillaAfp;
    }

    public Button getBotonAgregar() {
        return botonAgregar;
    }

    public Button getBotonConsultar() {
        return botonConsultar;
    }

    public Button getBotonModificar() {
        return botonModificar;
    }

    public Button getBotonEliminar() {
        return botonEliminar;
    }

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }
}
