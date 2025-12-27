package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.Visita;
import controlador.ControladorVisita;
import utilidades.UIThemeManager;

public class FrmVisita extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtCodigo, txtFecha, txtHora, txtMotivo;
    public JTextArea txtDiagnostico, txtTratamiento, txtObservaciones;
    public JComboBox<String> cmbTipoVisita, cmbEstado, cmbUrgencia;
    public JButton btnGuardar, btnModificar, btnEliminar, btnBuscar, btnGenerarReporte, btnLimpiar, btnVolverMenu;
    public JTable tblVisitas;
    public JLabel lblMensaje;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private ControladorVisita controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmVisita() {
        try {
            configurarEstilosGlobales();
            configurarVentana();
            crearComponentes();
            configurarLayout();
            configurarEventos();
            inicializarControlador();
            setLocationRelativeTo(null);
            
            System.out.println("Formulario de visitas inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("Error al inicializar formulario de visitas: " + e.getMessage());
            e.printStackTrace();
            mostrarErrorDialog("Error al inicializar la interfaz: " + e.getMessage());
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DE ESTILOS GLOBALES
    // ========================================
    private void configurarEstilosGlobales() {
        try {
            UIManager.put("Button.background", new Color(240, 240, 240));
            UIManager.put("Button.foreground", Color.BLACK);
            UIManager.put("TableHeader.background", new Color(200, 200, 200));
            UIManager.put("TableHeader.foreground", Color.BLACK);
            UIManager.put("Label.foreground", Color.BLACK);
            System.out.println("Estilos globales configurados correctamente");
        } catch (Exception e) {
            System.err.println("Error al configurar estilos globales: " + e.getMessage());
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DE LA VENTANA
    // ========================================
    private void configurarVentana() {
        setTitle("Gestión de Visitas - Sistema de Brigadas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        try {
            System.out.println("Creando componentes del formulario de visitas...");
            
            // Campos de texto usando UIThemeManager
            txtCodigo = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese el código de visita");
            txtFecha = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese la fecha (DD/MM/AAAA)");
            txtHora = UIThemeManager.crearCampoTextoMaterial(10, "Ingrese la hora (HH:MM)");
            txtMotivo = UIThemeManager.crearCampoTextoMaterial(30, "Ingrese el motivo de la visita");
            
            // Áreas de texto
            txtDiagnostico = crearAreaTexto(3, 25, "Ingrese el diagnóstico");
            txtTratamiento = crearAreaTexto(3, 25, "Ingrese el tratamiento");
            txtObservaciones = crearAreaTexto(3, 25, "Ingrese observaciones adicionales");
            
            // Combo boxes usando UIThemeManager
            cmbTipoVisita = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione tipo", "Consulta", "Emergencia", "Seguimiento", "Preventiva"});
            cmbEstado = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione estado", "Programada", "En curso", "Completada", "Cancelada"});
            cmbUrgencia = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione urgencia", "Baja", "Media", "Alta", "Crítica"});
            
            // Botones usando UIThemeManager
            btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
            btnModificar = UIThemeManager.crearBotonRedondeado("Modificar", "modificar");
            btnEliminar = UIThemeManager.crearBotonRedondeado("Eliminar", "eliminar");
            btnBuscar = UIThemeManager.crearBotonRedondeado("Buscar", "buscar");
            btnGenerarReporte = UIThemeManager.crearBotonRedondeado("Reporte", "reporte");
            btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
            btnVolverMenu = UIThemeManager.crearBotonRedondeado("Volver al Menú", "default");
            
            // Tabla
            tblVisitas = new JTable();
            configurarTabla();
            
            // Mensaje
            lblMensaje = crearLabel("Complete los campos para registrar una nueva visita", 12, Font.PLAIN);
            lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
            
            System.out.println("Componentes del formulario de visitas creados exitosamente");
            
        } catch (Exception e) {
            System.err.println("Error al crear componentes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear componentes del formulario de visitas", e);
        }
    }
    
    // ========================================
    // CONFIGURACIÓN DEL LAYOUT
    // ========================================
    private void configurarLayout() {
        try {
            setLayout(new BorderLayout());
            
            // Panel principal
            JPanel panelPrincipal = new JPanel(new BorderLayout());
            panelPrincipal.setBackground(new Color(245, 245, 245));
            
            // Panel izquierdo (formulario)
            JPanel panelIzquierdo = crearPanelFormulario();
            
            // Panel derecho (tabla)
            JPanel panelDerecho = crearPanelTabla();
            
            // Agregar paneles
            panelPrincipal.add(panelIzquierdo, BorderLayout.WEST);
            panelPrincipal.add(panelDerecho, BorderLayout.CENTER);
            
            add(panelPrincipal);
            
        } catch (Exception e) {
            System.err.println("Error al configurar layout: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar layout del formulario de visitas", e);
        }
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setPreferredSize(new Dimension(450, 0));
        panel.setMaximumSize(new Dimension(450, Integer.MAX_VALUE));
        
        // Título del formulario
        JLabel lblTitulo = crearLabel("FORMULARIO DE VISITAS", 18, Font.BOLD, new Color(30, 136, 229));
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
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Primera fila - Código
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(crearLabel("Código:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtCodigo, gbc);
        
        // Segunda fila - Fecha
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Fecha:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtFecha, gbc);
        
        // Tercera fila - Hora
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Hora:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtHora, gbc);
        
        // Cuarta fila - Tipo de Visita
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Tipo Visita:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbTipoVisita, gbc);
        
        // Quinta fila - Motivo
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Motivo:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtMotivo, gbc);
        
        // Sexta fila - Estado
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(crearLabel("Estado:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbEstado, gbc);
        
        // Séptima fila - Urgencia
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(crearLabel("Urgencia:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbUrgencia, gbc);
        
        // Octava fila - Diagnóstico
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(crearLabel("Diagnóstico:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(txtDiagnostico), gbc);
        
        // Novena fila - Tratamiento
        gbc.gridx = 0; gbc.gridy = 8;
        panel.add(crearLabel("Tratamiento:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(txtTratamiento), gbc);
        
        // Décima fila - Observaciones
        gbc.gridx = 0; gbc.gridy = 9;
        panel.add(crearLabel("Observaciones:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(txtObservaciones), gbc);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        
        // Panel superior para botones principales
        JPanel panelSuperior = new JPanel(new GridLayout(2, 3, 10, 10));
        panelSuperior.setOpaque(false);
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Agregar botones con verificación de null
        if (btnGuardar != null) panelSuperior.add(btnGuardar);
        if (btnModificar != null) panelSuperior.add(btnModificar);
        if (btnEliminar != null) panelSuperior.add(btnEliminar);
        if (btnBuscar != null) panelSuperior.add(btnBuscar);
        if (btnGenerarReporte != null) panelSuperior.add(btnGenerarReporte);
        if (btnLimpiar != null) panelSuperior.add(btnLimpiar);
        
        panel.add(panelSuperior);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(btnVolverMenu);
        
        return panel;
    }
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título de la tabla
        JLabel lblTabla = crearLabel("LISTA DE VISITAS REGISTRADAS", 18, Font.BOLD, new Color(30, 136, 229));
        lblTabla.setHorizontalAlignment(SwingConstants.CENTER);
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        panel.add(lblTabla, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblVisitas), BorderLayout.CENTER);
        
        return panel;
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES ESTILIZADOS
    // ========================================
    private JLabel crearLabel(String texto, int tamano, int estilo) {
        return crearLabel(texto, tamano, estilo, Color.BLACK);
    }
    
    private JLabel crearLabel(String texto, int tamano, int estilo, Color color) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", estilo, tamano));
        label.setForeground(color);
        return label;
    }
    
    private JTextArea crearAreaTexto(int filas, int columnas, String placeholder) {
        JTextArea area = new JTextArea(filas, columnas);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        area.setToolTipText(placeholder);
        
        return area;
    }
    
    private void configurarTabla() {
        String[] columnas = {"Código", "Fecha", "Hora", "Tipo Visita", "Motivo", "Estado", "Urgencia", "Diagnóstico", "Tratamiento", "Observaciones"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tblVisitas.setModel(modelo);
        tblVisitas.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblVisitas.setRowHeight(30);
        tblVisitas.setGridColor(new Color(200, 200, 200));
        tblVisitas.setSelectionBackground(new Color(100, 150, 200));
        tblVisitas.setSelectionForeground(Color.WHITE);
        
        // Header styling - Aplicar estilos consistentes
        JTableHeader header = tblVisitas.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(200, 200, 200));
        header.setForeground(Color.BLACK);
        header.setOpaque(true);
        header.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150)));
        
        // Alternating row colors para mejor legibilidad
        tblVisitas.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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
    }
    
    // ========================================
    // CONFIGURACIÓN DE EVENTOS
    // ========================================
    private void configurarEventos() {
        try {
            // Los botones principales se configuran en el controlador
            btnLimpiar.addActionListener(e -> limpiarFormulario());
            btnVolverMenu.addActionListener(e -> volverAlMenu());
            
            // Enter en campos
            txtCodigo.addActionListener(e -> txtFecha.requestFocus());
            txtFecha.addActionListener(e -> txtHora.requestFocus());
            txtHora.addActionListener(e -> cmbTipoVisita.requestFocus());
            cmbTipoVisita.addActionListener(e -> txtMotivo.requestFocus());
            txtMotivo.addActionListener(e -> cmbEstado.requestFocus());
            cmbEstado.addActionListener(e -> cmbUrgencia.requestFocus());
            cmbUrgencia.addActionListener(e -> txtDiagnostico.requestFocus());
            
            // JTextArea no tiene addActionListener, usar FocusListener
            txtDiagnostico.addFocusListener(new FocusAdapter() {
                public void focusLost(FocusEvent e) {
                    txtTratamiento.requestFocus();
                }
            });
            
            txtTratamiento.addFocusListener(new FocusAdapter() {
                public void focusLost(FocusEvent e) {
                    txtObservaciones.requestFocus();
                }
            });
            
            // Selección en tabla
            tblVisitas.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    cargarVisitaSeleccionada();
                }
            });
            
            System.out.println("Eventos del formulario de visitas configurados correctamente");
            
        } catch (Exception e) {
            System.err.println("Error al configurar eventos: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar eventos", e);
        }
    }
    
    // ========================================
    // INICIALIZACIÓN DEL CONTROLADOR
    // ========================================
    private void inicializarControlador() {
        try {
            controlador = new ControladorVisita(this, new modelo.VisitaDAO());
            if (controlador != null) {
                btnGuardar.addActionListener(e -> controlador.guardarVisita());
                btnModificar.addActionListener(e -> controlador.modificarVisita());
                btnEliminar.addActionListener(e -> controlador.eliminarVisita());
                btnBuscar.addActionListener(e -> controlador.buscarVisita());
                btnGenerarReporte.addActionListener(e -> controlador.generarReporte());
                lblMensaje.setText("Controlador y eventos configurados correctamente");
            } else {
                lblMensaje.setText("Error: Controlador no inicializado");
            }
            
            System.out.println("Controlador de visitas inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("Error al inicializar controlador: " + e.getMessage());
            e.printStackTrace();
            lblMensaje.setText("Error al inicializar el controlador");
        }
    }
    
    // ========================================
    // MÉTODOS DE FUNCIONALIDAD
    // ========================================
    public void limpiarFormulario() {
        txtCodigo.setText("");
        txtFecha.setText("");
        txtHora.setText("");
        txtMotivo.setText("");
        txtDiagnostico.setText("");
        txtTratamiento.setText("");
        txtObservaciones.setText("");
        cmbTipoVisita.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        cmbUrgencia.setSelectedIndex(0);
        lblMensaje.setText("Formulario limpiado");
        
        // Limpiar selección de tabla
        tblVisitas.clearSelection();
    }
    
    private void buscarVisita() {
        String codigo = txtCodigo.getText().trim();
        if (!codigo.isEmpty()) {
            lblMensaje.setText("Buscando visita con código: " + codigo);
            // El controlador se encarga de la búsqueda
        } else {
            // Si no hay código, cargar todas las visitas
            if (controlador != null) {
                controlador.cargarDatos();
            }
        }
    }
    
    private void cargarVisitaSeleccionada() {
        int fila = tblVisitas.getSelectedRow();
        if (fila >= 0) {
            // Aquí se cargarían los datos de la visita seleccionada en el formulario
            lblMensaje.setText("Visita seleccionada de la tabla");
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
    
    private void mostrarErrorDialog(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    // ========================================
    // MÉTODOS GETTERS PARA EL CONTROLADOR
    // ========================================
    public String getCodigo() { return txtCodigo.getText().trim(); }
    public String getFecha() { return txtFecha.getText().trim(); }
    public String getHora() { return txtHora.getText().trim(); }
    public String getMotivo() { return txtMotivo.getText().trim(); }
    public String getDiagnostico() { return txtDiagnostico.getText().trim(); }
    public String getTratamiento() { return txtTratamiento.getText().trim(); }
    public String getObservaciones() { return txtObservaciones.getText().trim(); }
    public String getTipoVisita() { return (String) cmbTipoVisita.getSelectedItem(); }
    public String getEstado() { return (String) cmbEstado.getSelectedItem(); }
    public String getUrgencia() { return (String) cmbUrgencia.getSelectedItem(); }
    
    // Métodos adicionales requeridos por el controlador
    public String getCedulaProfesional() { return ""; } // No implementado en esta vista
    public String getId() { return txtCodigo.getText().trim(); } // Usar código como ID
    public String getCedulaPaciente() { return ""; } // No implementado en esta vista
    
    // ========================================
    // MÉTODOS SETTER PARA EL CONTROLADOR
    // ========================================
    public void setCodigo(String codigo) { txtCodigo.setText(codigo != null ? codigo : ""); }
    public void setFamilia(String familia) { /* No implementado en esta vista */ }
    public void setProfesional(String profesional) { /* No implementado en esta vista */ }
    public void setObservaciones(String observaciones) { txtObservaciones.setText(observaciones != null ? observaciones : ""); }
    public void setTipoVisita(String tipoVisita) { 
        if (tipoVisita != null && !tipoVisita.isEmpty()) {
            for (int i = 0; i < cmbTipoVisita.getItemCount(); i++) {
                if (cmbTipoVisita.getItemAt(i).equals(tipoVisita)) {
                    cmbTipoVisita.setSelectedIndex(i);
                    break;
                }
            }
        }
    }
    public void setEstado(String estado) { 
        if (estado != null && !estado.isEmpty()) {
            for (int i = 0; i < cmbEstado.getItemCount(); i++) {
                if (cmbEstado.getItemAt(i).equals(estado)) {
                    cmbEstado.setSelectedIndex(i);
                    break;
                }
            }
        }
    }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    
    public void cargarVisitas(List<Visita> visitas) {
        try {
            DefaultTableModel modelo = (DefaultTableModel) tblVisitas.getModel();
            modelo.setRowCount(0);
            
            if (visitas != null && !visitas.isEmpty()) {
                for (Visita visita : visitas) {
                    Object[] fila = {
                        visita.getCodigo(),
                        visita.getFecha(),
                        "", // Hora no disponible en el modelo
                        visita.getTipoVisita(),
                        "", // Motivo no disponible en el modelo
                        visita.getEstado(),
                        "", // Urgencia no disponible en el modelo
                        "", // Diagnóstico no disponible en el modelo
                        "", // Tratamiento no disponible en el modelo
                        visita.getObservaciones()
                    };
                    modelo.addRow(fila);
                }
                lblMensaje.setText("Datos cargados: " + visitas.size() + " visitas");
            } else {
                lblMensaje.setText("No hay visitas registradas");
            }
        } catch (Exception e) {
            System.err.println("Error al cargar visitas en la tabla: " + e.getMessage());
            lblMensaje.setText("Error al cargar datos");
        }
    }
}
