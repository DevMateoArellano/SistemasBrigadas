package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.Rol;
import controlador.ControladorRol;
import utilidades.UIThemeManager;

public class FrmGestionRoles extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    private JTextField txtCodigo, txtNombre, txtDescripcion;
    private JTextArea txtPermisos;
    private JComboBox<String> cmbEstado;
    public JButton btnGuardar, btnModificar, btnEliminar, btnBuscar, btnGenerarReporte, btnLimpiar, btnVolverMenu;
    public JTable tblRoles;
    public JLabel lblMensaje;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private controlador.ControladorRol controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmGestionRoles() {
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
            // Configurar estilos consistentes para toda la aplicación
            UIManager.put("Button.background", new Color(240, 240, 240));
            UIManager.put("Button.foreground", Color.BLACK);
            UIManager.put("Button.contentAreaFilled", false);
            UIManager.put("Button.opaque", true);
            
            UIManager.put("TableHeader.background", new Color(200, 200, 200));
            UIManager.put("TableHeader.foreground", Color.BLACK);
            UIManager.put("TableHeader.opaque", true);
            
            UIManager.put("Label.foreground", Color.BLACK);
            UIManager.put("TextField.background", Color.WHITE);
            UIManager.put("TextField.foreground", Color.BLACK);
            UIManager.put("ComboBox.background", Color.WHITE);
            UIManager.put("ComboBox.foreground", Color.BLACK);
            
            System.out.println("✅ Estilos globales configurados correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar estilos globales: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DE LA VENTANA
    // ========================================
    private void configurarVentana() {
        setTitle("Gestión de Roles - Sistema de Brigadas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        // Campos de texto
        txtCodigo = crearCampoTexto(15, "Ingrese el código del rol");
        txtNombre = crearCampoTexto(25, "Ingrese el nombre del rol");
        txtDescripcion = crearCampoTexto(30, "Ingrese la descripción del rol");
        
        // Área de texto
        txtPermisos = crearAreaTexto(3, 25, "Ingrese los permisos del rol");
        
        // Combo boxes
        cmbEstado = crearComboBox(new String[]{"Seleccione estado", "Activo", "Inactivo", "En desarrollo"});
        
        // Botones usando UIThemeManager
        btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
        btnModificar = UIThemeManager.crearBotonRedondeado("Modificar", "modificar");
        btnEliminar = UIThemeManager.crearBotonRedondeado("Eliminar", "eliminar");
        btnBuscar = UIThemeManager.crearBotonRedondeado("Buscar", "buscar");
        btnGenerarReporte = UIThemeManager.crearBotonRedondeado("Reporte", "reporte");
        btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
        btnVolverMenu = UIThemeManager.crearBotonRedondeado("Volver al Menú", "default");
        
        // Tabla
        tblRoles = crearTabla();
        
        // Label de mensaje
        lblMensaje = crearLabelMensaje("Sistema de gestión de roles listo");
    }
    
    // ========================================
    // CONFIGURACIÓN DEL LAYOUT
    // ========================================
    private void configurarLayout() {
        setLayout(new BorderLayout());
        
        // Panel principal con gradiente
        JPanel panelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Gradiente de fondo
                GradientPaint gradient = new GradientPaint(
                    0, 0, UIThemeManager.COLOR_FONDO,
                    0, getHeight(), new Color(250, 250, 250)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        panelPrincipal.setLayout(new BorderLayout());
        
        // Panel izquierdo (formulario) con scroll
        JScrollPane scrollFormulario = new JScrollPane(crearPanelFormulario());
        scrollFormulario.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollFormulario.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollFormulario.setPreferredSize(new Dimension(450, 0));
        scrollFormulario.setBorder(BorderFactory.createEmptyBorder());
        
        // Panel derecho (tabla) con scroll
        JScrollPane scrollTabla = new JScrollPane(crearPanelTabla());
        scrollTabla.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollTabla.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollTabla.setBorder(BorderFactory.createEmptyBorder());
        
        // Agregar paneles con scroll
        panelPrincipal.add(scrollFormulario, BorderLayout.WEST);
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);
        
        add(panelPrincipal);
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setPreferredSize(new Dimension(400, 0));
        
        // Título del formulario
        JLabel lblTitulo = crearLabel("FORMULARIO DE ROL", 18, Font.BOLD, UIThemeManager.COLOR_PRIMARIO);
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
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Primera fila - Código
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(crearLabel("Código:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtCodigo, gbc);
        
        // Segunda fila - Nombre
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Nombre:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtNombre, gbc);
        
        // Tercera fila - Descripción
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Descripción:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtDescripcion, gbc);
        
        // Cuarta fila - Estado
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Estado:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(cmbEstado, gbc);
        
        // Quinta fila - Permisos
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Permisos:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(txtPermisos), gbc);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setOpaque(false);
        
        panel.add(btnGuardar);
        panel.add(btnModificar);
        panel.add(btnEliminar);
        panel.add(btnBuscar);
        panel.add(btnGenerarReporte);
        panel.add(btnLimpiar);
        
        return panel;
    }
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título de la tabla
        JLabel lblTabla = crearLabel("LISTA DE ROLES REGISTRADOS", 18, Font.BOLD, UIThemeManager.COLOR_PRIMARIO);
        lblTabla.setHorizontalAlignment(SwingConstants.CENTER);
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        panel.add(lblTabla, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblRoles), BorderLayout.CENTER);
        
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
    
    private JTextField crearCampoTexto(int columnas, String placeholder) {
        JTextField campo = new JTextField(columnas);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(250, 40));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        campo.setToolTipText(placeholder);
        
        // Focus effects
        campo.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent evt) {
                campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIThemeManager.COLOR_PRIMARIO, 2),
                    BorderFactory.createEmptyBorder(9, 14, 9, 14)
                ));
            }
            public void focusLost(FocusEvent evt) {
                campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
            }
        });
        
        return campo;
    }
    
    private JTextArea crearAreaTexto(int filas, int columnas, String placeholder) {
        JTextArea area = new JTextArea(filas, columnas);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        area.setToolTipText(placeholder);
        
        return area;
    }
    
    private JComboBox<String> crearComboBox(String[] opciones) {
        JComboBox<String> combo = new JComboBox<>(opciones);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setPreferredSize(new Dimension(250, 40));
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        return combo;
    }
    
    private JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        boton.setForeground(UIThemeManager.COLOR_BLANCO);
        boton.setBackground(colorFondo);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                boton.setBackground(colorFondo.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                boton.setBackground(colorFondo);
            }
        });
        
        return boton;
    }
    
    private JTable crearTabla() {
        String[] columnas = {"Código", "Nombre", "Descripción", "Estado", "Permisos"};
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
        label.setForeground(UIThemeManager.COLOR_TEXTO);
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
        txtNombre.addActionListener(e -> txtDescripcion.requestFocus());
        txtDescripcion.addActionListener(e -> cmbEstado.requestFocus());
        cmbEstado.addActionListener(e -> txtPermisos.requestFocus());
        
        // Selección en tabla
        tblRoles.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarRolSeleccionado();
            }
        });
    }
    
    // ========================================
    // INICIALIZACIÓN DEL CONTROLADOR
    // ========================================
    private void inicializarControlador() {
        try {
            controlador = new controlador.ControladorRol(this);
            lblMensaje.setText("Controlador y eventos configurados correctamente");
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
        txtDescripcion.setText("");
        txtPermisos.setText("");
        cmbEstado.setSelectedIndex(0);
        lblMensaje.setText("Formulario limpiado");
        
        // Limpiar selección de tabla
        tblRoles.clearSelection();
    }
    
    private void buscarRol() {
        String codigo = txtCodigo.getText().trim();
        if (!codigo.isEmpty()) {
            lblMensaje.setText("Buscando rol con código: " + codigo);
            // El controlador se encarga de la búsqueda
        } else {
            // Si no hay código, cargar todos los roles
            if (controlador != null) {
                controlador.cargarDatos();
            }
        }
    }
    
    private void cargarRolSeleccionado() {
        int fila = tblRoles.getSelectedRow();
        if (fila >= 0) {
            // Aquí se cargarían los datos del rol seleccionado en el formulario
            lblMensaje.setText("Rol seleccionado de la tabla");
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
    public String getDescripcion() { return txtDescripcion.getText().trim(); }
    public String getEstado() { return (String) cmbEstado.getSelectedItem(); }
    public String getPermisos() { return txtPermisos.getText().trim(); }
    
    // Getters para los componentes de la vista
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnModificar() { return btnModificar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JButton getBtnBuscar() { return btnBuscar; }
    public JButton getBtnGenerarReporte() { return btnGenerarReporte; }
    public JLabel getLblMensaje() { return lblMensaje; }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    
    public void cargarRoles(List<Rol> roles) {
        DefaultTableModel modelo = (DefaultTableModel) tblRoles.getModel();
        modelo.setRowCount(0);
        
        for (Rol rol : roles) {
            Object[] fila = {
                rol.getCodigo(),
                rol.getNombre(),
                rol.getDescripcion(),
                rol.getEstado(),
                rol.getPermisos()
            };
            modelo.addRow(fila);
        }
        
        lblMensaje.setText("Datos cargados: " + roles.size() + " roles");
    }
}
