package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.Comunidad;
import controlador.ControladorComunidad;
import utilidades.UIThemeManager;

public class FrmComunidad extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtCodigo, txtNombre, txtDireccion, txtTelefono;
    public JTextArea txtCaracteristicas;
    public JComboBox<String> cmbTipoComunidad, cmbEstado;
    public JSpinner spnPoblacion;
    public JButton btnGuardar, btnModificar, btnEliminar, btnBuscar, btnGenerarReporte, btnLimpiar, btnVolverMenu;
    public JTable tblComunidades;
    public JLabel lblMensaje;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private controlador.ControladorComunidad controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmComunidad(FrmMenuPrincipal parent) {
        configurarEstilosGlobales();
        configurarVentana();
        crearComponentes();
        configurarLayout();
        configurarEventos();
        inicializarControlador();
        setLocationRelativeTo(null);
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
        setTitle("Gestión de Comunidades - Sistema de Brigadas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        System.out.println("Creando componentes del formulario...");
        
        // Campos de texto usando el nuevo UIThemeManager
        System.out.println("Creando campos de texto...");
        txtCodigo = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese el código de la comunidad");
        txtNombre = UIThemeManager.crearCampoTextoMaterial(25, "Ingrese el nombre de la comunidad");
        txtDireccion = UIThemeManager.crearCampoTextoMaterial(30, "Ingrese la dirección de la comunidad");
        txtTelefono = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese el teléfono de contacto");
        
        // Área de texto
        txtCaracteristicas = crearAreaTexto(3, 25, "Ingrese características de la comunidad");
        
        // Spinner para población
        spnPoblacion = crearSpinnerPoblacion();
        
        // Combo boxes usando el nuevo UIThemeManager
        System.out.println("Creando combo boxes...");
        cmbTipoComunidad = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione tipo", "Urbana", "Rural", "Semi-urbana", "Indígena", "Otro"});
        cmbEstado = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione estado", "Activa", "Inactiva", "En desarrollo"});
        
        // Botones usando el nuevo UIThemeManager con bordes redondeados
        System.out.println("Creando botones...");
        btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
        btnModificar = UIThemeManager.crearBotonRedondeado("Modificar", "modificar");
        btnEliminar = UIThemeManager.crearBotonRedondeado("Eliminar", "eliminar");
        btnBuscar = UIThemeManager.crearBotonRedondeado("Buscar", "buscar");
        btnGenerarReporte = UIThemeManager.crearBotonRedondeado("Reporte", "reporte");
        btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
        btnVolverMenu = UIThemeManager.crearBotonRedondeado("Volver al Menú", "default");
        
        // Tabla
        tblComunidades = crearTabla();
        
        // Label de mensaje
        lblMensaje = crearLabelMensaje("Sistema de gestión de comunidades listo");
        
        System.out.println("Todos los componentes creados exitosamente");
    }
    
    // ========================================
    // CONFIGURACIÓN DEL LAYOUT
    // ========================================
    private void configurarLayout() {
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
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setPreferredSize(new Dimension(450, 0));
        panel.setMaximumSize(new Dimension(450, Integer.MAX_VALUE));
        
        // Título del formulario
        JLabel lblTitulo = crearLabel("FORMULARIO DE COMUNIDAD", 18, Font.BOLD, new Color(30, 136, 229));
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
        
        // Primera fila - Código
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(crearLabel("Código:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtCodigo, gbc);
        
        // Segunda fila - Nombre
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Nombre:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtNombre, gbc);
        
        // Tercera fila - Tipo de Comunidad
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Tipo:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbTipoComunidad, gbc);
        
        // Cuarta fila - Población
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Población:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(spnPoblacion, gbc);
        
        // Quinta fila - Dirección
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Dirección:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtDireccion, gbc);
        
        // Sexta fila - Teléfono
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(crearLabel("Teléfono:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtTelefono, gbc);
        
        // Séptima fila - Estado
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(crearLabel("Estado:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbEstado, gbc);
        
        // Octava fila - Características
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(crearLabel("Características:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(txtCaracteristicas), gbc);
        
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
        JLabel lblTabla = crearLabel("LISTA DE COMUNIDADES REGISTRADOS", 18, Font.BOLD, new Color(30, 136, 229));
        lblTabla.setHorizontalAlignment(SwingConstants.CENTER);
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        panel.add(lblTabla, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblComunidades), BorderLayout.CENTER);
        
        return panel;
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES ESTILIZADOS
    // ========================================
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
    
    private JSpinner crearSpinnerPoblacion() {
        SpinnerNumberModel modelo = new SpinnerNumberModel(100, 1, 1000000, 100);
        JSpinner spinner = new JSpinner(modelo);
        spinner.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        spinner.setPreferredSize(new Dimension(200, 35));
        spinner.setMinimumSize(new Dimension(200, 35));
        spinner.setMaximumSize(new Dimension(200, 35));
        
        // Estilizar el editor del spinner
        JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spinner.getEditor();
        editor.getTextField().setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        editor.getTextField().setBackground(Color.WHITE);
        editor.getTextField().setOpaque(true);
        
        return spinner;
    }
    
    private JTable crearTabla() {
        String[] columnas = {"Código", "Nombre", "Tipo", "Población", "Dirección", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabla.setRowHeight(30);
        tabla.setGridColor(new Color(200, 200, 200));
        tabla.setSelectionBackground(new Color(100, 150, 200));
        tabla.setSelectionForeground(Color.WHITE);
        
        // Header styling - Aplicar estilos consistentes
        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(200, 200, 200));
        header.setForeground(Color.BLACK);
        header.setOpaque(true);
        header.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150)));
        
        // Alternating row colors para mejor legibilidad
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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
        
        return tabla;
    }
    
    private JLabel crearLabelMensaje(String mensaje) {
        JLabel label = new JLabel(mensaje);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setForeground(Color.BLACK);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        return label;
    }
    
    // ========================================
    // CONFIGURACIÓN DE EVENTOS
    // ========================================
    private void configurarEventos() {
        // Los botones principales se configuran en el controlador
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnVolverMenu.addActionListener(e -> volverAlMenu());
        
        // Enter en campos
        txtCodigo.addActionListener(e -> txtNombre.requestFocus());
        txtNombre.addActionListener(e -> cmbTipoComunidad.requestFocus());
        cmbTipoComunidad.addActionListener(e -> spnPoblacion.requestFocus());
        // JSpinner no tiene addActionListener, usar ChangeListener
        spnPoblacion.addChangeListener(e -> txtDireccion.requestFocus());
        txtDireccion.addActionListener(e -> txtTelefono.requestFocus());
        txtTelefono.addActionListener(e -> cmbEstado.requestFocus());
        cmbEstado.addActionListener(e -> txtCaracteristicas.requestFocus());
        
        // Selección en tabla
        tblComunidades.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarComunidadSeleccionada();
            }
        });
    }
    
    // ========================================
    // INICIALIZACIÓN DEL CONTROLADOR
    // ========================================
    private void inicializarControlador() {
        try {
            controlador = new controlador.ControladorComunidad(this);
            if (controlador != null) {
                btnGuardar.addActionListener(e -> controlador.guardarComunidad());
                btnModificar.addActionListener(e -> controlador.modificarComunidad());
                btnEliminar.addActionListener(e -> controlador.eliminarComunidad());
                btnBuscar.addActionListener(e -> controlador.buscarComunidad());
                btnGenerarReporte.addActionListener(e -> controlador.generarReporte());
                lblMensaje.setText("Controlador y eventos configurados correctamente");
            } else {
                lblMensaje.setText("Error: Controlador no inicializado");
            }
            
        } catch (Exception e) {
            System.err.println("Error al configurar eventos: " + e.getMessage());
            e.printStackTrace();
            lblMensaje.setText("Error al configurar eventos del controlador");
        }
    }
    
    // ========================================
    // MÉTODOS DE FUNCIONALIDAD
    // ========================================
    public void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtCaracteristicas.setText("");
        cmbTipoComunidad.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        spnPoblacion.setValue(100);
        lblMensaje.setText("Formulario limpiado");
        
        // Limpiar selección de tabla
        tblComunidades.clearSelection();
    }
    
    private void buscarComunidad() {
        String codigo = txtCodigo.getText().trim();
        if (!codigo.isEmpty()) {
            lblMensaje.setText("Buscando comunidad con código: " + codigo);
            // El controlador se encarga de la búsqueda
        } else {
            // Si no hay código, cargar todas las comunidades
            if (controlador != null) {
                controlador.cargarDatos();
            }
        }
    }
    
    private void cargarComunidadSeleccionada() {
        int fila = tblComunidades.getSelectedRow();
        if (fila >= 0) {
            // Aquí se cargarían los datos de la comunidad seleccionada en el formulario
            lblMensaje.setText("Comunidad seleccionada de la tabla");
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
    
    // ========================================
    // MÉTODOS GETTERS PARA EL CONTROLADOR
    // ========================================
    public String getCodigo() { return txtCodigo.getText().trim(); }
    public String getNombre() { return txtNombre.getText().trim(); }
    public String getTipoComunidad() { return (String) cmbTipoComunidad.getSelectedItem(); }
    public int getPoblacion() { return (Integer) spnPoblacion.getValue(); }
    public String getDireccion() { return txtDireccion.getText().trim(); }
    public String getTelefono() { return txtTelefono.getText().trim(); }
    public String getEstado() { return (String) cmbEstado.getSelectedItem(); }
    public String getCaracteristicas() { return txtCaracteristicas.getText().trim(); }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    
    public void cargarComunidades(List<Comunidad> comunidades) {
        try {
            DefaultTableModel modelo = (DefaultTableModel) tblComunidades.getModel();
            modelo.setRowCount(0);
            
            if (comunidades != null && !comunidades.isEmpty()) {
                for (Comunidad comunidad : comunidades) {
                    Object[] fila = {
                        comunidad.getCodigo(),
                        comunidad.getNombre(),
                        comunidad.getTipoComunidad(),
                        comunidad.getPoblacionAproximada(),
                        comunidad.getDireccion(),
                        comunidad.getEstado()
                    };
                    modelo.addRow(fila);
                }
                lblMensaje.setText("Datos cargados: " + comunidades.size() + " comunidades");
            } else {
                lblMensaje.setText("No hay comunidades registradas");
            }
        } catch (Exception e) {
            System.err.println("Error al cargar comunidades en la tabla: " + e.getMessage());
            lblMensaje.setText("Error al cargar datos");
        }
    }
}
