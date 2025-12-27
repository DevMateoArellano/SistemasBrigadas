package utilidades;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class UIThemeManager {
    
    // ========================================
    // PALETA DE COLORES MATERIAL DESIGN
    // ========================================
    public static final Color COLOR_PRIMARIO = new Color(30, 136, 229);      // #1E88E5 - Azul principal
    public static final Color COLOR_PRIMARIO_CLARO = new Color(66, 165, 245); // #42A5F5 - Azul hover
    public static final Color COLOR_PRIMARIO_OSCURO = new Color(21, 101, 192); // #1565C0 - Azul selección
    public static final Color COLOR_FONDO = new Color(245, 245, 245);        // #F5F5F5 - Gris claro
    public static final Color COLOR_BLANCO = Color.WHITE;                     // #FFFFFF - Blanco
    public static final Color COLOR_TEXTO = Color.BLACK;                      // #000000 - Negro
    public static final Color COLOR_ACENTO = new Color(255, 193, 7);         // #FFC107 - Amarillo acento
    public static final Color COLOR_EXITO = new Color(76, 175, 80);          // #4CAF50 - Verde éxito
    public static final Color COLOR_ERROR = new Color(244, 67, 54);          // #F44336 - Rojo error
    public static final Color COLOR_BORDE = new Color(224, 224, 224);        // #E0E0E0 - Gris borde
    
    // ========================================
    // APLICAR TEMA GLOBAL
    // ========================================
    public static void aplicarTemaGlobal() {
        try {
            System.out.println("🎨 Iniciando aplicación del tema Material Design...");
            
            // Configurar Look and Feel del sistema
            System.out.println("📱 Configurando Look and Feel...");
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Configurar colores globales para todos los componentes
            System.out.println("🎨 Configurando colores globales...");
            configurarColoresGlobales();
            
            // Configurar fuentes globales
            System.out.println("🔤 Configurando fuentes globales...");
            configurarFuentesGlobales();
            
            // Configurar bordes globales
            System.out.println("🔲 Configurando bordes globales...");
            configurarBordesGlobales();
            
            System.out.println("✅ Tema Material Design aplicado globalmente");
            System.out.println("🎯 Verificando configuración...");
            
            // Verificar que se aplicó correctamente
            System.out.println("🔍 Button.background: " + UIManager.get("Button.background"));
            System.out.println("🔍 Button.foreground: " + UIManager.get("Button.foreground"));
            System.out.println("🔍 TextField.background: " + UIManager.get("TextField.background"));
            
        } catch (Exception e) {
            System.err.println("❌ Error al aplicar tema: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DE COLORES GLOBALES
    // ========================================
    private static void configurarColoresGlobales() {
        // Colores para botones
        UIManager.put("Button.background", COLOR_PRIMARIO);
        UIManager.put("Button.foreground", COLOR_BLANCO);
        UIManager.put("Button.focus", COLOR_PRIMARIO_OSCURO);
        UIManager.put("Button.select", COLOR_PRIMARIO_OSCURO);
        
        // Colores para campos de texto
        UIManager.put("TextField.background", COLOR_BLANCO);
        UIManager.put("TextField.foreground", COLOR_TEXTO);
        UIManager.put("TextField.caretForeground", COLOR_PRIMARIO);
        UIManager.put("TextField.selectionBackground", COLOR_PRIMARIO_CLARO);
        UIManager.put("TextField.selectionForeground", COLOR_BLANCO);
        
        // Colores para ComboBox
        UIManager.put("ComboBox.background", COLOR_BLANCO);
        UIManager.put("ComboBox.foreground", COLOR_TEXTO);
        UIManager.put("ComboBox.selectionBackground", COLOR_PRIMARIO);
        UIManager.put("ComboBox.selectionForeground", COLOR_BLANCO);
        
        // Colores para tablas
        UIManager.put("Table.background", COLOR_BLANCO);
        UIManager.put("Table.foreground", COLOR_TEXTO);
        UIManager.put("Table.selectionBackground", COLOR_PRIMARIO_OSCURO);
        UIManager.put("Table.selectionForeground", COLOR_BLANCO);
        UIManager.put("TableHeader.background", COLOR_PRIMARIO);
        UIManager.put("TableHeader.foreground", COLOR_BLANCO);
        
        // Colores para paneles
        UIManager.put("Panel.background", COLOR_FONDO);
        
        // Colores para labels
        UIManager.put("Label.foreground", COLOR_TEXTO);
    }
    
    // ========================================
    // CONFIGURACIÓN DE FUENTES GLOBALES
    // ========================================
    private static void configurarFuentesGlobales() {
        Font fuenteBase = new Font("Segoe UI", Font.PLAIN, 14);
        Font fuenteBold = new Font("Segoe UI", Font.BOLD, 14);
        
        UIManager.put("Button.font", fuenteBold);
        UIManager.put("TextField.font", fuenteBase);
        UIManager.put("ComboBox.font", fuenteBase);
        UIManager.put("Table.font", fuenteBase);
        UIManager.put("TableHeader.font", fuenteBold);
        UIManager.put("Label.font", fuenteBase);
        UIManager.put("Panel.font", fuenteBase);
    }
    
    // ========================================
    // CONFIGURACIÓN DE BORDES GLOBALES
    // ========================================
    private static void configurarBordesGlobales() {
        Border bordeEstilo = BorderFactory.createLineBorder(COLOR_BORDE, 1);
        Border bordeFoco = BorderFactory.createLineBorder(COLOR_PRIMARIO, 2);
        
        UIManager.put("TextField.border", bordeEstilo);
        UIManager.put("ComboBox.border", bordeEstilo);
        UIManager.put("Button.border", bordeEstilo);
    }
    
    // ========================================
    // CREAR BOTÓN MATERIAL DESIGN
    // ========================================
    public static JButton crearBotonMaterial(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        
        // Configuración básica
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setForeground(COLOR_BLANCO);
        boton.setBackground(colorFondo);
        boton.setPreferredSize(new Dimension(120, 45));
        boton.setMinimumSize(new Dimension(120, 45));
        boton.setMaximumSize(new Dimension(120, 45));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setOpaque(true);
        
        // Borde personalizado
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorFondo.darker(), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        // Efectos hover
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                boton.setBackground(colorFondo.brighter());
                boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(colorFondo.darker(), 2),
                    BorderFactory.createEmptyBorder(7, 11, 7, 11)
                ));
            }
            
            public void mouseExited(MouseEvent evt) {
                boton.setBackground(colorFondo);
                boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(colorFondo.darker(), 1),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            }
        });
        
        return boton;
    }
    
    // ========================================
    // CREAR BOTÓN MATERIAL DESIGN CON ESTILO ESPECÍFICO
    // ========================================
    public static JButton crearBotonEstilo(String texto, String tipo) {
        JButton boton = new JButton(texto);
        
        // ========================================
        // CONFIGURACIÓN BÁSICA ROBUSTA
        // ========================================
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setPreferredSize(new Dimension(120, 45));
        boton.setMinimumSize(new Dimension(120, 45));
        boton.setMaximumSize(new Dimension(120, 45));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // ========================================
        // GARANTIZAR FONDO SÓLIDO Y TEXTO VISIBLE
        // ========================================
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorderPainted(false);
        boton.setRolloverEnabled(true);
        
        // ========================================
        // ESTILOS ESPECÍFICOS SEGÚN CHATGPT
        // ========================================
        switch (tipo.toLowerCase()) {
            case "guardar":
                boton.setBackground(COLOR_EXITO);
                boton.setForeground(COLOR_BLANCO);
                break;
            case "modificar":
                boton.setBackground(COLOR_ACENTO);
                boton.setForeground(COLOR_TEXTO);
                break;
            case "eliminar":
                boton.setBackground(COLOR_ERROR);
                boton.setForeground(COLOR_BLANCO);
                break;
            case "buscar":
            case "reporte":
                boton.setBackground(COLOR_PRIMARIO);
                boton.setForeground(COLOR_BLANCO);
                break;
            case "limpiar":
                boton.setBackground(COLOR_BORDE);
                boton.setForeground(COLOR_TEXTO);
                break;
            default:
                boton.setBackground(COLOR_PRIMARIO);
                boton.setForeground(COLOR_BLANCO);
                break;
        }
        
        // ========================================
        // BORDE REDONDEADO MODERNO
        // ========================================
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(boton.getBackground().darker(), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        // ========================================
        // EFECTOS HOVER MEJORADOS
        // ========================================
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                // Hacer el botón más brillante al pasar el mouse
                boton.setBackground(boton.getBackground().brighter());
                boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(boton.getBackground().darker(), 2),
                    BorderFactory.createEmptyBorder(7, 11, 7, 11)
                ));
            }
            
            public void mouseExited(MouseEvent evt) {
                // Restaurar color original
                switch (tipo.toLowerCase()) {
                    case "guardar":
                        boton.setBackground(COLOR_EXITO);
                        break;
                    case "modificar":
                        boton.setBackground(COLOR_ACENTO);
                        break;
                    case "eliminar":
                        boton.setBackground(COLOR_ERROR);
                        break;
                    case "buscar":
                    case "reporte":
                        boton.setBackground(COLOR_PRIMARIO);
                        break;
                    case "limpiar":
                        boton.setBackground(COLOR_BORDE);
                        break;
                    default:
                        boton.setBackground(COLOR_PRIMARIO);
                        break;
                }
                boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(boton.getBackground().darker(), 1),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            }
        });
        
        // ========================================
        // VERIFICACIÓN FINAL DE VISIBILIDAD
        // ========================================
        boton.revalidate();
        boton.repaint();
        
        return boton;
    }
    
    // ========================================
    // CREAR BOTÓN CON BORDES COMPLETAMENTE REDONDEADOS
    // ========================================
    public static JButton crearBotonRedondeado(String texto, String tipo) {
        System.out.println("🔘 Creando botón redondeado: " + texto + " - Tipo: " + tipo);
        
        JButton boton = crearBotonEstilo(texto, tipo);
        
        // Crear borde completamente redondeado
        int radio = 20; // Radio de las esquinas redondeadas
        boton.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(radio, boton.getBackground().darker()),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        System.out.println("🔘 Botón creado - Background: " + boton.getBackground() + 
                          " - Foreground: " + boton.getForeground() + 
                          " - Opaque: " + boton.isOpaque() + 
                          " - ContentAreaFilled: " + boton.isContentAreaFilled());
        
        return boton;
    }
    
    // ========================================
    // CLASE INTERNA PARA BORDES REDONDEADOS
    // ========================================
    private static class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color color;
        
        public RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(color);
            g2d.setStroke(new BasicStroke(2));
            g2d.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2d.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius/2, radius/2, radius/2, radius/2);
        }
        
        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }
    
    // ========================================
    // CREAR CAMPO DE TEXTO MATERIAL DESIGN
    // ========================================
    public static JTextField crearCampoTextoMaterial(int columnas, String placeholder) {
        JTextField campo = new JTextField(columnas);
        
        // Configuración básica
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(250, 40));
        campo.setMinimumSize(new Dimension(250, 40));
        campo.setMaximumSize(new Dimension(250, 40));
        campo.setToolTipText(placeholder);
        campo.setOpaque(true);
        campo.setBackground(COLOR_BLANCO);
        campo.setForeground(COLOR_TEXTO);
        
        // Borde personalizado
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        // Efectos de foco
        campo.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent evt) {
                campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_PRIMARIO, 2),
                    BorderFactory.createEmptyBorder(9, 14, 9, 14)
                ));
            }
            
            public void focusLost(FocusEvent evt) {
                campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDE, 1),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
            }
        });
        
        return campo;
    }
    
    // ========================================
    // CREAR COMBOBOX MATERIAL DESIGN
    // ========================================
    public static JComboBox<String> crearComboBoxMaterial(String[] opciones) {
        JComboBox<String> combo = new JComboBox<>(opciones);
        
        // Configuración básica
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setPreferredSize(new Dimension(250, 40));
        combo.setMinimumSize(new Dimension(250, 40));
        combo.setMaximumSize(new Dimension(250, 40));
        combo.setBackground(COLOR_BLANCO);
        combo.setForeground(COLOR_TEXTO);
        combo.setOpaque(true);
        
        // Borde personalizado
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        return combo;
    }
    
    // ========================================
    // CREAR TABLA MATERIAL DESIGN
    // ========================================
    public static JTable crearTablaMaterial(String[] columnas) {
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable tabla = new JTable(modelo);
        
        // Configuración básica
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabla.setRowHeight(35);
        tabla.setGridColor(COLOR_BORDE);
        tabla.setSelectionBackground(COLOR_PRIMARIO_OSCURO);
        tabla.setSelectionForeground(COLOR_BLANCO);
        tabla.setBackground(COLOR_BLANCO);
        tabla.setForeground(COLOR_TEXTO);
        
        // Header styling
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabla.getTableHeader().setBackground(COLOR_PRIMARIO);
        tabla.getTableHeader().setForeground(COLOR_BLANCO);
        tabla.getTableHeader().setBorder(BorderFactory.createLineBorder(COLOR_BORDE));
        
        return tabla;
    }
}
