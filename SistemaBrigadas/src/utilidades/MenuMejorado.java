package utilidades;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Componente de menú mejorado con estilos modernos y mejor UX/UI
 */
public class MenuMejorado extends JPanel {
    
    private List<MenuItem> items;
    private MenuItem itemSeleccionado;
    private Color colorFondo = new Color(52, 73, 94);
    private Color colorSeleccion = NotificadorUI.COLOR_INFO;
    private Color colorTexto = Color.WHITE;
    private Color colorTextoHover = new Color(200, 200, 200);
    
    private int anchoItem = 200;
    private int altoItem = 50;
    private int radioBordes = 10;
    
    public MenuMejorado() {
        this.items = new ArrayList<>();
        configurarComponente();
    }
    
    private void configurarComponente() {
        setBackground(colorFondo);
        setPreferredSize(new Dimension(anchoItem, 0));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
    }
    
    /**
     * Agrega un item al menú
     */
    public void agregarItem(String texto, String icono, ActionListener accion) {
        MenuItem item = new MenuItem(texto, icono, accion);
        items.add(item);
        add(item);
        add(Box.createVerticalStrut(5));
        revalidate();
        repaint();
    }
    
    /**
     * Agrega un separador al menú
     */
    public void agregarSeparador() {
        add(Box.createVerticalStrut(20));
        JSeparator separador = new JSeparator(JSeparator.HORIZONTAL);
        separador.setForeground(new Color(100, 100, 100));
        separador.setMaximumSize(new Dimension(anchoItem - 20, 1));
        add(separador);
        add(Box.createVerticalStrut(20));
        revalidate();
        repaint();
    }
    
    /**
     * Establece el item seleccionado
     */
    public void setItemSeleccionado(int indice) {
        if (indice >= 0 && indice < items.size()) {
            if (itemSeleccionado != null) {
                itemSeleccionado.setSeleccionado(false);
            }
            itemSeleccionado = items.get(indice);
            itemSeleccionado.setSeleccionado(true);
            repaint();
        }
    }
    
    /**
     * Obtiene el item seleccionado
     */
    public MenuItem getItemSeleccionado() {
        return itemSeleccionado;
    }
    
    /**
     * Limpia la selección
     */
    public void limpiarSeleccion() {
        if (itemSeleccionado != null) {
            itemSeleccionado.setSeleccionado(false);
            itemSeleccionado = null;
            repaint();
        }
    }
    
    /**
     * Clase interna para representar un item del menú
     */
    private class MenuItem extends JPanel {
        private String texto;
        private String icono;
        private ActionListener accion;
        private boolean seleccionado = false;
        private boolean hover = false;
        
        public MenuItem(String texto, String icono, ActionListener accion) {
            this.texto = texto;
            this.icono = icono;
            this.accion = accion;
            
            configurarItem();
        }
        
        private void configurarItem() {
            setPreferredSize(new Dimension(anchoItem - 20, altoItem));
            setMaximumSize(new Dimension(anchoItem - 20, altoItem));
            setBackground(colorFondo);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
            
            // Agregar listeners
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
                
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (accion != null) {
                        accion.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "click"));
                    }
                }
            });
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Dibujar fondo
            if (seleccionado) {
                g2d.setColor(colorSeleccion);
            } else if (hover) {
                g2d.setColor(colorSeleccion.darker());
            } else {
                g2d.setColor(colorFondo);
            }
            
            // Dibujar con bordes redondeados
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), radioBordes, radioBordes);
            
            // Dibujar borde si está seleccionado
            if (seleccionado) {
                g2d.setColor(colorSeleccion.brighter());
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, radioBordes, radioBordes);
            }
            
            // Dibujar texto
            g2d.setColor(seleccionado ? Color.WHITE : (hover ? colorTextoHover : colorTexto));
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            
            FontMetrics fm = g2d.getFontMetrics();
            int xTexto = 15;
            int yTexto = (getHeight() + fm.getAscent()) / 2;
            
            g2d.drawString(texto, xTexto, yTexto);
            
            g2d.dispose();
        }
        
        public void setSeleccionado(boolean seleccionado) {
            this.seleccionado = seleccionado;
            repaint();
        }
        
        public boolean isSeleccionado() {
            return seleccionado;
        }
        
        public String getTexto() {
            return texto;
        }
        
        public String getIcono() {
            return icono;
        }
    }
    
    /**
     * Ejemplo de uso
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Menú Mejorado - Ejemplo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(300, 600);
            frame.setLocationRelativeTo(null);
            
            MenuMejorado menu = new MenuMejorado();
            
            // Agregar items del menú
            menu.agregarItem("Inicio", "🏠", e -> System.out.println("Inicio seleccionado"));
            menu.agregarItem("Usuarios", "👥", e -> System.out.println("Usuarios seleccionado"));
            menu.agregarItem("Comunidades", "🏘️", e -> System.out.println("Comunidades seleccionado"));
            menu.agregarItem("Personas", "👤", e -> System.out.println("Personas seleccionado"));
            
            menu.agregarSeparador();
            
            menu.agregarItem("Reportes", "📊", e -> System.out.println("Reportes seleccionado"));
            menu.agregarItem("Configuración", "⚙️", e -> System.out.println("Configuración seleccionado"));
            menu.agregarItem("Ayuda", "❓", e -> System.out.println("Ayuda seleccionado"));
            
            frame.add(menu);
            frame.setVisible(true);
            
            // Simular selección
            Timer timer = new Timer(2000, e -> {
                menu.setItemSeleccionado(1);
            });
            timer.setRepeats(false);
            timer.start();
        });
    }
}
