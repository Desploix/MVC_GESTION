package view;

//Librerias de Java AWT y Swing
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaEmpleado extends Frame {

    // Componentes de la interfaz gráfica
private TextField txtId;
private TextField txtNombre;
private TextField txtFechaInicio;
private TextField txtFechaTermino;

private Choice cmbTipoContrato;

private Checkbox chkPlanSalud;
private Checkbox chkAFP;

private Button btnAgregar;
private Button btnConsultar;
private Button btnModificar;
private Button btnEliminar;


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
        Label lblTitulo = new Label("Sistema de Gestión de Pagos");
    lblTitulo.setBounds(30, 30, 300, 30);
    lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
    add(lblTitulo);

    Label lblId = new Label("ID Empleado:");
    lblId.setBounds(30, 70, 100, 25);
    add(lblId);

    txtId = new TextField();
    txtId.setBounds(130, 70, 150, 25);
    add(txtId);

    Label lblNombre = new Label("Nombre:");
    lblNombre.setBounds(30, 105, 100, 25);
    add(lblNombre);

    txtNombre = new TextField();
    txtNombre.setBounds(130, 105, 150, 25);
    add(txtNombre);

    Label lblFechaInicio = new Label("Fecha Inicio:");
    lblFechaInicio.setBounds(30, 140, 100, 25);
    add(lblFechaInicio);

    txtFechaInicio = new TextField();
    txtFechaInicio.setBounds(130, 140, 150, 25);
    add(txtFechaInicio);

    Label lblFechaTermino = new Label("Fecha Término:");
    lblFechaTermino.setBounds(30, 175, 100, 25);
    add(lblFechaTermino);

    txtFechaTermino = new TextField();
    txtFechaTermino.setBounds(130, 175, 150, 25);
    add(txtFechaTermino);

    Label lblContrato = new Label("Tipo Contrato:");
    lblContrato.setBounds(30, 210, 100, 25);
    add(lblContrato);

    cmbTipoContrato = new Choice();
    cmbTipoContrato.add("Indefinido");
    cmbTipoContrato.add("Plazo fijo");
    cmbTipoContrato.add("Por obra");

    cmbTipoContrato.setBounds(130, 210, 150, 25);
    add(cmbTipoContrato);

    chkPlanSalud = new Checkbox("Plan de Salud");
    chkPlanSalud.setBounds(30, 245, 120, 25);
    add(chkPlanSalud);

    chkAFP = new Checkbox("AFP");
    chkAFP.setBounds(160, 245, 80, 25);
    add(chkAFP);
}

    // Método para configurar la tabla de datos
    private void configurarTablaDeDatos() {
        String[] columnas = {
            "ID", "Nombre", "Fecha Inicio", "Fecha Término",
            "Tipo Contrato", "Plan Salud", "AFP"
        };
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEmpleados = new JTable(modeloTabla);

        JScrollPane recuadro = new JScrollPane(tablaEmpleados);
        recuadro.setBounds(300, 70, 670, 285);
        recuadro.getViewport().setBackground(Color.WHITE);
        add(recuadro);
    }

    // Método para configurar los botones y sus eventos
    private void configurarBotonesDeEventos() {
        btnAgregar = new Button("Agregar");
        btnAgregar.setBounds(30, 280, 120, 30);
        add(btnAgregar);

        btnConsultar = new Button("Consultar");
        btnConsultar.setBounds(160, 280, 120, 30);
        add(btnConsultar);

        btnModificar = new Button("Modificar");
        btnModificar.setBounds(30, 320, 120, 30);
        add(btnModificar);

        btnEliminar = new Button("Eliminar");
        btnEliminar.setBounds(160, 320, 120, 30);
        add(btnEliminar);
    }

    // Método para los eventos de los botones
    private void configurarEventos() {
       

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }
}
