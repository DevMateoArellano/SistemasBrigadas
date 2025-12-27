package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import controlador.ControladorLogin;
import utilidades.UIThemeManager;

public class FrmLoginMejorado extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtUsuario;
    public JPasswordField txtContrasena;
    public JButton btnLogin, btnRegistro, btnCerrar;
    public JLabel lblMensaje, lblUsuario, lblContrasena, lblTitulo;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private ControladorLogin controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmLoginMejorado() {
        try {
            configurarEstilosGlobales();
            configurarVentana();
            crearComponentes();
            configurarLayout();
            configurarEventos();
            inicializarControlador();
            setLocationRelativeTo(null);
            
            System.out.println("✅ Login form inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al inicializar login form: " + e.getMessage());
            e.printStackTrace();
            mostrarErrorDialog("Error al inicializar la interfaz: " + e.getMessage());
        }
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
            
            UIManager.put("Label.foreground", Color.BLACK);
            UIManager.put("TextField.background", Color.WHITE);
            UIManager.put("TextField.foreground", Color.BLACK);
            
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
        setTitle("Sistema de Brigadas Médicas - Login");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setUndecorated(true); // Ventana sin bordes para diseño moderno
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        try {
            System.out.println("🏗️ Creando componentes del login...");
            
            // Título principal
            lblTitulo = crearLabelTitulo("SISTEMA DE BRIGADAS MÉDICAS");
            
            // Labels
            lblUsuario = crearLabel("Usuario:", 14, Font.BOLD);
            lblContrasena = crearLabel("Contraseña:", 14, Font.BOLD);
            
            // Campos de texto usando UIThemeManager
            txtUsuario = UIThemeManager.crearCampoTextoMaterial(20, "Ingrese su nombre de usuario");
            txtContrasena = crearCampoPassword(20, "Ingrese su contraseña");
            
            // Botones usando UIThemeManager
            btnLogin = UIThemeManager.crearBotonRedondeado("Iniciar Sesión", "buscar");
            btnRegistro = UIThemeManager.crearBotonRedondeado("Registrarse", "default");
            btnCerrar = crearBotonCerrar();
            
            // Mensaje
            lblMensaje = crearLabel("Ingrese sus credenciales para acceder al sistema", 12, Font.PLAIN);
            lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
            
            System.out.println("✅ Componentes del login creados exitosamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al crear componentes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear componentes del login", e);
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DEL LAYOUT
    // ========================================
    private void configurarLayout() {
        try {
            setLayout(new BorderLayout());
            
            // Panel principal con gradiente
            JPanel panelPrincipal = crearPanelPrincipal();
            
            // Panel de contenido centrado
            JPanel panelContenido = crearPanelContenido();
            
            // Agregar componentes
            panelPrincipal.add(btnCerrar, BorderLayout.NORTH);
            panelPrincipal.add(panelContenido, BorderLayout.CENTER);
            
            add(panelPrincipal);
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar layout: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar layout del login", e);
        }
    }
    
    private JPanel crearPanelPrincipal() {
        return new JPanel() {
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
    }
    
    private JPanel crearPanelContenido() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        // Agregar componentes
        panel.add(lblTitulo);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(crearCampoFormulario("Usuario:", txtUsuario));
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(crearCampoFormulario("Contraseña:", txtContrasena));
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(crearPanelBotones());
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(lblMensaje);
        
        return panel;
    }
    
    private JPanel crearCampoFormulario(String label, JComponent componente) {
        JPanel panel = new JPanel(new BorderLayout(15, 0));
        panel.setOpaque(false);
        
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(UIThemeManager.COLOR_TEXTO);
        lbl.setPreferredSize(new Dimension(100, 25));
        
        panel.add(lbl, BorderLayout.WEST);
        panel.add(componente, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panel.setOpaque(false);
        
        panel.add(btnLogin);
        panel.add(btnRegistro);
        
        return panel;
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES ESTILIZADOS
    // ========================================
    private JLabel crearLabelTitulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 24));
        label.setForeground(UIThemeManager.COLOR_PRIMARIO);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }
    
    private JLabel crearLabel(String texto, int tamano, int estilo) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", estilo, tamano));
        label.setForeground(UIThemeManager.COLOR_TEXTO);
        return label;
    }
    
    private JPasswordField crearCampoPassword(int columnas, String placeholder) {
        JPasswordField campo = new JPasswordField(columnas);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(250, 40));
        campo.setToolTipText(placeholder);
        
        // Borde personalizado
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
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
    
    private JButton crearBotonCerrar() {
        JButton boton = new JButton("X");
        boton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        boton.setForeground(Color.WHITE);
        boton.setBackground(UIThemeManager.COLOR_ERROR);
        boton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setAlignmentX(Component.RIGHT_ALIGNMENT);
        
        // Hover effect
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                boton.setBackground(UIThemeManager.COLOR_ERROR.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                boton.setBackground(UIThemeManager.COLOR_ERROR);
            }
        });
        
        return boton;
    }
    
    // ========================================
    // CONFIGURACIÓN DE EVENTOS
    // ========================================
    private void configurarEventos() {
        try {
            // Eventos de los botones
            btnLogin.addActionListener(e -> {
                try {
                    if (controlador != null) {
                        // El controlador ya maneja el evento del botón
                        mostrarMensaje("Procesando login...");
                    } else {
                        mostrarMensaje("Controlador no inicializado");
                    }
                } catch (Exception ex) {
                    System.err.println("Error al iniciar sesión: " + ex.getMessage());
                    mostrarError("Error al iniciar sesión: " + ex.getMessage());
                }
            });
            
            btnRegistro.addActionListener(e -> {
                try {
                    // Aquí se abriría el formulario de registro
                    mostrarMensaje("Funcionalidad de registro no implementada");
                } catch (Exception ex) {
                    System.err.println("Error al abrir registro: " + ex.getMessage());
                    mostrarError("Error al abrir registro: " + ex.getMessage());
                }
            });
            
            btnCerrar.addActionListener(e -> {
                try {
                    int confirmacion = JOptionPane.showConfirmDialog(
                        this,
                        "¿Está seguro de cerrar la aplicación?",
                        "Confirmar Salida",
                        JOptionPane.YES_NO_OPTION
                    );
                    
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        System.exit(0);
                    }
                } catch (Exception ex) {
                    System.err.println("Error al cerrar: " + ex.getMessage());
                    System.exit(0);
                }
            });
            
            // Enter en campos
            txtUsuario.addActionListener(e -> txtContrasena.requestFocus());
            txtContrasena.addActionListener(e -> btnLogin.doClick());
            
            System.out.println("✅ Eventos del login configurados correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar eventos: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar eventos del login", e);
        }
    }
    
    // ========================================
    // INICIALIZACIÓN DEL CONTROLADOR
    // ========================================
    private void inicializarControlador() {
        try {
            controlador = new ControladorLogin(this, new modelo.UsuarioDAO());
            System.out.println("✅ Controlador del login inicializado correctamente");
        } catch (Exception e) {
            System.err.println("❌ Error al inicializar controlador: " + e.getMessage());
            e.printStackTrace();
            mostrarErrorDialog("Error al inicializar controlador: " + e.getMessage());
        }
    }
    
    // ========================================
    // MÉTODOS DE UTILIDAD
    // ========================================
    private void mostrarErrorDialog(String mensaje) {
        try {
            JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        } catch (Exception e) {
            System.err.println("Error al mostrar mensaje: " + e.getMessage());
        }
    }
    
    public void mostrarMensaje(String mensaje) {
        try {
            lblMensaje.setText(mensaje);
            lblMensaje.setForeground(UIThemeManager.COLOR_TEXTO);
        } catch (Exception e) {
            System.err.println("Error al mostrar mensaje: " + e.getMessage());
        }
    }
    
    public void mostrarError(String mensaje) {
        try {
            lblMensaje.setText("❌ " + mensaje);
            lblMensaje.setForeground(UIThemeManager.COLOR_ERROR);
        } catch (Exception e) {
            System.err.println("Error al mostrar error: " + e.getMessage());
        }
    }
    
    public void mostrarExito(String mensaje) {
        try {
            lblMensaje.setText("✅ " + mensaje);
            lblMensaje.setForeground(UIThemeManager.COLOR_EXITO);
        } catch (Exception e) {
            System.err.println("Error al mostrar éxito: " + e.getMessage());
        }
    }
    
    // ========================================
    // MÉTODOS GETTERS PARA EL CONTROLADOR
    // ========================================
    public String getUsuario() {
        try {
            return txtUsuario.getText().trim();
        } catch (Exception e) {
            System.err.println("Error al obtener usuario: " + e.getMessage());
            return "";
        }
    }
    
    public String getContrasena() {
        try {
            return new String(txtContrasena.getPassword());
        } catch (Exception e) {
            System.err.println("Error al obtener contraseña: " + e.getMessage());
            return "";
        }
    }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void limpiarFormulario() {
        try {
            txtUsuario.setText("");
            txtContrasena.setText("");
            txtUsuario.requestFocus();
            lblMensaje.setText("Ingrese sus credenciales para acceder al sistema");
            lblMensaje.setForeground(UIThemeManager.COLOR_TEXTO);
        } catch (Exception e) {
            System.err.println("Error al limpiar formulario: " + e.getMessage());
        }
    }
    
    public void cerrarVentana() {
        try {
            this.dispose();
        } catch (Exception e) {
            System.err.println("Error al cerrar ventana: " + e.getMessage());
        }
    }
}
