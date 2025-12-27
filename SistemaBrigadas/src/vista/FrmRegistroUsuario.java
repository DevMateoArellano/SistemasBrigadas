package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import utilidades.UIThemeManager;

public class FrmRegistroUsuario extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtUsuario, txtNombre, txtCorreo;
    public JPasswordField txtContrasena, txtConfirmarContrasena;
    public JComboBox<String> cmbPerfil;
    public JButton btnGuardar, btnLimpiar, btnVolver;
    public JLabel lblMensaje, lblTitulo;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmRegistroUsuario() {
        try {
            configurarEstilosGlobales();
            configurarVentana();
            crearComponentes();
            configurarLayout();
            configurarEventos();
            setLocationRelativeTo(null);
            
            System.out.println("✅ Formulario de registro de usuario inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al inicializar formulario de registro: " + e.getMessage());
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
        setTitle("Registro de Usuario - Sistema de Brigadas");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        try {
            System.out.println("🏗️ Creando componentes del formulario de registro...");
            
            // Título principal
            lblTitulo = crearLabelTitulo("REGISTRO DE USUARIO");
            
            // Campos de texto usando UIThemeManager
            txtUsuario = UIThemeManager.crearCampoTextoMaterial(20, "Ingrese el nombre de usuario");
            txtNombre = UIThemeManager.crearCampoTextoMaterial(25, "Ingrese el nombre completo");
            txtCorreo = UIThemeManager.crearCampoTextoMaterial(30, "Ingrese el correo electrónico");
            
            // Campos de contraseña
            txtContrasena = crearCampoPassword(20, "Ingrese la contraseña");
            txtConfirmarContrasena = crearCampoPassword(20, "Confirme la contraseña");
            
            // Combo box de perfil
            cmbPerfil = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione perfil", "Administrador", "Brigadista", "Profesional", "Usuario"});
            
            // Botones usando UIThemeManager
            btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
            btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
            btnVolver = UIThemeManager.crearBotonRedondeado("Volver", "default");
            
            // Mensaje
            lblMensaje = crearLabel("Complete todos los campos para registrar un nuevo usuario", 12, Font.PLAIN);
            lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
            
            System.out.println("✅ Componentes del formulario de registro creados exitosamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al crear componentes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear componentes del formulario de registro", e);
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
            panelPrincipal.add(panelContenido, BorderLayout.CENTER);
            
            add(panelPrincipal);
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar layout: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar layout del formulario de registro", e);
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
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Agregar componentes
        panel.add(lblTitulo);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(crearCampoFormulario("Usuario:", txtUsuario));
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(crearCampoFormulario("Nombre:", txtNombre));
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(crearCampoFormulario("Correo:", txtCorreo));
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(crearCampoFormulario("Perfil:", cmbPerfil));
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(crearCampoFormulario("Contraseña:", txtContrasena));
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(crearCampoFormulario("Confirmar:", txtConfirmarContrasena));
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
        
        panel.add(btnGuardar);
        panel.add(btnLimpiar);
        panel.add(btnVolver);
        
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
    
    // ========================================
    // CONFIGURACIÓN DE EVENTOS
    // ========================================
    private void configurarEventos() {
        try {
            // Eventos de los botones
            btnGuardar.addActionListener(e -> {
                try {
                    // Aquí se implementaría la lógica para guardar el usuario
                    mostrarMensaje("Funcionalidad de guardado no implementada");
                } catch (Exception ex) {
                    System.err.println("Error al guardar: " + ex.getMessage());
                    mostrarError("Error al guardar: " + ex.getMessage());
                }
            });
            
            btnLimpiar.addActionListener(e -> {
                try {
                    limpiarFormulario();
                } catch (Exception ex) {
                    System.err.println("Error al limpiar: " + ex.getMessage());
                    limpiarFormulario();
                }
            });
            
            btnVolver.addActionListener(e -> {
                try {
                    this.dispose();
                } catch (Exception ex) {
                    System.err.println("Error al volver: " + ex.getMessage());
                    this.dispose();
                }
            });
            
            // Enter en campos
            txtUsuario.addActionListener(e -> txtNombre.requestFocus());
            txtNombre.addActionListener(e -> txtCorreo.requestFocus());
            txtCorreo.addActionListener(e -> cmbPerfil.requestFocus());
            txtContrasena.addActionListener(e -> txtConfirmarContrasena.requestFocus());
            txtConfirmarContrasena.addActionListener(e -> btnGuardar.doClick());
            
            System.out.println("✅ Eventos del formulario de registro configurados correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar eventos: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar eventos del formulario de registro", e);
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
    
    public String getNombre() {
        try {
            return txtNombre.getText().trim();
        } catch (Exception e) {
            System.err.println("Error al obtener nombre: " + e.getMessage());
            return "";
        }
    }
    
    public String getCorreo() {
        try {
            return txtCorreo.getText().trim();
        } catch (Exception e) {
            System.err.println("Error al obtener correo: " + e.getMessage());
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
    
    public String getConfirmarContrasena() {
        try {
            return new String(txtConfirmarContrasena.getPassword());
        } catch (Exception e) {
            System.err.println("Error al obtener confirmar contraseña: " + e.getMessage());
            return "";
        }
    }
    
    public String getPerfil() {
        try {
            return (String) cmbPerfil.getSelectedItem();
        } catch (Exception e) {
            System.err.println("Error al obtener perfil: " + e.getMessage());
            return "";
        }
    }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void limpiarFormulario() {
        try {
            txtUsuario.setText("");
            txtNombre.setText("");
            txtCorreo.setText("");
            txtContrasena.setText("");
            txtConfirmarContrasena.setText("");
            cmbPerfil.setSelectedIndex(0);
            txtUsuario.requestFocus();
            lblMensaje.setText("Complete todos los campos para registrar un nuevo usuario");
            lblMensaje.setForeground(UIThemeManager.COLOR_TEXTO);
        } catch (Exception e) {
            System.err.println("Error al limpiar formulario: " + e.getMessage());
        }
    }
}
