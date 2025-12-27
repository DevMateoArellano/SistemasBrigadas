package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.Usuario;
import controlador.ControladorGestionUsuarios;
import utilidades.UIThemeManager;

public class FrmGestionUsuarios extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtCedula, txtNombres, txtApellidos, txtEmail;
    public JPasswordField txtPassword, txtConfirmarPassword;
    public JComboBox<String> cmbRol, cmbEstado;
    public JButton btnGuardar, btnModificar, btnEliminar, btnBuscar, btnGenerarReporte, btnLimpiar, btnVolverMenu;
    public JTable tblUsuarios;
    public JLabel lblMensaje;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private controlador.ControladorGestionUsuarios controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmGestionUsuarios(FrmMenuPrincipal parent) {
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
        setTitle("Gestión de Usuarios - Sistema de Brigadas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        // Campos de texto
        txtCedula = crearCampoTexto(15, "Ingrese la cédula del usuario");
        txtNombres = crearCampoTexto(25, "Ingrese los nombres del usuario");
        txtApellidos = crearCampoTexto(25, "Ingrese los apellidos del usuario");
        txtEmail = crearCampoTexto(30, "Ingrese el correo electrónico");
        
        // Campos de contraseña
        txtPassword = crearCampoPassword("Ingrese la contraseña");
        txtConfirmarPassword = crearCampoPassword("Confirme la contraseña");
        
        // Combo boxes
        cmbRol = crearComboBox(new String[]{"Seleccione rol", "Administrador", "Brigadista", "Profesional", "Usuario"});
        cmbEstado = crearComboBox(new String[]{"Seleccione estado", "Activo", "Inactivo", "Bloqueado", "Pendiente"});
        
        // Botones usando UIThemeManager
        btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
        btnModificar = UIThemeManager.crearBotonRedondeado("Modificar", "modificar");
        btnEliminar = UIThemeManager.crearBotonRedondeado("Eliminar", "eliminar");
        btnBuscar = UIThemeManager.crearBotonRedondeado("Buscar", "buscar");
        btnGenerarReporte = UIThemeManager.crearBotonRedondeado("Reporte", "reporte");
        btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
        btnVolverMenu = UIThemeManager.crearBotonRedondeado("Volver al Menú", "default");
        
        // Tabla
        tblUsuarios = crearTabla();
        
        // Label de mensaje
        lblMensaje = crearLabelMensaje("Sistema de gestión de usuarios listo");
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
        
        // Primera fila - Cédula
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(crearLabel("Cédula:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtCedula, gbc);
        
        // Segunda fila - Nombres
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Nombres:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtNombres, gbc);
        
        // Tercera fila - Apellidos
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Apellidos:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtApellidos, gbc);
        
        // Cuarta fila - Email
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Email:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtEmail, gbc);
        
        // Quinta fila - Contraseña
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Contraseña:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);
        
        // Sexta fila - Confirmar contraseña
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(crearLabel("Confirmar:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(txtConfirmarPassword, gbc);
        
        // Séptima fila - Rol
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(crearLabel("Rol:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(cmbRol, gbc);
        
        // Octava fila - Estado
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(crearLabel("Estado:", 12, Font.BOLD, UIThemeManager.COLOR_TEXTO), gbc);
        gbc.gridx = 1;
        panel.add(cmbEstado, gbc);
        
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
    
    private JPasswordField crearCampoPassword(String placeholder) {
        JPasswordField campo = new JPasswordField();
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
        String[] columnas = {"Cédula", "Nombres", "Apellidos", "Email", "Rol", "Estado"};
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
        txtCedula.addActionListener(e -> txtNombres.requestFocus());
        txtNombres.addActionListener(e -> txtApellidos.requestFocus());
        txtApellidos.addActionListener(e -> txtEmail.requestFocus());
        txtEmail.addActionListener(e -> txtPassword.requestFocus());
        txtPassword.addActionListener(e -> txtConfirmarPassword.requestFocus());
        txtConfirmarPassword.addActionListener(e -> cmbRol.requestFocus());
        cmbRol.addActionListener(e -> cmbEstado.requestFocus());
        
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
            controlador = new controlador.ControladorGestionUsuarios(this);
            lblMensaje.setText("Controlador inicializado correctamente");
        } catch (Exception e) {
            System.err.println("Error al inicializar controlador: " + e.getMessage());
            e.printStackTrace();
            lblMensaje.setText("Error al inicializar controlador");
        }
    }
    
    // ========================================
    // MÉTODOS DE FUNCIONALIDAD
    // ========================================
    public void limpiarFormulario() {
        txtCedula.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        txtConfirmarPassword.setText("");
        cmbRol.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        lblMensaje.setText("Formulario limpiado");
        
        // Limpiar selección de tabla
        tblUsuarios.clearSelection();
    }
    
    private void buscarUsuario() {
        String cedula = txtCedula.getText().trim();
        if (!cedula.isEmpty()) {
            lblMensaje.setText("Buscando usuario con cédula: " + cedula);
            // El controlador se encarga de la búsqueda
        } else {
            // Si no hay cédula, cargar todos los usuarios
            if (controlador != null) {
                // El controlador ya carga los usuarios automáticamente
                lblMensaje.setText("Mostrando todos los usuarios");
            }
        }
    }
    
    private void cargarUsuarioSeleccionado() {
        int fila = tblUsuarios.getSelectedRow();
        if (fila >= 0) {
            // Aquí se cargarían los datos del usuario seleccionado en el formulario
            lblMensaje.setText("Usuario seleccionado de la tabla");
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
    public String getCedula() { return txtCedula.getText().trim(); }
    public String getNombres() { return txtNombres.getText().trim(); }
    public String getApellidos() { return txtApellidos.getText().trim(); }
    public String getEmail() { return txtEmail.getText().trim(); }
    public String getPassword() { return new String(txtPassword.getPassword()); }
    public String getConfirmarPassword() { return new String(txtConfirmarPassword.getPassword()); }
    public String getRol() { return (String) cmbRol.getSelectedItem(); }
    public String getEstado() { return (String) cmbEstado.getSelectedItem(); }
    
    // Métodos de compatibilidad con el controlador
    public String getUsuario() { return getCedula(); }
    public String getContrasena() { return getPassword(); }
    public String getNombre() { return getNombres() + " " + getApellidos(); }
    public String getPerfil() { return getRol(); }
    public String getCorreo() { return getEmail(); }
    public String getConfirmarContrasena() { return getConfirmarPassword(); }
    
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
                usuario.getCedula(),
                usuario.getNombres(),
                usuario.getApellidos(),
                usuario.getEmail(),
                usuario.getRol(),
                usuario.getEstado()
            };
            modelo.addRow(fila);
        }
        
        lblMensaje.setText("Datos cargados: " + usuarios.size() + " usuarios");
    }
}
