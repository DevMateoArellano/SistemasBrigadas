package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.Usuario;
import utilidades.UIThemeManager;

public class FrmMenuPrincipal extends JFrame {
    
    // ========================================
    // COMPONENTES PRINCIPALES
    // ========================================
    private JPanel panelPrincipal;
    private JPanel panelLateral;
    private JPanel panelContenido;
    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    private JLabel lblUsuario;
    private JLabel lblRol;
    
    // Usuario autenticado
    private Usuario usuarioAutenticado;
    
    // ========================================
    // CONSTRUCTORES
    // ========================================
    public FrmMenuPrincipal() {
        this(null);
    }
    
    public FrmMenuPrincipal(Usuario usuario) {
        try {
            this.usuarioAutenticado = usuario;
            configurarEstilosGlobales();
            configurarVentana();
            crearComponentes();
            configurarLayout();
            configurarEventos();
            
            if (usuario != null) {
                configurarUsuario(usuario);
            }
            setLocationRelativeTo(null);
            
            System.out.println("✅ Menú principal inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al inicializar menú principal: " + e.getMessage());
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
        setTitle("Sistema de Brigadas Médicas - Dashboard");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        try {
            System.out.println("🏗️ Creando componentes del menú principal...");
            
            // Labels principales usando UIThemeManager
            lblTitulo = crearLabelTitulo("SISTEMA DE BRIGADAS MÉDICAS");
            lblSubtitulo = crearLabelSubtitulo("Gestión Integral de Servicios Comunitarios");
            lblUsuario = crearLabelInfo("Usuario: ");
            lblRol = crearLabelInfo("Rol: ");
            
            // Panel principal con gradiente
            panelPrincipal = new JPanel() {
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
            
            // Panel lateral (menú)
            panelLateral = crearPanelLateral();
            
            // Panel de contenido
            panelContenido = crearPanelContenido();
            
            System.out.println("✅ Componentes del menú principal creados exitosamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al crear componentes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear componentes del menú principal", e);
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DEL LAYOUT
    // ========================================
    private void configurarLayout() {
        try {
            setLayout(new BorderLayout());
            
            // Agregar paneles
            add(panelPrincipal);
            panelPrincipal.add(panelLateral, BorderLayout.WEST);
            panelPrincipal.add(panelContenido, BorderLayout.CENTER);
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar layout: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar layout del menú principal", e);
        }
    }
    
    // ========================================
    // CREACIÓN DEL PANEL LATERAL (MENÚ)
    // ========================================
    private JPanel crearPanelLateral() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(UIThemeManager.COLOR_PRIMARIO_OSCURO);
        panel.setPreferredSize(new Dimension(280, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        
        // Logo/Título del sistema
        JLabel lblLogo = new JLabel("SISTEMA");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblLogo.setForeground(UIThemeManager.COLOR_BLANCO);
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        lblLogo.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        
        // Título del sistema
        JLabel lblTituloSistema = new JLabel("SISTEMA DE");
        lblTituloSistema.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTituloSistema.setForeground(UIThemeManager.COLOR_BLANCO);
        lblTituloSistema.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel lblTituloSistema2 = new JLabel("BRIGADAS");
        lblTituloSistema2.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTituloSistema2.setForeground(UIThemeManager.COLOR_ACENTO);
        lblTituloSistema2.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Separador
        JSeparator separador = new JSeparator();
        separador.setForeground(UIThemeManager.COLOR_PRIMARIO_CLARO);
        separador.setMaximumSize(new Dimension(250, 2));
        
        // Módulos implementados
        JButton btnPersonas = crearBotonNavegacion("Gestión de Personas", "PERSONAS");
        JButton btnComunidades = crearBotonNavegacion("Gestión de Comunidades", "COMUNIDADES");
        JButton btnFamilias = crearBotonNavegacion("Gestión de Familias", "FAMILIAS");
        JButton btnProfesionales = crearBotonNavegacion("Gestión de Profesionales", "PROFESIONALES");
        JButton btnVisitas = crearBotonNavegacion("Gestión de Visitas", "VISITAS");
        JButton btnRegistrosMedicos = crearBotonNavegacion("Registros Médicos", "REGISTROS");
        JButton btnUsuarios = crearBotonNavegacion("Gestión de Usuarios", "USUARIOS");
        JButton btnRoles = crearBotonNavegacion("Gestión de Roles", "ROLES");
        
        // Separador antes del botón de cerrar sesión
        JSeparator separador2 = new JSeparator();
        separador2.setForeground(UIThemeManager.COLOR_PRIMARIO_CLARO);
        separador2.setMaximumSize(new Dimension(250, 2));
        
        // Botón de cerrar sesión
        JButton btnCerrarSesion = crearBotonNavegacion("CERRAR SESIÓN", "CERRAR_SESION");
        btnCerrarSesion.setBackground(new Color(220, 53, 69)); // Rojo más suave
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setContentAreaFilled(true);
        
        // Agregar componentes al panel lateral
        panel.add(lblLogo);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(lblTituloSistema);
        panel.add(lblTituloSistema2);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(separador);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(btnPersonas);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(btnComunidades);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(btnFamilias);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(btnProfesionales);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(btnVisitas);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(btnRegistrosMedicos);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(btnUsuarios);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(btnRoles);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(separador2);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(btnCerrarSesion);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        return panel;
    }
    
    // ========================================
    // CREACIÓN DEL PANEL DE CONTENIDO
    // ========================================
    private JPanel crearPanelContenido() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIThemeManager.COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Panel del dashboard principal
        JPanel panelDashboard = crearPanelDashboard();
        panel.add(panelDashboard, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ========================================
    // CREACIÓN DEL PANEL DASHBOARD
    // ========================================
    private JPanel crearPanelDashboard() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(UIThemeManager.COLOR_BLANCO);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_PRIMARIO, 2),
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        
        // Título del dashboard
        JLabel lblTituloDashboard = new JLabel("DASHBOARD PRINCIPAL");
        lblTituloDashboard.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTituloDashboard.setForeground(UIThemeManager.COLOR_PRIMARIO);
        lblTituloDashboard.setHorizontalAlignment(SwingConstants.CENTER);
        lblTituloDashboard.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // Subtítulo
        JLabel lblSubtituloDashboard = new JLabel("Bienvenido al Sistema de Brigadas Médicas Comunitarias");
        lblSubtituloDashboard.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblSubtituloDashboard.setForeground(UIThemeManager.COLOR_TEXTO);
        lblSubtituloDashboard.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtituloDashboard.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));
        
        // Panel de tarjetas
        JPanel panelTarjetas = new JPanel(new GridLayout(2, 3, 20, 20));
        panelTarjetas.setOpaque(false);
        
        // Crear tarjetas del dashboard
        panelTarjetas.add(crearTarjeta("", "Gestión de Personas", "Administrar información de personas de la comunidad", UIThemeManager.COLOR_PRIMARIO));
        panelTarjetas.add(crearTarjeta("", "Comunidades", "Gestionar comunidades y sus características", UIThemeManager.COLOR_EXITO));
        panelTarjetas.add(crearTarjeta("", "Profesionales", "Administrar personal médico y técnico", UIThemeManager.COLOR_ACENTO));
        panelTarjetas.add(crearTarjeta("", "Visitas", "Control de visitas médicas comunitarias", new Color(156, 39, 176)));
        panelTarjetas.add(crearTarjeta("", "Registros", "Historiales médicos de pacientes", new Color(0, 150, 136)));
        panelTarjetas.add(crearTarjeta("", "Reportes", "Generar informes y estadísticas", new Color(121, 85, 72)));
        
        // Agregar componentes
        panel.add(lblTituloDashboard);
        panel.add(lblSubtituloDashboard);
        panel.add(panelTarjetas);
        
        return panel;
    }
    
    // ========================================
    // CREACIÓN DE TARJETAS DEL DASHBOARD
    // ========================================
    private JPanel crearTarjeta(String icono, String titulo, String descripcion, Color color) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(UIThemeManager.COLOR_BLANCO);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        tarjeta.setPreferredSize(new Dimension(200, 150));
        tarjeta.setMaximumSize(new Dimension(200, 150));
        
        // Título
        JLabel lblTituloTarjeta = new JLabel(titulo);
        lblTituloTarjeta.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTituloTarjeta.setForeground(UIThemeManager.COLOR_TEXTO);
        lblTituloTarjeta.setHorizontalAlignment(SwingConstants.CENTER);
        lblTituloTarjeta.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        
        // Descripción
        JLabel lblDescripcion = new JLabel("<html><center>" + descripcion + "</center></html>");
        lblDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblDescripcion.setForeground(UIThemeManager.COLOR_TEXTO);
        lblDescripcion.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Agregar componentes
        tarjeta.add(lblTituloTarjeta);
        tarjeta.add(lblDescripcion);
        
        return tarjeta;
    }
    
    // ========================================
    // CREACIÓN DE BOTONES DE NAVEGACIÓN
    // ========================================
    private JButton crearBotonNavegacion(String texto, String accion) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(240, 240, 240));
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_PRIMARIO, 2),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));
        boton.setMaximumSize(new Dimension(260, 45));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                if (boton.getBackground() != UIThemeManager.COLOR_ERROR) {
                    boton.setBackground(new Color(220, 220, 220));
                }
            }
            public void mouseExited(MouseEvent evt) {
                if (boton.getBackground() != UIThemeManager.COLOR_ERROR) {
                    boton.setBackground(new Color(240, 240, 240));
                }
            }
        });
        
        // Action listener
        boton.addActionListener(e -> abrirModulo(accion));
        
        return boton;
    }
    
    // ========================================
    // CONFIGURACIÓN DE EVENTOS
    // ========================================
    private void configurarEventos() {
        try {
            // Los eventos se configuran en los botones individuales
            System.out.println("✅ Eventos del menú principal configurados correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar eventos: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar eventos del menú principal", e);
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DEL USUARIO
    // ========================================
    private void configurarUsuario(Usuario usuario) {
        try {
            if (usuario != null) {
                lblUsuario.setText("Usuario: " + usuario.getUsuario());
                lblRol.setText("Rol: " + usuario.getPerfil());
            } else {
                lblUsuario.setText("Usuario: No autenticado");
                lblRol.setText("Rol: No definido");
            }
        } catch (Exception e) {
            System.err.println("Error al configurar usuario: " + e.getMessage());
            lblUsuario.setText("Usuario: Error");
            lblRol.setText("Rol: Error");
        }
    }
    
    // ========================================
    // APERTURA DE MÓDULOS
    // ========================================
    private void abrirModulo(String modulo) {
        try {
            System.out.println("🚀 Abriendo módulo: " + modulo);
            
            switch (modulo) {
                case "PERSONAS":
                    new FrmPersonaMejorado().setVisible(true);
                    break;
                case "COMUNIDADES":
                    new FrmComunidad(this).setVisible(true);
                    break;
                case "FAMILIAS":
                    new FrmFamiliaMejorado().setVisible(true);
                    break;
                case "PROFESIONALES":
                    new FrmProfesional().setVisible(true);
                    break;
                case "VISITAS":
                    new FrmVisita().setVisible(true);
                    break;
                case "REGISTROS":
                    new FrmRegistroMedico().setVisible(true);
                    break;
                case "USUARIOS":
                    new FrmGestionUsuarios(this).setVisible(true);
                    break;
                case "ROLES":
                    new FrmGestionRoles().setVisible(true);
                    break;
                case "CERRAR_SESION":
                    cerrarSesion();
                    break;
                default:
                    System.out.println("⚠️ Módulo no implementado: " + modulo);
                    mostrarMensaje("Módulo no encontrado: " + modulo);
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error al abrir módulo " + modulo + ": " + e.getMessage());
            e.printStackTrace();
            mostrarError("Error al abrir módulo: " + e.getMessage());
        }
    }
    
    // ========================================
    // CERRAR SESIÓN
    // ========================================
    private void cerrarSesion() {
        try {
            int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de cerrar sesión?",
                "Confirmar Cierre de Sesión",
                JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                // Aquí se implementaría la lógica de cierre de sesión
                System.out.println("🔐 Cerrando sesión...");
                this.dispose();
                
                // Volver al login
                SwingUtilities.invokeLater(() -> {
                    try {
                        FrmLoginMejorado login = new FrmLoginMejorado();
                        login.setVisible(true);
                    } catch (Exception e) {
                        System.err.println("Error al volver al login: " + e.getMessage());
                    }
                });
            }
        } catch (Exception e) {
            System.err.println("Error al cerrar sesión: " + e.getMessage());
            mostrarError("Error al cerrar sesión");
        }
    }
    
    // ========================================
    // NOTIFICACIÓN DE VENTANA CERRADA
    // ========================================
    public void notificarVentanaCerrada(String nombreModulo) {
        // Método para notificar cuando se cierra un módulo
        System.out.println("Módulo " + nombreModulo + " cerrado");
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
    
    private void mostrarMensaje(String mensaje) {
        try {
            JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Información",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception e) {
            System.err.println("Error al mostrar mensaje: " + e.getMessage());
        }
    }
    
    private void mostrarError(String mensaje) {
        try {
            JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        } catch (Exception e) {
            System.err.println("Error al mostrar error: " + e.getMessage());
        }
    }
    
    // ========================================
    // MÉTODOS DE CREACIÓN DE COMPONENTES ESTILIZADOS
    // ========================================
    private JLabel crearLabelTitulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 28));
        label.setForeground(UIThemeManager.COLOR_PRIMARIO);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        return label;
    }
    
    private JLabel crearLabelSubtitulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        label.setForeground(UIThemeManager.COLOR_TEXTO);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        return label;
    }
    
    private JLabel crearLabelInfo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(UIThemeManager.COLOR_BLANCO);
        label.setHorizontalAlignment(SwingConstants.LEFT);
        return label;
    }
}
