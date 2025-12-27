package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.List;
import modelo.Persona;
import controlador.ControladorPersona;
import utilidades.UIThemeManager;

public class FrmPersonaMejorado extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtCedula, txtNombres, txtApellidos, txtTelefono, txtDireccion;
    public JTextArea txtObservaciones;
    public JComboBox<String> cmbGenero, cmbNivelInstruccion, cmbComunidad, cmbGrupoPrioritario;
    public JFormattedTextField txtFechaNacimiento;
    public JButton btnGuardar, btnModificar, btnEliminar, btnBuscar, btnGenerarReporte, btnLimpiar, btnVolverMenu;
    public JTable tblPersonas;
    public JLabel lblMensaje;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private controlador.ControladorPersona controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmPersonaMejorado() {
        try {
            configurarEstilosGlobales();
            configurarVentana();
            crearComponentes();
            configurarLayout();
            configurarEventos();
            inicializarControlador();
            setLocationRelativeTo(null);
            
            System.out.println("Formulario de personas inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("Error al inicializar formulario de personas: " + e.getMessage());
            e.printStackTrace();
            mostrarErrorDialog("Error al inicializar la interfaz: " + e.getMessage());
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DE ESTILOS GLOBALES
    // ========================================
    private void configurarEstilosGlobales() {
        try {
            UIManager.put("Button.background", new Color(240, 240, 240));
            UIManager.put("Button.foreground", Color.BLACK);
            UIManager.put("TableHeader.background", new Color(200, 200, 200));
            UIManager.put("TableHeader.foreground", Color.BLACK);
            UIManager.put("Label.foreground", Color.BLACK);
            System.out.println("Estilos globales configurados correctamente");
        } catch (Exception e) {
            System.err.println("Error al configurar estilos globales: " + e.getMessage());
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DE LA VENTANA
    // ========================================
    private void configurarVentana() {
        setTitle("Gestión de Personas - Sistema de Brigadas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        try {
            System.out.println("Creando componentes del formulario de personas...");
            
            // Campos de texto usando UIThemeManager
            txtCedula = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese la cédula de identidad");
            txtNombres = UIThemeManager.crearCampoTextoMaterial(20, "Ingrese los nombres");
            txtApellidos = UIThemeManager.crearCampoTextoMaterial(20, "Ingrese los apellidos");
            txtTelefono = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese el teléfono");
            txtDireccion = UIThemeManager.crearCampoTextoMaterial(25, "Ingrese la dirección");
            
            // Área de texto
            txtObservaciones = crearAreaTexto(3, 20, "Ingrese observaciones adicionales");
            
            // Campo de fecha
            txtFechaNacimiento = crearCampoFecha();
            
            // Combo boxes usando UIThemeManager
            cmbGenero = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione género", "Masculino", "Femenino", "Otro"});
            cmbNivelInstruccion = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione nivel", "Primaria", "Secundaria", "Técnico", "Universitario", "Postgrado"});
            cmbComunidad = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione comunidad"});
            cmbGrupoPrioritario = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione grupo", "Niños", "Adultos mayores", "Mujeres embarazadas", "Personas con discapacidad", "Otros"});
            
            // Botones usando UIThemeManager
            btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
            btnModificar = UIThemeManager.crearBotonRedondeado("Modificar", "modificar");
            btnEliminar = UIThemeManager.crearBotonRedondeado("Eliminar", "eliminar");
            btnBuscar = UIThemeManager.crearBotonRedondeado("Buscar", "buscar");
            btnGenerarReporte = UIThemeManager.crearBotonRedondeado("Reporte", "reporte");
            btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
            btnVolverMenu = UIThemeManager.crearBotonRedondeado("Volver al Menú", "default");
            
            // Tabla
            tblPersonas = new JTable();
            configurarTabla();
            
            // Mensaje
            lblMensaje = crearLabel("Complete los campos para registrar una nueva persona", 12, Font.PLAIN);
            lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
            
            System.out.println("Componentes del formulario de personas creados exitosamente");
            
        } catch (Exception e) {
            System.err.println("Error al crear componentes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear componentes del formulario de personas", e);
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DEL LAYOUT
    // ========================================
    private void configurarLayout() {
        try {
            setLayout(new BorderLayout());
            
            // Panel principal
            JPanel panelPrincipal = new JPanel(new BorderLayout());
            panelPrincipal.setBackground(new Color(245, 245, 245));
            
            // Panel izquierdo (formulario)
            JPanel panelIzquierdo = crearPanelFormulario();
            
            // Panel derecho (tabla)
            JPanel panelDerecho = crearPanelTabla();
            
            // Agregar paneles
            panelPrincipal.add(panelIzquierdo, BorderLayout.WEST);
            panelPrincipal.add(panelDerecho, BorderLayout.CENTER);
            
            add(panelPrincipal);
            
        } catch (Exception e) {
            System.err.println("Error al configurar layout: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar el layout", e);
        }
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setPreferredSize(new Dimension(450, 0));
        panel.setMaximumSize(new Dimension(450, Integer.MAX_VALUE));
        
        // Título del formulario
        JLabel lblTitulo = crearLabel("FORMULARIO DE PERSONAS", 18, Font.BOLD, new Color(30, 136, 229));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 25, 0));
        
        // Panel de campos
        JPanel panelCampos = crearPanelCampos();
        
        // Panel de botones
        JPanel panelBotones = crearPanelBotones();
        
        // Agregar componentes
        panel.add(lblTitulo);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(panelCampos);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));
        panel.add(panelBotones);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(btnVolverMenu);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(lblMensaje);
        
        return panel;
    }
    
    private JPanel crearPanelCampos() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Primera fila - Cédula
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(crearLabel("Cédula:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtCedula, gbc);
        
        // Segunda fila - Nombres
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Nombres:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtNombres, gbc);
        
        // Tercera fila - Apellidos
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Apellidos:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtApellidos, gbc);
        
        // Cuarta fila - Fecha de Nacimiento
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Fecha Nacimiento:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtFechaNacimiento, gbc);
        
        // Quinta fila - Género
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Género:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbGenero, gbc);
        
        // Sexta fila - Teléfono
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(crearLabel("Teléfono:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtTelefono, gbc);
        
        // Séptima fila - Dirección
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(crearLabel("Dirección:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtDireccion, gbc);
        
        // Octava fila - Nivel de Instrucción
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(crearLabel("Nivel Instrucción:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbNivelInstruccion, gbc);
        
        // Novena fila - Comunidad
        gbc.gridx = 0; gbc.gridy = 8;
        panel.add(crearLabel("Comunidad:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbComunidad, gbc);
        
        // Décima fila - Grupo Prioritario
        gbc.gridx = 0; gbc.gridy = 9;
        panel.add(crearLabel("Grupo Prioritario:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbGrupoPrioritario, gbc);
        
        // Undécima fila - Observaciones
        gbc.gridx = 0; gbc.gridy = 10;
        panel.add(crearLabel("Observaciones:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(txtObservaciones), gbc);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        
        // Panel superior para botones principales
        JPanel panelSuperior = new JPanel(new GridLayout(2, 3, 10, 10));
        panelSuperior.setOpaque(false);
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Agregar botones con verificación de null
        if (btnGuardar != null) panelSuperior.add(btnGuardar);
        if (btnModificar != null) panelSuperior.add(btnModificar);
        if (btnEliminar != null) panelSuperior.add(btnEliminar);
        if (btnBuscar != null) panelSuperior.add(btnBuscar);
        if (btnGenerarReporte != null) panelSuperior.add(btnGenerarReporte);
        if (btnLimpiar != null) panelSuperior.add(btnLimpiar);
        
        panel.add(panelSuperior);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(btnVolverMenu);
        
        return panel;
    }
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título de la tabla
        JLabel lblTabla = crearLabel("LISTA DE PERSONAS REGISTRADAS", 18, Font.BOLD, new Color(30, 136, 229));
        lblTabla.setHorizontalAlignment(SwingConstants.CENTER);
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        panel.add(lblTabla, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblPersonas), BorderLayout.CENTER);
        
        return panel;
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES ESTILIZADOS
    // ========================================
    private JLabel crearLabel(String texto, int tamano, int estilo) {
        return crearLabel(texto, tamano, estilo, Color.BLACK);
    }
    
    private JLabel crearLabel(String texto, int tamano, int estilo, Color color) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", estilo, tamano));
        label.setForeground(color);
        return label;
    }
    
    private JTextArea crearAreaTexto(int filas, int columnas, String placeholder) {
        JTextArea area = new JTextArea(filas, columnas);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        area.setToolTipText(placeholder);
        
        return area;
    }
    
    private JFormattedTextField crearCampoFecha() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        JFormattedTextField campo = new JFormattedTextField(formato);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        campo.setPreferredSize(new Dimension(200, 35));
        campo.setMinimumSize(new Dimension(200, 35));
        campo.setMaximumSize(new Dimension(200, 35));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        campo.setToolTipText("Ingrese la fecha de nacimiento (dd/mm/aaaa)");
        campo.setOpaque(true);
        campo.setBackground(Color.WHITE);
        
        return campo;
    }
    
    private void configurarTabla() {
        String[] columnas = {"Cédula", "Nombres", "Apellidos", "Fecha Nacimiento", "Género", "Teléfono", "Dirección", "Nivel Instrucción", "Comunidad", "Grupo Prioritario"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tblPersonas.setModel(modelo);
        tblPersonas.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblPersonas.setRowHeight(30);
        tblPersonas.setGridColor(new Color(200, 200, 200));
        tblPersonas.setSelectionBackground(new Color(100, 150, 200));
        tblPersonas.setSelectionForeground(Color.WHITE);
        
        // Header styling - Aplicar estilos consistentes
        JTableHeader header = tblPersonas.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(200, 200, 200));
        header.setForeground(Color.BLACK);
        header.setOpaque(true);
        header.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150)));
        
        // Alternating row colors para mejor legibilidad
        tblPersonas.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (c instanceof JLabel) {
                    JLabel label = (JLabel) c;
                    label.setForeground(Color.BLACK);
                    if (!isSelected) {
                        if (row % 2 == 0) {
                            label.setBackground(Color.WHITE);
                        } else {
                            label.setBackground(new Color(245, 245, 245));
                        }
                    } else {
                        label.setBackground(new Color(100, 150, 200));
                        label.setForeground(Color.WHITE);
                    }
                    label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                }
                return c;
            }
        });
    }
    
    // ========================================
    // CONFIGURACIÓN DE EVENTOS
    // ========================================
    private void configurarEventos() {
        try {
            // Los botones principales se configuran en el controlador
            btnLimpiar.addActionListener(e -> limpiarFormulario());
            btnVolverMenu.addActionListener(e -> volverAlMenu());
            
            // Enter en campos
            txtCedula.addActionListener(e -> txtNombres.requestFocus());
            txtNombres.addActionListener(e -> txtApellidos.requestFocus());
            txtApellidos.addActionListener(e -> txtFechaNacimiento.requestFocus());
            txtFechaNacimiento.addActionListener(e -> cmbGenero.requestFocus());
            cmbGenero.addActionListener(e -> txtTelefono.requestFocus());
            txtTelefono.addActionListener(e -> txtDireccion.requestFocus());
            txtDireccion.addActionListener(e -> cmbNivelInstruccion.requestFocus());
            cmbNivelInstruccion.addActionListener(e -> cmbComunidad.requestFocus());
            cmbComunidad.addActionListener(e -> cmbGrupoPrioritario.requestFocus());
            cmbGrupoPrioritario.addActionListener(e -> txtObservaciones.requestFocus());
            
            // Selección en tabla
            tblPersonas.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    cargarPersonaSeleccionada();
                }
            });
            
            System.out.println("Eventos del formulario de personas configurados correctamente");
            
        } catch (Exception e) {
            System.err.println("Error al configurar eventos: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar eventos", e);
        }
    }
    
    // ========================================
    // INICIALIZACIÓN DEL CONTROLADOR
    // ========================================
    private void inicializarControlador() {
        try {
            controlador = new controlador.ControladorPersona(this);
            if (controlador != null) {
                btnGuardar.addActionListener(e -> controlador.guardarPersona());
                btnModificar.addActionListener(e -> controlador.modificarPersona());
                btnEliminar.addActionListener(e -> controlador.eliminarPersona());
                btnBuscar.addActionListener(e -> controlador.buscarPersona());
                btnGenerarReporte.addActionListener(e -> controlador.generarReporte());
                lblMensaje.setText("Controlador y eventos configurados correctamente");
            } else {
                lblMensaje.setText("Error: Controlador no inicializado");
            }
            
            System.out.println("Controlador de personas inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("Error al inicializar controlador: " + e.getMessage());
            e.printStackTrace();
            lblMensaje.setText("Error al inicializar el controlador");
        }
    }
    
    // ========================================
    // MÉTODOS DE FUNCIONALIDAD
    // ========================================
    public void limpiarFormulario() {
        txtCedula.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        txtObservaciones.setText("");
        txtFechaNacimiento.setText("");
        cmbGenero.setSelectedIndex(0);
        cmbNivelInstruccion.setSelectedIndex(0);
        cmbComunidad.setSelectedIndex(0);
        cmbGrupoPrioritario.setSelectedIndex(0);
        lblMensaje.setText("Formulario limpiado");
        
        // Limpiar selección de tabla
        tblPersonas.clearSelection();
    }
    
    private void buscarPersona() {
        String cedula = txtCedula.getText().trim();
        if (!cedula.isEmpty()) {
            lblMensaje.setText("Buscando persona con cédula: " + cedula);
            // El controlador se encarga de la búsqueda
        } else {
            // Si no hay cédula, cargar todas las personas
            if (controlador != null) {
                controlador.cargarDatos();
            }
        }
    }
    
    private void cargarPersonaSeleccionada() {
        int fila = tblPersonas.getSelectedRow();
        if (fila >= 0) {
            // Aquí se cargarían los datos de la persona seleccionada en el formulario
            lblMensaje.setText("Persona seleccionada de la tabla");
        }
    }
    
    private void volverAlMenu() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de volver al menú principal?",
            "Confirmar Salida",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            this.dispose();
        }
    }
    
    private void mostrarErrorDialog(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    // ========================================
    // MÉTODOS GETTERS PARA EL CONTROLADOR
    // ========================================
    public String getCedula() { return txtCedula.getText().trim(); }
    public String getNombres() { return txtNombres.getText().trim(); }
    public String getApellidos() { return txtApellidos.getText().trim(); }
    public String getTelefono() { return txtTelefono.getText().trim(); }
    public String getDireccion() { return txtDireccion.getText().trim(); }
    public String getObservaciones() { return txtObservaciones.getText().trim(); }
    public String getFechaNacimiento() { return txtFechaNacimiento.getText().trim(); }
    public String getGenero() { return (String) cmbGenero.getSelectedItem(); }
    public String getNivelInstruccion() { return (String) cmbNivelInstruccion.getSelectedItem(); }
    public String getComunidad() { return (String) cmbComunidad.getSelectedItem(); }
    public String getGrupoPrioritario() { return (String) cmbGrupoPrioritario.getSelectedItem(); }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    
    public void cargarPersonas(List<Persona> personas) {
        try {
            DefaultTableModel modelo = (DefaultTableModel) tblPersonas.getModel();
            modelo.setRowCount(0);
            
            if (personas != null && !personas.isEmpty()) {
                for (Persona persona : personas) {
                    Object[] fila = {
                        persona.getCedula(),
                        persona.getNombres(),
                        "", // Apellidos no disponible en el modelo
                        persona.getFechaNacimiento(),
                        persona.getGenero(),
                        "", // Teléfono no disponible en el modelo
                        "", // Dirección no disponible en el modelo
                        persona.getNivelInstruccion(),
                        persona.getComunidad(),
                        persona.getGrupoPrioritario()
                    };
                    modelo.addRow(fila);
                }
                lblMensaje.setText("Datos cargados: " + personas.size() + " personas");
            } else {
                lblMensaje.setText("No hay personas registradas");
            }
        } catch (Exception e) {
            System.err.println("Error al cargar personas en la tabla: " + e.getMessage());
            lblMensaje.setText("Error al cargar datos");
        }
    }
}
