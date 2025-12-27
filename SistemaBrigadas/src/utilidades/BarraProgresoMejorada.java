package utilidades;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.border.*;

/**
 * Componente de barra de progreso mejorado con animaciones y mejor UX/UI
 */
public class BarraProgresoMejorada extends JPanel {
    
    private int progreso = 0;
    private int progresoObjetivo = 0;
    private String mensaje = "";
    private String subtitulo = "";
    private boolean indeterminado = false;
    private boolean mostrarPorcentaje = true;
    private boolean mostrarSubtitulo = true;
    
    // Colores y estilos
    private Color colorFondo = new Color(240, 240, 240);
    private Color colorBarra = NotificadorUI.COLOR_EXITO;
    private Color colorTexto = new Color(50, 50, 50);
    private Color colorSubtitulo = new Color(100, 100, 100);
    
    // Animación
    private Timer animacionTimer;
    private float animacionProgreso = 0.0f;
    private int velocidadAnimacion = 20; // ms
    
    // Efectos visuales
    private boolean mostrarSombras = true;
    private boolean mostrarBordesRedondeados = true;
    private int radioBordes = 10;
    
    public BarraProgresoMejorada() {
        configurarComponente();
        iniciarAnimacion();
    }
    
    public BarraProgresoMejorada(String mensaje) {
        this.mensaje = mensaje;
        configurarComponente();
        iniciarAnimacion();
    }
    
    private void configurarComponente() {
        setPreferredSize(new Dimension(400, 80));
        setBackground(colorFondo);
        setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        setLayout(new BorderLayout());
        
        // Configurar animación
        animacionTimer = new Timer(velocidadAnimacion, e -> {
            if (indeterminado) {
                animacionProgreso += 0.02f;
                if (animacionProgreso > 1.0f) animacionProgreso = 0.0f;
            } else {
                // Animación suave hacia el objetivo
                float diferencia = progresoObjetivo - animacionProgreso;
                if (Math.abs(diferencia) > 0.5f) {
                    animacionProgreso += diferencia * 0.1f;
                } else {
                    animacionProgreso = progresoObjetivo;
                }
            }
            repaint();
        });
    }
    
    private void iniciarAnimacion() {
        animacionTimer.start();
    }
    
    public void detenerAnimacion() {
        if (animacionTimer != null) {
            animacionTimer.stop();
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        
        // Configurar renderizado de alta calidad
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        
        // Dibujar fondo
        dibujarFondo(g2d);
        
        // Dibujar barra de progreso
        dibujarBarraProgreso(g2d);
        
        // Dibujar texto
        dibujarTexto(g2d);
        
        g2d.dispose();
    }
    
    private void dibujarFondo(Graphics2D g2d) {
        if (mostrarBordesRedondeados) {
            g2d.setColor(colorFondo);
            g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), radioBordes, radioBordes));
        } else {
            g2d.setColor(colorFondo);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
    
    private void dibujarBarraProgreso(Graphics2D g2d) {
        int anchoBarra = getWidth() - 30;
        int altoBarra = 20;
        int xBarra = 15;
        int yBarra = getHeight() - 35;
        
        // Dibujar fondo de la barra
        Color colorFondoBarra = colorBarra.brighter().brighter();
        if (mostrarBordesRedondeados) {
            g2d.setColor(colorFondoBarra);
            g2d.fill(new RoundRectangle2D.Float(xBarra, yBarra, anchoBarra, altoBarra, altoBarra/2, altoBarra/2));
        } else {
            g2d.setColor(colorFondoBarra);
            g2d.fillRect(xBarra, yBarra, anchoBarra, altoBarra);
        }
        
        // Dibujar barra de progreso
        if (indeterminado) {
            dibujarBarraIndeterminada(g2d, xBarra, yBarra, anchoBarra, altoBarra);
        } else {
            dibujarBarraDeterminada(g2d, xBarra, yBarra, anchoBarra, altoBarra);
        }
    }
    
    private void dibujarBarraIndeterminada(Graphics2D g2d, int x, int y, int ancho, int alto) {
        // Crear gradiente para efecto de movimiento
        int anchoSegmento = ancho / 3;
        float posicion = animacionProgreso * (ancho + anchoSegmento) - anchoSegmento;
        
        // Dibujar segmento animado
        if (posicion < ancho) {
            int xSegmento = (int) posicion;
            int anchoSegmentoReal = Math.min(anchoSegmento, ancho - xSegmento);
            
            if (anchoSegmentoReal > 0) {
                // Gradiente del segmento
                GradientPaint gradiente = new GradientPaint(
                    xSegmento, y, colorBarra,
                    xSegmento + anchoSegmentoReal, y, colorBarra.darker()
                );
                g2d.setPaint(gradiente);
                
                if (mostrarBordesRedondeados) {
                    g2d.fill(new RoundRectangle2D.Float(x + xSegmento, y, anchoSegmentoReal, alto, alto/2, alto/2));
                } else {
                    g2d.fillRect(x + xSegmento, y, anchoSegmentoReal, alto);
                }
            }
        }
    }
    
    private void dibujarBarraDeterminada(Graphics2D g2d, int x, int y, int ancho, int alto) {
        int anchoProgreso = (int) (ancho * (animacionProgreso / 100.0f));
        
        if (anchoProgreso > 0) {
            // Crear gradiente para la barra
            GradientPaint gradiente = new GradientPaint(
                x, y, colorBarra,
                x + anchoProgreso, y, colorBarra.darker()
            );
            g2d.setPaint(gradiente);
            
            if (mostrarBordesRedondeados) {
                g2d.fill(new RoundRectangle2D.Float(x, y, anchoProgreso, alto, alto/2, alto/2));
            } else {
                g2d.fillRect(x, y, anchoProgreso, alto);
            }
            
            // Agregar efecto de brillo
            if (mostrarSombras) {
                g2d.setColor(new Color(255, 255, 255, 100));
                if (mostrarBordesRedondeados) {
                    g2d.fill(new RoundRectangle2D.Float(x, y, anchoProgreso, alto/2, alto/2, alto/2));
                } else {
                    g2d.fillRect(x, y, anchoProgreso, alto/2);
                }
            }
        }
    }
    
    private void dibujarTexto(Graphics2D g2d) {
        // Configurar fuente para el mensaje principal
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.setColor(colorTexto);
        
        // Dibujar mensaje principal
        FontMetrics fm = g2d.getFontMetrics();
        int xTexto = 15;
        int yTexto = 25;
        
        // Truncar texto si es muy largo
        String textoMostrar = mensaje;
        if (fm.stringWidth(mensaje) > getWidth() - 30) {
            textoMostrar = truncarTexto(mensaje, getWidth() - 30, fm);
        }
        
        g2d.drawString(textoMostrar, xTexto, yTexto);
        
        // Dibujar subtítulo si está habilitado
        if (mostrarSubtitulo && !subtitulo.isEmpty()) {
            g2d.setFont(new Font("Arial", Font.PLAIN, 11));
            g2d.setColor(colorSubtitulo);
            
            FontMetrics fmSubtitulo = g2d.getFontMetrics();
            int ySubtitulo = yTexto + 15;
            
            String subtituloMostrar = subtitulo;
            if (fmSubtitulo.stringWidth(subtitulo) > getWidth() - 30) {
                subtituloMostrar = truncarTexto(subtitulo, getWidth() - 30, fmSubtitulo);
            }
            
            g2d.drawString(subtituloMostrar, xTexto, ySubtitulo);
        }
        
        // Dibujar porcentaje si está habilitado
        if (mostrarPorcentaje && !indeterminado) {
            String porcentaje = String.format("%.1f%%", animacionProgreso);
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            g2d.setColor(colorBarra);
            
            FontMetrics fmPorcentaje = g2d.getFontMetrics();
            int xPorcentaje = getWidth() - fmPorcentaje.stringWidth(porcentaje) - 15;
            int yPorcentaje = getHeight() - 10;
            
            g2d.drawString(porcentaje, xPorcentaje, yPorcentaje);
        }
    }
    
    private String truncarTexto(String texto, int anchoMaximo, FontMetrics fm) {
        if (fm.stringWidth(texto) <= anchoMaximo) {
            return texto;
        }
        
        String textoTruncado = texto + "...";
        while (fm.stringWidth(textoTruncado) > anchoMaximo && texto.length() > 0) {
            texto = texto.substring(0, texto.length() - 1);
            textoTruncado = texto + "...";
        }
        
        return textoTruncado;
    }
    
    // Métodos públicos para controlar la barra
    
    /**
     * Establece el progreso (0-100)
     */
    public void setProgreso(int progreso) {
        this.progreso = Math.max(0, Math.min(100, progreso));
        this.progresoObjetivo = this.progreso;
        this.indeterminado = false;
    }
    
    /**
     * Establece el progreso con animación
     */
    public void setProgresoConAnimacion(int progreso) {
        this.progresoObjetivo = Math.max(0, Math.min(100, progreso));
        this.indeterminado = false;
    }
    
    /**
     * Establece el mensaje principal
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
        repaint();
    }
    
    /**
     * Establece el subtítulo
     */
    public void setSubtitulo(String subtitulo) {
        this.subtitulo = subtitulo;
        repaint();
    }
    
    /**
     * Habilita/deshabilita el modo indeterminado
     */
    public void setIndeterminado(boolean indeterminado) {
        this.indeterminado = indeterminado;
        if (indeterminado) {
            this.progreso = 0;
            this.progresoObjetivo = 0;
        }
    }
    
    /**
     * Habilita/deshabilita la visualización del porcentaje
     */
    public void setMostrarPorcentaje(boolean mostrarPorcentaje) {
        this.mostrarPorcentaje = mostrarPorcentaje;
        repaint();
    }
    
    /**
     * Habilita/deshabilita la visualización del subtítulo
     */
    public void setMostrarSubtitulo(boolean mostrarSubtitulo) {
        this.mostrarSubtitulo = mostrarSubtitulo;
        repaint();
    }
    
    /**
     * Establece el color de la barra
     */
    public void setColorBarra(Color color) {
        this.colorBarra = color;
        repaint();
    }
    
    /**
     * Establece la velocidad de animación
     */
    public void setVelocidadAnimacion(int velocidadMs) {
        this.velocidadAnimacion = velocidadMs;
        if (animacionTimer != null) {
            animacionTimer.setDelay(velocidadMs);
        }
    }
    
    /**
     * Habilita/deshabilita las sombras
     */
    public void setMostrarSombras(boolean mostrarSombras) {
        this.mostrarSombras = mostrarSombras;
        repaint();
    }
    
    /**
     * Habilita/deshabilita los bordes redondeados
     */
    public void setMostrarBordesRedondeados(boolean mostrarBordesRedondeados) {
        this.mostrarBordesRedondeados = mostrarBordesRedondeados;
        repaint();
    }
    
    /**
     * Obtiene el progreso actual
     */
    public int getProgreso() {
        return progreso;
    }
    
    /**
     * Obtiene si está en modo indeterminado
     */
    public boolean isIndeterminado() {
        return indeterminado;
    }
    
    /**
     * Limpia la barra de progreso
     */
    public void limpiar() {
        this.progreso = 0;
        this.progresoObjetivo = 0;
        this.mensaje = "";
        this.subtitulo = "";
        this.indeterminado = false;
        repaint();
    }
    
    /**
     * Ejemplo de uso
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Barra de Progreso Mejorada");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 200);
            frame.setLocationRelativeTo(null);
            
            JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            
            // Barra determinada
            BarraProgresoMejorada barra1 = new BarraProgresoMejorada("Procesando archivos...");
            barra1.setProgreso(75);
            
            // Barra indeterminada
            BarraProgresoMejorada barra2 = new BarraProgresoMejorada("Descargando...");
            barra2.setIndeterminado(true);
            barra2.setSubtitulo("Espere mientras se completa la operación");
            
            // Barra con color personalizado
            BarraProgresoMejorada barra3 = new BarraProgresoMejorada("Instalando...");
            barra3.setColorBarra(NotificadorUI.COLOR_INFO);
            barra3.setProgreso(45);
            
            panel.add(barra1);
            panel.add(barra2);
            panel.add(barra3);
            
            frame.add(panel);
            frame.setVisible(true);
            
            // Simular progreso
            Timer timer = new Timer(100, e -> {
                barra1.setProgresoConAnimacion((barra1.getProgreso() + 1) % 100);
                barra3.setProgresoConAnimacion((barra3.getProgreso() + 2) % 100);
            });
            timer.start();
        });
    }
}
