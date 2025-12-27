package utilidades;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

/**
 * Componente de tabla mejorada con filtros, ordenamiento y estilos modernos
 */
public class TablaMejorada extends JPanel {
    
    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtFiltro;
    private JComboBox<String> cmbColumnaFiltro;
    private JButton btnLimpiarFiltro;
    private JLabel lblContador;
    
    private List<Object[]> datosOriginales;
    private String[] nombresColumnas;
    private boolean[] columnasEditables;
    
    // Colores y estilos
    private Color colorFondo = new Color(250, 250, 250);
    private Color colorEncabezado = new Color(52, 73, 94);
    private Color colorFilaPar = new Color(255, 255, 255);
    private Color colorFilaImpar = new Color(245, 245, 245);
    private Color colorSeleccion = NotificadorUI.COLOR_INFO;
    
    public TablaMejorada(String[] nombresColumnas) {
        this.nombresColumnas = nombresColumnas;
        this.columnasEditables = new boolean[nombresColumnas.length];
        Arrays.fill(this.columnasEditables, false);
        this.datosOriginales = new ArrayList<>();
        
        configurarComponente();
        crearComponentes();
        configurarLayout();
        configurarEventos();
    }
    
    public TablaMejorada(String[] nombresColumnas, boolean[] columnasEditables) {
        this.nombresColumnas = nombresColumnas;
        this.columnasEditables = columnasEditables;
        this.datosOriginales = new ArrayList<>();
        
        configurarComponente();
        crearComponentes();
        configurarLayout();
        configurarEventos();
    }
    
    private void configurarComponente() {
        setBackground(colorFondo);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new BorderLayout());
    }
    
    private void crearComponentes() {
        // Crear modelo de tabla
        modelo = new DefaultTableModel(nombresColumnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return columnasEditables[column];
            }
        };
        
        // Crear tabla
        tabla = new JTable(modelo);
        configurarTabla();
        
        // Panel de filtros
        JPanel panelFiltros = crearPanelFiltros();
        
        // Panel de información
        JPanel panelInfo = crearPanelInfo();
        
        // Agregar componentes
        add(panelFiltros, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelInfo, BorderLayout.SOUTH);
    }
    
    private void configurarTabla() {
        // Configurar apariencia
        tabla.setRowHeight(30);
        tabla.setIntercellSpacing(new Dimension(5, 2));
        tabla.setGridColor(new Color(220, 220, 220));
        tabla.setShowGrid(true);
        tabla.setShowVerticalLines(true);
        tabla.setShowHorizontalLines(true);
        
        // Configurar encabezado
        JTableHeader header = tabla.getTableHeader();
        header.setDefaultRenderer(new EncabezadoRenderer());
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));
        header.setBackground(colorEncabezado);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 12));
        
        // Configurar selección
        tabla.setSelectionBackground(colorSeleccion);
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Configurar renderizador de celdas
        tabla.setDefaultRenderer(Object.class, new CeldaRenderer());
        
        // Configurar ordenamiento
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);
        tabla.setRowSorter(sorter);
        
        // Configurar doble clic para editar
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int fila = tabla.getSelectedRow();
                    int columna = tabla.getSelectedColumn();
                    if (fila >= 0 && columna >= 0 && columnasEditables[columna]) {
                        tabla.editCellAt(fila, columna);
                    }
                }
            }
        });
    }
    
    private JPanel crearPanelFiltros() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBackground(colorFondo);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(colorEncabezado, 2),
            "Filtros",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            colorEncabezado
        ));
        
        // Combo de columna
        cmbColumnaFiltro = new JComboBox<>();
        for (int i = 0; i < nombresColumnas.length; i++) {
            cmbColumnaFiltro.addItem(nombresColumnas[i]);
        }
        cmbColumnaFiltro.setPreferredSize(new Dimension(150, 30));
        
        // Campo de filtro
        txtFiltro = new JTextField(20);
        txtFiltro.setPreferredSize(new Dimension(200, 30));
        txtFiltro.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorEncabezado, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        // Botón limpiar
        btnLimpiarFiltro = new JButton("Limpiar");
        btnLimpiarFiltro.setPreferredSize(new Dimension(100, 30));
        btnLimpiarFiltro.setBackground(NotificadorUI.COLOR_ADVERTENCIA);
        btnLimpiarFiltro.setForeground(Color.WHITE);
        btnLimpiarFiltro.setBorder(BorderFactory.createEmptyBorder());
        btnLimpiarFiltro.setFocusPainted(false);
        btnLimpiarFiltro.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Efectos hover
        btnLimpiarFiltro.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnLimpiarFiltro.setBackground(NotificadorUI.COLOR_ADVERTENCIA.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                btnLimpiarFiltro.setBackground(NotificadorUI.COLOR_ADVERTENCIA);
            }
        });
        
        panel.add(new JLabel("Filtrar por:"));
        panel.add(cmbColumnaFiltro);
        panel.add(new JLabel("Valor:"));
        panel.add(txtFiltro);
        panel.add(btnLimpiarFiltro);
        
        return panel;
    }
    
    private JPanel crearPanelInfo() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBackground(colorFondo);
        panel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
        
        lblContador = new JLabel("Total de registros: 0");
        lblContador.setFont(new Font("Arial", Font.PLAIN, 12));
        lblContador.setForeground(colorEncabezado);
        
        panel.add(lblContador);
        
        return panel;
    }
    
    private void configurarLayout() {
        // El layout ya está configurado en configurarComponente()
    }
    
    private void configurarEventos() {
        // Evento de filtro en tiempo real
        txtFiltro.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { aplicarFiltro(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { aplicarFiltro(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { aplicarFiltro(); }
        });
        
        // Evento del botón limpiar
        btnLimpiarFiltro.addActionListener(e -> limpiarFiltro());
        
        // Evento de cambio de columna de filtro
        cmbColumnaFiltro.addActionListener(e -> aplicarFiltro());
    }
    
    private void aplicarFiltro() {
        String filtro = txtFiltro.getText().toLowerCase().trim();
        String columnaSeleccionada = (String) cmbColumnaFiltro.getSelectedItem();
        
        if (filtro.isEmpty()) {
            // Mostrar todos los datos
            cargarDatos(datosOriginales);
        } else {
            // Filtrar datos
            List<Object[]> datosFiltrados = new ArrayList<>();
            int indiceColumna = Arrays.asList(nombresColumnas).indexOf(columnaSeleccionada);
            
            for (Object[] fila : datosOriginales) {
                if (indiceColumna >= 0 && indiceColumna < fila.length && fila[indiceColumna] != null) {
                    String valor = fila[indiceColumna].toString().toLowerCase();
                    if (valor.contains(filtro)) {
                        datosFiltrados.add(fila);
                    }
                }
            }
            
            cargarDatos(datosFiltrados);
        }
        
        actualizarContador();
    }
    
    private void limpiarFiltro() {
        txtFiltro.setText("");
        cmbColumnaFiltro.setSelectedIndex(0);
        cargarDatos(datosOriginales);
        actualizarContador();
    }
    
    private void cargarDatos(List<Object[]> datos) {
        modelo.setRowCount(0);
        for (Object[] fila : datos) {
            modelo.addRow(fila);
        }
    }
    
    private void actualizarContador() {
        int total = modelo.getRowCount();
        lblContador.setText("Total de registros: " + total);
    }
    
    // Métodos públicos para manipular la tabla
    
    /**
     * Agrega una fila a la tabla
     */
    public void agregarFila(Object[] datos) {
        datosOriginales.add(datos);
        if (txtFiltro.getText().trim().isEmpty()) {
            modelo.addRow(datos);
        }
        actualizarContador();
    }
    
    /**
     * Agrega múltiples filas a la tabla
     */
    public void agregarFilas(List<Object[]> datos) {
        datosOriginales.addAll(datos);
        if (txtFiltro.getText().trim().isEmpty()) {
            for (Object[] fila : datos) {
                modelo.addRow(fila);
            }
        }
        actualizarContador();
    }
    
    /**
     * Elimina una fila de la tabla
     */
    public void eliminarFila(int indice) {
        if (indice >= 0 && indice < datosOriginales.size()) {
            datosOriginales.remove(indice);
            aplicarFiltro(); // Reaplicar filtro
        }
    }
    
    /**
     * Actualiza una fila en la tabla
     */
    public void actualizarFila(int indice, Object[] nuevosDatos) {
        if (indice >= 0 && indice < datosOriginales.size()) {
            datosOriginales.set(indice, nuevosDatos);
            aplicarFiltro(); // Reaplicar filtro
        }
    }
    
    /**
     * Limpia todos los datos de la tabla
     */
    public void limpiarDatos() {
        datosOriginales.clear();
        modelo.setRowCount(0);
        actualizarContador();
    }
    
    /**
     * Obtiene la fila seleccionada
     */
    public Object[] obtenerFilaSeleccionada() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            Object[] datos = new Object[nombresColumnas.length];
            for (int i = 0; i < nombresColumnas.length; i++) {
                datos[i] = tabla.getValueAt(fila, i);
            }
            return datos;
        }
        return null;
    }
    
    /**
     * Obtiene el índice de la fila seleccionada
     */
    public int obtenerIndiceSeleccionado() {
        return tabla.getSelectedRow();
    }
    
    /**
     * Obtiene todos los datos de la tabla
     */
    public List<Object[]> obtenerTodosLosDatos() {
        return new ArrayList<>(datosOriginales);
    }
    
    /**
     * Obtiene los datos filtrados actuales
     */
    public List<Object[]> obtenerDatosFiltrados() {
        List<Object[]> datos = new ArrayList<>();
        for (int i = 0; i < modelo.getRowCount(); i++) {
            Object[] fila = new Object[nombresColumnas.length];
            for (int j = 0; j < nombresColumnas.length; j++) {
                fila[j] = modelo.getValueAt(i, j);
            }
            datos.add(fila);
        }
        return datos;
    }
    
    /**
     * Establece si una columna es editable
     */
    public void setColumnaEditable(int columna, boolean editable) {
        if (columna >= 0 && columna < columnasEditables.length) {
            columnasEditables[columna] = editable;
        }
    }
    
    /**
     * Obtiene la tabla JTable subyacente
     */
    public JTable getTabla() {
        return tabla;
    }
    
    /**
     * Obtiene el modelo de la tabla
     */
    public DefaultTableModel getModelo() {
        return modelo;
    }
    
    // Renderizadores personalizados
    
    private class EncabezadoRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setHorizontalAlignment(SwingConstants.CENTER);
            setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            return this;
        }
    }
    
    private class CeldaRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            // Configurar alineación
            if (value instanceof Number) {
                setHorizontalAlignment(SwingConstants.RIGHT);
            } else {
                setHorizontalAlignment(SwingConstants.LEFT);
            }
            
            // Configurar colores de fondo alternados
            if (!isSelected) {
                if (row % 2 == 0) {
                    setBackground(colorFilaPar);
                } else {
                    setBackground(colorFilaImpar);
                }
            }
            
            // Configurar borde
            setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
            
            return this;
        }
    }
    
    /**
     * Ejemplo de uso
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tabla Mejorada - Ejemplo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            
            // Crear tabla con columnas
            String[] columnas = {"ID", "Nombre", "Edad", "Email", "Activo"};
            boolean[] editables = {false, true, true, true, true};
            
            TablaMejorada tablaMejorada = new TablaMejorada(columnas, editables);
            
            // Agregar datos de ejemplo
            List<Object[]> datos = Arrays.asList(
                new Object[]{1, "Juan Pérez", 25, "juan@email.com", true},
                new Object[]{2, "María García", 30, "maria@email.com", false},
                new Object[]{3, "Carlos López", 28, "carlos@email.com", true},
                new Object[]{4, "Ana Martínez", 35, "ana@email.com", true},
                new Object[]{5, "Luis Rodríguez", 22, "luis@email.com", false}
            );
            
            tablaMejorada.agregarFilas(datos);
            
            frame.add(tablaMejorada);
            frame.setVisible(true);
        });
    }
}
