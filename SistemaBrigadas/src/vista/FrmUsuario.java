package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.Usuario;
import controlador.ControladorUsuario;
import utilidades.UIThemeManager;

public class FrmUsuario extends JFrame {
    
    // Componentes del formulario
    public JTextField txtUsuario, txtNombre, txtCorreo;
    public JPasswordField txtContrasena, txtConfirmarContrasena;
    public JTextArea txtObservaciones;
    public JComboBox<String> cmbPerfil, cmbEstado;
    public JButton btnGuardar, btnModificar, btnEliminar, btnLimpiar, btnBuscar, btnGenerarReporte;
    public JTable tblUsuarios;
    public JLabel lblMensaje;
    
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
    
    public FrmUsuario() {
        configurarEstilosGlobales();
        configurarVentana();
        crearComponentes();
        configurarLayout();
        configurarEventos();
        inicializarControlador();
        setLocationRelativeTo(null);
    }
    
    private void configurarVentana() {
        setTitle("Gestión de Usuarios - Sistema de Brigadas Médicas");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    private void crearComponentes() {
        // Campos de texto con estilo moderno
        txtUsuario = crearCampoTexto(20);
        txtNombre = crearCampoTexto(30);
        txtCorreo = crearCampoTexto(30);
        
        // Campos de contraseña
        txtContrasena = crearCampoContrasena(20);
        txtConfirmarContrasena = crearCampoContrasena(20);
        
        // Área de texto
        txtObservaciones = crearAreaTexto(3, 30);
        
        // Combo boxes
        String[] perfiles = {"Administrador", "Brigadista", "Doctor", "Coordinador"};
        cmbPerfil = crearComboBox(perfiles);
        
        String[] estados = {"Activo", "Inactivo", "Bloqueado", "Pendiente Activación"};
        cmbEstado = crearComboBox(estados);
        
        // Botones usando UIThemeManager
        btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
        btnModificar = UIThemeManager.crearBotonRedondeado("Modificar", "modificar");
        btnEliminar = UIThemeManager.crearBotonRedondeado("Eliminar", "eliminar");
        btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
        btnBuscar = UIThemeManager.crearBotonRedondeado("Buscar", "buscar");
        btnGenerarReporte = UIThemeManager.crearBotonRedondeado("Reporte", "reporte");
        
        // Tabla de usuarios
        String[] columnas = {"Usuario", "Nombre", "Perfil", "Correo", "Estado", "Fecha Creación"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblUsuarios = new JTable(modelo);
        configurarTabla();
        
        // Label de mensaje
        lblMensaje = crearLabelMensaje("Sistema de gestión de usuarios listo");
    }
    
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
        scrollFormulario.setPreferredSize(new Dimension(400, 0));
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
        panel.setPreferredSize(new Dimension(350, 0));
        
        // Título del formulario
        JLabel lblTitulo = crearLabel("FORMULARIO DE USUARIO", 18, Font.BOLD, UIThemeManager.COLOR_PRIMARIO);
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
        panel.add(lblMensaje);
        
        return panel;
    }
    
    private JPanel crearPanelCampos() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Usuario
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(crearLabel("Usuario:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtUsuario, gbc);
        
        // Nombre
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Nombre:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtNombre, gbc);
        
        // Correo
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Correo:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtCorreo, gbc);
        
        // Contraseña
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Contraseña:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtContrasena, gbc);
        
        // Confirmar contraseña
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Confirmar:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtConfirmarContrasena, gbc);
        
        // Perfil
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(crearLabel("Perfil:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(cmbPerfil, gbc);
        
        // Estado
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(crearLabel("Estado:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(cmbEstado, gbc);
        
        // Observaciones
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(crearLabel("Observaciones:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(txtObservaciones), gbc);
        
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
        JLabel lblTabla = crearLabel("LISTA DE USUARIOS REGISTRADOS", 18, Font.BOLD, UIThemeManager.COLOR_PRIMARIO);
        lblTabla.setHorizontalAlignment(SwingConstants.CENTER);
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        panel.add(lblTabla, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblUsuarios), BorderLayout.CENTER);
        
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
    
    private JTextField crearCampoTexto(int columnas) {
        JTextField campo = new JTextField(columnas);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(200, 35));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        return campo;
    }
    
    private JPasswordField crearCampoContrasena(int columnas) {
        JPasswordField campo = new JPasswordField(columnas);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(200, 35));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        return campo;
    }
    
    private JTextArea crearAreaTexto(int filas, int columnas) {
        JTextArea area = new JTextArea(filas, columnas);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        return area;
    }
    
    private JComboBox<String> crearComboBox(String[] opciones) {
        JComboBox<String> combo = new JComboBox<>(opciones);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setPreferredSize(new Dimension(200, 35));
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
        
        return combo;
    }
    
    private void configurarTabla() {
        // Configurar tabla
        tblUsuarios.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblUsuarios.setRowHeight(25);
        tblUsuarios.setGridColor(new Color(200, 200, 200));
        tblUsuarios.setSelectionBackground(new Color(100, 150, 200));
        tblUsuarios.setSelectionForeground(Color.WHITE);
        
        // Header styling - Aplicar estilos consistentes
        JTableHeader header = tblUsuarios.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(new Color(200, 200, 200));
        header.setForeground(Color.BLACK);
        header.setOpaque(true);
        header.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150)));
        
        // Alternating row colors para mejor legibilidad
        tblUsuarios.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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
        // Enter en campos
        txtUsuario.addActionListener(e -> txtNombre.requestFocus());
        txtNombre.addActionListener(e -> txtCorreo.requestFocus());
        txtCorreo.addActionListener(e -> txtContrasena.requestFocus());
        txtContrasena.addActionListener(e -> txtConfirmarContrasena.requestFocus());
        txtConfirmarContrasena.addActionListener(e -> cmbPerfil.requestFocus());
        cmbPerfil.addActionListener(e -> cmbEstado.requestFocus());
        
        // Selección en tabla
        tblUsuarios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarUsuarioSeleccionado();
            }
        });
    }
    
    // ========================================
    // INICIALIZACIÓN DEL CONTROLADOR
    // ========================================
    private void inicializarControlador() {
        try {
            new ControladorUsuario(this);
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
        txtUsuario.setText("");
        txtNombre.setText("");
        txtCorreo.setText("");
        txtContrasena.setText("");
        txtConfirmarContrasena.setText("");
        txtObservaciones.setText("");
        cmbPerfil.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        lblMensaje.setText("Formulario limpiado");
        
        // Limpiar selección de tabla
        tblUsuarios.clearSelection();
    }
    
    private void cargarUsuarioSeleccionado() {
        int fila = tblUsuarios.getSelectedRow();
        if (fila >= 0) {
            // Aquí se cargarían los datos del usuario seleccionado en el formulario
            lblMensaje.setText("Usuario seleccionado de la tabla");
        }
    }
    
    // ========================================
    // MÉTODOS GETTERS PARA EL CONTROLADOR
    // ========================================
    public String getUsuario() { return txtUsuario.getText().trim(); }
    public String getNombre() { return txtNombre.getText().trim(); }
    public String getCorreo() { return txtCorreo.getText().trim(); }
    public String getContrasena() { return new String(txtContrasena.getPassword()); }
    public String getConfirmarContrasena() { return new String(txtConfirmarContrasena.getPassword()); }
    public String getPerfil() { return (String) cmbPerfil.getSelectedItem(); }
    public String getEstado() { return (String) cmbEstado.getSelectedItem(); }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    
    public void cargarUsuarios(List<Usuario> usuarios) {
        DefaultTableModel modelo = (DefaultTableModel) tblUsuarios.getModel();
        modelo.setRowCount(0);
        
        for (Usuario usuario : usuarios) {
            Object[] fila = {
                usuario.getUsuario(),
                usuario.getNombre(),
                usuario.getPerfil(),
                usuario.getCorreo(),
                usuario.isActivo() ? "Activo" : "Inactivo",
                usuario.getFechaCreacion()
            };
            modelo.addRow(fila);
        }
        
        lblMensaje.setText("Datos cargados: " + usuarios.size() + " usuarios");
    }
}
