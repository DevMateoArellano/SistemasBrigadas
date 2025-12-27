package utilidades;

import javax.swing.*;
import java.awt.*;

/**
 * Clase para manejar estilos y colores consistentes en todo el sistema
 */
public class EstilosConsistentes {
    
    // Colores principales del sistema
    public static final Color COLOR_FONDO_PRINCIPAL = new Color(52, 73, 94);      // Azul oscuro
    public static final Color COLOR_PANEL_SECUNDARIO = new Color(44, 62, 80);     // Azul más oscuro
    public static final Color COLOR_BOTON_PRIMARIO = new Color(52, 152, 219);     // Azul claro
    public static final Color COLOR_BOTON_SECUNDARIO = new Color(46, 204, 113);   // Verde
    public static final Color COLOR_BOTON_PELIGRO = new Color(231, 76, 60);       // Rojo
    public static final Color COLOR_BOTON_ESPECIAL = new Color(155, 89, 182);     // Púrpura
    public static final Color COLOR_BOTON_NEUTRO = new Color(149, 165, 166);      // Gris
    public static final Color COLOR_TEXTO_CLARO = Color.WHITE;                     // Blanco
    public static final Color COLOR_TEXTO_OSCURO = new Color(44, 62, 80);         // Azul oscuro
    public static final Color COLOR_BORDE = new Color(149, 165, 166);             // Gris claro
    public static final Color COLOR_TABLA_HEADER = new Color(52, 152, 219);       // Azul claro
    public static final Color COLOR_TABLA_ALTERNADA = new Color(245, 245, 245);   // Gris muy claro
    
    /**
     * Aplica estilos consistentes a un botón
     */
    public static void estilizarBoton(JButton boton, Color colorFondo, Color colorTexto) {
        boton.setBackground(colorFondo);
        boton.setForeground(colorTexto);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setBorder(BorderFactory.createLineBorder(colorFondo, 2)); // Borde del mismo color
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Efectos hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(colorFondo.brighter());
                boton.setBorder(BorderFactory.createLineBorder(colorFondo.brighter(), 2));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(colorFondo);
                boton.setBorder(BorderFactory.createLineBorder(colorFondo, 2));
            }
        });
    }
    
    /**
     * Crea un botón con estilos consistentes
     */
    public static JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        estilizarBoton(boton, colorFondo, COLOR_TEXTO_CLARO);
        return boton;
    }
    
    /**
     * Aplica estilos consistentes a un campo de texto
     */
    public static void estilizarCampoTexto(JTextField campo) {
        campo.setFont(new Font("Arial", Font.PLAIN, 12));
        campo.setPreferredSize(new Dimension(200, 30));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        campo.setBackground(Color.WHITE);
        campo.setForeground(COLOR_TEXTO_OSCURO);
    }
    
    /**
     * Aplica estilos consistentes a un área de texto
     */
    public static void estilizarAreaTexto(JTextArea area) {
        area.setFont(new Font("Arial", Font.PLAIN, 12));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        area.setBackground(Color.WHITE);
        area.setForeground(COLOR_TEXTO_OSCURO);
    }
    
    /**
     * Aplica estilos consistentes a un combo box
     */
    public static void estilizarComboBox(JComboBox<String> combo) {
        combo.setFont(new Font("Arial", Font.PLAIN, 12));
        combo.setPreferredSize(new Dimension(200, 30));
        combo.setBackground(Color.WHITE);
        combo.setForeground(COLOR_TEXTO_OSCURO);
        combo.setBorder(BorderFactory.createLineBorder(COLOR_BORDE));
    }
    
    /**
     * Aplica estilos consistentes a una tabla
     */
    public static void estilizarTabla(JTable tabla) {
        // Estilos del header
        tabla.getTableHeader().setBackground(COLOR_TABLA_HEADER);
        tabla.getTableHeader().setForeground(COLOR_TEXTO_CLARO);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        // Estilos de la tabla
        tabla.setGridColor(COLOR_BORDE);
        tabla.setSelectionBackground(COLOR_BOTON_PRIMARIO);
        tabla.setSelectionForeground(COLOR_TEXTO_CLARO);
        tabla.setFont(new Font("Arial", Font.PLAIN, 11));
        tabla.setRowHeight(25);
        tabla.setForeground(COLOR_TEXTO_OSCURO); // Letras negras para las filas
        
        // Alternar colores de filas
        tabla.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : COLOR_TABLA_ALTERNADA);
                    c.setForeground(COLOR_TEXTO_OSCURO); // Letras negras para todas las filas
                }
                return c;
            }
        });
    }
    
    /**
     * Aplica estilos consistentes a un panel
     */
    public static void estilizarPanel(JPanel panel) {
        panel.setBackground(COLOR_FONDO_PRINCIPAL);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    
    /**
     * Aplica estilos consistentes a una etiqueta
     */
    public static void estilizarEtiqueta(JLabel etiqueta, Color colorTexto) {
        etiqueta.setForeground(colorTexto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 12));
    }
    
    /**
     * Crea un panel de título consistente
     */
    public static JPanel crearPanelTitulo(String titulo) {
        JPanel panel = new JPanel();
        panel.setBackground(COLOR_PANEL_SECUNDARIO);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        JLabel lblTitulo = new JLabel(titulo);
        estilizarEtiqueta(lblTitulo, COLOR_TEXTO_CLARO);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        
        panel.add(lblTitulo);
        return panel;
    }
    
    /**
     * Crea un panel de botones consistente
     */
    public static JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(COLOR_FONDO_PRINCIPAL);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        return panel;
    }
}
