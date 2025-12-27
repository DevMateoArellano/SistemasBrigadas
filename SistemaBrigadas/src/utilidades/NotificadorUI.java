package utilidades;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

/**
 * Sistema de notificaciones reutilizable para mejorar la UX/UI
 */
public class NotificadorUI {
    
    // Colores para diferentes tipos de mensajes
    public static final Color COLOR_EXITO = new Color(46, 204, 113);
    public static final Color COLOR_ERROR = new Color(231, 76, 60);
    public static final Color COLOR_ADVERTENCIA = new Color(241, 196, 15);
    public static final Color COLOR_INFO = new Color(52, 152, 219);
    public static final Color COLOR_NEUTRO = new Color(149, 165, 166);
    
    // Tipos de notificación
    public enum TipoNotificacion {
        EXITO, ERROR, ADVERTENCIA, INFO, NEUTRO
    }
    
    /**
     * Muestra una notificación toast en la esquina superior derecha
     */
    public static void mostrarToast(Component parent, String mensaje, TipoNotificacion tipo) {
        mostrarToast(parent, mensaje, tipo, 3000);
    }
    
    /**
     * Muestra una notificación toast con duración personalizada
     */
    public static void mostrarToast(Component parent, String mensaje, TipoNotificacion tipo, int duracion) {
        SwingUtilities.invokeLater(() -> {
            JWindow toast = new JWindow();
            toast.setAlwaysOnTop(true);
            
            // Configurar el contenido del toast
            JLabel label = new JLabel(mensaje);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Arial", Font.BOLD, 14));
            label.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
            
            // Panel con color de fondo y borde redondeado
            JPanel panel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    // Color de fondo según el tipo
                    Color colorFondo = obtenerColor(tipo);
                    g2d.setColor(colorFondo);
                    
                    // Dibujar rectángulo redondeado
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                    
                    // Borde
                    g2d.setColor(colorFondo.darker());
                    g2d.setStroke(new BasicStroke(2));
                    g2d.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 18, 18);
                    
                    g2d.dispose();
                }
            };
            
            panel.setLayout(new BorderLayout());
            panel.add(label, BorderLayout.CENTER);
            
            // Agregar botón de cerrar
            JButton btnCerrar = new JButton("×");
            btnCerrar.setForeground(Color.WHITE);
            btnCerrar.setBackground(new Color(0, 0, 0, 50));
            btnCerrar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            btnCerrar.setFont(new Font("Arial", Font.BOLD, 16));
            btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnCerrar.addActionListener(e -> toast.dispose());
            
            panel.add(btnCerrar, BorderLayout.EAST);
            
            toast.setContentPane(panel);
            toast.pack();
            
            // Posicionar en la esquina superior derecha
            if (parent != null) {
                Point loc = parent.getLocationOnScreen();
                Dimension size = parent.getSize();
                toast.setLocation(loc.x + size.width - toast.getWidth() - 20, loc.y + 20);
            } else {
                // Posición por defecto en la pantalla
                Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                toast.setLocation(screenSize.width - toast.getWidth() - 20, 20);
            }
            
            // Mostrar con animación de fade in
            toast.setOpacity(0.0f);
            toast.setVisible(true);
            
            Timer fadeIn = new Timer(50, new ActionListener() {
                float opacity = 0.0f;
                @Override
                public void actionPerformed(ActionEvent e) {
                    opacity += 0.1f;
                    if (opacity <= 1.0f) {
                        toast.setOpacity(opacity);
                    } else {
                        ((Timer)e.getSource()).stop();
                    }
                }
            });
            fadeIn.start();
            
            // Auto-ocultar después del tiempo especificado
            Timer autoHide = new Timer(duracion, e -> {
                Timer fadeOut = new Timer(50, new ActionListener() {
                    float opacity = 1.0f;
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        opacity -= 0.1f;
                        if (opacity >= 0.0f) {
                            toast.setOpacity(opacity);
                        } else {
                            toast.dispose();
                            ((Timer)e.getSource()).stop();
                        }
                    }
                });
                fadeOut.start();
            });
            autoHide.setRepeats(false);
            autoHide.start();
        });
    }
    
    /**
     * Muestra un diálogo de confirmación personalizado
     */
    public static boolean mostrarConfirmacion(Component parent, String titulo, String mensaje) {
        return JOptionPane.showConfirmDialog(parent, mensaje, titulo, 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }
    
    /**
     * Muestra un diálogo de confirmación con opciones personalizadas
     */
    public static int mostrarConfirmacion(Component parent, String titulo, String mensaje, 
                                        String[] opciones, String opcionPorDefecto) {
        return JOptionPane.showOptionDialog(parent, mensaje, titulo, 
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, 
                opciones, opcionPorDefecto);
    }
    
    /**
     * Muestra un mensaje de información
     */
    public static void mostrarInfo(Component parent, String mensaje) {
        mostrarInfo(parent, "Información", mensaje);
    }
    
    /**
     * Muestra un mensaje de información con título personalizado
     */
    public static void mostrarInfo(Component parent, String titulo, String mensaje) {
        JOptionPane.showMessageDialog(parent, mensaje, titulo, 
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Muestra un mensaje de error
     */
    public static void mostrarError(Component parent, String mensaje) {
        mostrarError(parent, "Error", mensaje);
    }
    
    /**
     * Muestra un mensaje de error con título personalizado
     */
    public static void mostrarError(Component parent, String titulo, String mensaje) {
        JOptionPane.showMessageDialog(parent, mensaje, titulo, 
                JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Muestra un mensaje de advertencia
     */
    public static void mostrarAdvertencia(Component parent, String mensaje) {
        mostrarAdvertencia(parent, "Advertencia", mensaje);
    }
    
    /**
     * Muestra un mensaje de advertencia con título personalizado
     */
    public static void mostrarAdvertencia(Component parent, String titulo, String mensaje) {
        JOptionPane.showMessageDialog(parent, mensaje, titulo, 
                JOptionPane.WARNING_MESSAGE);
    }
    
    /**
     * Muestra un mensaje de éxito
     */
    public static void mostrarExito(Component parent, String mensaje) {
        mostrarExito(parent, "Éxito", mensaje);
    }
    
    /**
     * Muestra un mensaje de éxito con título personalizado
     */
    public static void mostrarExito(Component parent, String titulo, String mensaje) {
        JOptionPane.showMessageDialog(parent, mensaje, titulo, 
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Solicita entrada de texto al usuario
     */
    public static String solicitarEntrada(Component parent, String mensaje) {
        return solicitarEntrada(parent, "Entrada", mensaje);
    }
    
    /**
     * Solicita entrada de texto al usuario con título personalizado
     */
    public static String solicitarEntrada(Component parent, String titulo, String mensaje) {
        return JOptionPane.showInputDialog(parent, mensaje, titulo, 
                JOptionPane.QUESTION_MESSAGE);
    }
    
    /**
     * Solicita selección de una opción
     */
    public static String solicitarSeleccion(Component parent, String mensaje, 
                                          String[] opciones, String opcionPorDefecto) {
        return (String) JOptionPane.showInputDialog(parent, mensaje, "Selección", 
                JOptionPane.QUESTION_MESSAGE, null, opciones, opcionPorDefecto);
    }
    
    /**
     * Muestra una barra de progreso indeterminada
     */
    public static JDialog mostrarProgreso(Component parent, String titulo, String mensaje) {
        JDialog dialog = new JDialog((Frame)SwingUtilities.getWindowAncestor(parent), titulo, true);
        dialog.setLayout(new BorderLayout());
        
        JLabel lblMensaje = new JLabel(mensaje);
        lblMensaje.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        
        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        dialog.add(lblMensaje, BorderLayout.NORTH);
        dialog.add(progressBar, BorderLayout.CENTER);
        
        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        dialog.setResizable(false);
        
        return dialog;
    }
    
    /**
     * Actualiza el mensaje de una barra de progreso
     */
    public static void actualizarProgreso(JDialog dialog, String mensaje) {
        if (dialog != null && dialog.isVisible()) {
            SwingUtilities.invokeLater(() -> {
                JLabel lblMensaje = (JLabel) ((BorderLayout)dialog.getContentPane().getLayout())
                        .getLayoutComponent(BorderLayout.NORTH);
                if (lblMensaje != null) {
                    lblMensaje.setText(mensaje);
                }
            });
        }
    }
    
    /**
     * Cierra una barra de progreso
     */
    public static void cerrarProgreso(JDialog dialog) {
        if (dialog != null) {
            SwingUtilities.invokeLater(() -> dialog.dispose());
        }
    }
    
    /**
     * Obtiene el color correspondiente al tipo de notificación
     */
    private static Color obtenerColor(TipoNotificacion tipo) {
        switch (tipo) {
            case EXITO: return COLOR_EXITO;
            case ERROR: return COLOR_ERROR;
            case ADVERTENCIA: return COLOR_ADVERTENCIA;
            case INFO: return COLOR_INFO;
            case NEUTRO: return COLOR_NEUTRO;
            default: return COLOR_INFO;
        }
    }
    
    /**
     * Valida si un campo está vacío y muestra notificación
     */
    public static boolean validarCampoRequerido(Component parent, String valor, String nombreCampo) {
        if (valor == null || valor.trim().isEmpty()) {
            mostrarError(parent, "El campo '" + nombreCampo + "' es requerido");
            return false;
        }
        return true;
    }
    
    /**
     * Valida longitud mínima de un campo
     */
    public static boolean validarLongitudMinima(Component parent, String valor, String nombreCampo, int longitudMinima) {
        if (valor != null && valor.trim().length() < longitudMinima) {
            mostrarError(parent, "El campo '" + nombreCampo + "' debe tener al menos " + longitudMinima + " caracteres");
            return false;
        }
        return true;
    }
    
    /**
     * Valida formato de email
     */
    public static boolean validarEmail(Component parent, String email) {
        if (email != null && !email.trim().isEmpty()) {
            String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
            if (!email.matches(regex)) {
                mostrarError(parent, "El formato del email no es válido");
                return false;
            }
        }
        return true;
    }
}
