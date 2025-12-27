package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.RegistroMedico;
import controlador.ControladorRegistroMedico;
import utilidades.UIThemeManager;

public class FrmRegistroMedico extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtCodigo, txtFecha, txtPeso, txtAltura, txtPresionArterial;
    public JTextArea txtSintomas, txtDiagnostico, txtTratamiento, txtObservaciones;
    public JComboBox<String> cmbTipoConsulta, cmbEstado, cmbUrgencia;
    public JButton btnGuardar, btnModificar, btnEliminar, btnBuscar, btnGenerarReporte, btnLimpiar, btnVolverMenu;
    public JTable tblRegistrosMedicos;
    public JLabel lblMensaje;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private ControladorRegistroMedico controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmRegistroMedico() {
        try {
            configurarEstilosGlobales();
            configurarVentana();
            crearComponentes();
            configurarLayout();
            configurarEventos();
            inicializarControlador();
            setLocationRelativeTo(null);
            
            System.out.println("✅ Formulario de registros médicos inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al inicializar formulario de registros médicos: " + e.getMessage());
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
        setTitle("Registros Médicos - Sistema de Brigadas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        try {
            System.out.println("🏗️ Creando componentes del formulario de registros médicos...");
            
            // Campos de texto usando UIThemeManager
            txtCodigo = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese el código del registro");
            txtFecha = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese la fecha (DD/MM/AAAA)");
            txtPeso = UIThemeManager.crearCampoTextoMaterial(10, "Ingrese el peso (kg)");
            txtAltura = UIThemeManager.crearCampoTextoMaterial(10, "Ingrese la altura (cm)");
            txtPresionArterial = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese la presión arterial");
            
            // Áreas de texto
            txtSintomas = crearAreaTexto(3, 25, "Ingrese los síntomas");
            txtDiagnostico = crearAreaTexto(3, 25, "Ingrese el diagnóstico");
            txtTratamiento = crearAreaTexto(3, 25, "Ingrese el tratamiento");
            txtObservaciones = crearAreaTexto(3, 25, "Ingrese observaciones adicionales");
            
            // Combo boxes usando UIThemeManager
            cmbTipoConsulta = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione tipo", "Consulta General", "Emergencia", "Seguimiento", "Preventiva"});
            cmbEstado = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione estado", "Activo", "Completado", "Cancelado", "En proceso"});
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
            tblRegistrosMedicos = new JTable();
            configurarTabla();
            
            // Mensaje
            lblMensaje = crearLabel("Complete los campos para registrar un nuevo registro médico", 12, Font.PLAIN);
            lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
            
            System.out.println("✅ Componentes del formulario de registros médicos creados exitosamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al crear componentes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear componentes del formulario de registros médicos", e);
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
            
            // Panel de contenido
            JPanel panelContenido = crearPanelContenido();
            
            // Agregar componentes
            add(panelPrincipal);
            panelPrincipal.add(panelContenido, BorderLayout.CENTER);
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar layout: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar layout del formulario de registros médicos", e);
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
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título
        JLabel lblTitulo = crearLabelTitulo("REGISTROS MÉDICOS");
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        // Panel central con formulario y tabla
        JPanel panelCentral = new JPanel(new BorderLayout(20, 0));
        panelCentral.setOpaque(false);
        
        // Panel del formulario (izquierda) con scroll
        JScrollPane scrollFormulario = new JScrollPane(crearPanelFormulario());
        scrollFormulario.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollFormulario.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollFormulario.setPreferredSize(new Dimension(400, 0));
        scrollFormulario.setBorder(BorderFactory.createEmptyBorder());
        
        // Panel de la tabla (derecha) con scroll
        JScrollPane scrollTabla = new JScrollPane(crearPanelTabla());
        scrollTabla.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollTabla.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollTabla.setBorder(BorderFactory.createEmptyBorder());
        
        panelCentral.add(scrollFormulario, BorderLayout.WEST);
        panelCentral.add(scrollTabla, BorderLayout.CENTER);
        
        panel.add(panelCentral, BorderLayout.CENTER);
        
        // Panel de botones (abajo)
        panel.add(crearPanelBotones(), BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setPreferredSize(new Dimension(400, 0));
        panel.setMaximumSize(new Dimension(400, Integer.MAX_VALUE));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // Título del formulario
        JLabel lblFormulario = crearLabel("DATOS DEL REGISTRO MÉDICO", 16, Font.BOLD);
        lblFormulario.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblFormulario.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(lblFormulario);
        
        // Campos del formulario
        panel.add(crearCampoFormulario("Código:", txtCodigo));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Fecha:", txtFecha));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Peso:", txtPeso));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Altura:", txtAltura));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Presión Arterial:", txtPresionArterial));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Tipo Consulta:", cmbTipoConsulta));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Estado:", cmbEstado));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Urgencia:", cmbUrgencia));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Síntomas:", txtSintomas));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Diagnóstico:", txtDiagnostico));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Tratamiento:", txtTratamiento));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Observaciones:", txtObservaciones));
        
        return panel;
    }
    
    private JPanel crearCampoFormulario(String label, JComponent componente) {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setOpaque(false);
        
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(UIThemeManager.COLOR_TEXTO);
        lbl.setPreferredSize(new Dimension(120, 25));
        
        panel.add(lbl, BorderLayout.WEST);
        panel.add(componente, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // Título de la tabla
        JLabel lblTabla = crearLabel("LISTA DE REGISTROS MÉDICOS", 16, Font.BOLD);
        lblTabla.setHorizontalAlignment(SwingConstants.CENTER);
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        panel.add(lblTabla, BorderLayout.NORTH);
        
        // Tabla con scroll
        JScrollPane scrollPane = new JScrollPane(tblRegistrosMedicos);
        scrollPane.setBorder(BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        // Primera fila de botones
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelSuperior.setOpaque(false);
        panelSuperior.add(btnGuardar);
        panelSuperior.add(btnModificar);
        panelSuperior.add(btnEliminar);
        panelSuperior.add(btnBuscar);
        
        // Segunda fila de botones
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelInferior.setOpaque(false);
        panelInferior.add(btnGenerarReporte);
        panelInferior.add(btnLimpiar);
        panelInferior.add(btnVolverMenu);
        
        panel.add(panelSuperior);
        panel.add(panelInferior);
        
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
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        return label;
    }
    
    private JLabel crearLabel(String texto, int tamano, int estilo) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", estilo, tamano));
        label.setForeground(UIThemeManager.COLOR_TEXTO);
        return label;
    }
    
    private JTextArea crearAreaTexto(int filas, int columnas, String placeholder) {
        JTextArea area = new JTextArea(filas, columnas);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        area.setPreferredSize(new Dimension(200, 60));
        area.setMinimumSize(new Dimension(200, 60));
        area.setMaximumSize(new Dimension(200, 60));
        area.setToolTipText(placeholder);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setOpaque(true);
        area.setBackground(UIThemeManager.COLOR_BLANCO);
        area.setForeground(UIThemeManager.COLOR_TEXTO);
        
        // Borde personalizado
        area.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        return area;
    }
    
    private void configurarTabla() {
        // Modelo de la tabla
        String[] columnas = {"Código", "Fecha", "Peso", "Altura", "Presión", "Tipo", "Estado", "Urgencia", "Síntomas", "Diagnóstico"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer la tabla no editable
            }
        };
        tblRegistrosMedicos.setModel(modelo);
        
        // Configurar renderer para filas alternadas
        tblRegistrosMedicos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(UIThemeManager.COLOR_BLANCO);
                    } else {
                        c.setBackground(UIThemeManager.COLOR_FONDO);
                    }
                } else {
                    c.setBackground(UIThemeManager.COLOR_PRIMARIO_OSCURO);
                    c.setForeground(UIThemeManager.COLOR_BLANCO);
                }
                
                return c;
            }
        });
        
        // Configurar tabla
        tblRegistrosMedicos.setRowHeight(25);
        tblRegistrosMedicos.setSelectionBackground(UIThemeManager.COLOR_PRIMARIO_OSCURO);
        tblRegistrosMedicos.setSelectionForeground(UIThemeManager.COLOR_BLANCO);
        tblRegistrosMedicos.setGridColor(UIThemeManager.COLOR_BORDE);
        tblRegistrosMedicos.setShowGrid(true);
        tblRegistrosMedicos.setIntercellSpacing(new Dimension(1, 1));
        
        // Header styling - Aplicar estilos consistentes
        JTableHeader header = tblRegistrosMedicos.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(200, 200, 200));
        header.setForeground(Color.BLACK);
        header.setOpaque(true);
        header.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150)));
    }
    
    // ========================================
    // CONFIGURACIÓN DE EVENTOS
    // ========================================
    private void configurarEventos() {
        try {
            // Eventos de los botones
            btnGuardar.addActionListener(e -> {
                try {
                    if (controlador != null) {
                        controlador.guardarRegistro();
                    } else {
                        mostrarMensaje("Controlador no inicializado");
                    }
                } catch (Exception ex) {
                    System.err.println("Error al guardar: " + ex.getMessage());
                    mostrarError("Error al guardar: " + ex.getMessage());
                }
            });
            
            btnModificar.addActionListener(e -> {
                try {
                    if (controlador != null) {
                        controlador.modificarRegistro();
                    } else {
                        mostrarMensaje("Controlador no inicializado");
                    }
                } catch (Exception ex) {
                    System.err.println("Error al modificar: " + ex.getMessage());
                    mostrarError("Error al modificar: " + ex.getMessage());
                }
            });
            
            btnEliminar.addActionListener(e -> {
                try {
                    if (controlador != null) {
                        controlador.eliminarRegistro();
                    } else {
                        mostrarMensaje("Controlador no inicializado");
                    }
                } catch (Exception ex) {
                    System.err.println("Error al eliminar: " + ex.getMessage());
                    mostrarError("Error al eliminar: " + ex.getMessage());
                }
            });
            
            btnBuscar.addActionListener(e -> {
                try {
                    if (controlador != null) {
                        controlador.buscarRegistro();
                    } else {
                        mostrarMensaje("Controlador no inicializado");
                    }
                } catch (Exception ex) {
                    System.err.println("Error al buscar: " + ex.getMessage());
                    mostrarError("Error al buscar: " + ex.getMessage());
                }
            });
            
            btnGenerarReporte.addActionListener(e -> {
                try {
                    if (controlador != null) {
                        controlador.generarReporte();
                    } else {
                        mostrarMensaje("Controlador no inicializado");
                    }
                } catch (Exception ex) {
                    System.err.println("Error al generar reporte: " + ex.getMessage());
                    mostrarError("Error al generar reporte: " + ex.getMessage());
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
            
            btnVolverMenu.addActionListener(e -> {
                try {
                    int confirmacion = JOptionPane.showConfirmDialog(
                        this,
                        "¿Está seguro de volver al menú principal?",
                        "Confirmar Salida",
                        JOptionPane.YES_NO_OPTION
                    );
                    
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        this.dispose();
                    }
                } catch (Exception ex) {
                    System.err.println("Error al volver al menú: " + ex.getMessage());
                    this.dispose();
                }
            });
            
            // Evento de doble clic en la tabla
            tblRegistrosMedicos.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        try {
                            cargarRegistroSeleccionado();
                        } catch (Exception ex) {
                            System.err.println("Error al cargar registro: " + ex.getMessage());
                            mostrarError("Error al cargar registro: " + ex.getMessage());
                        }
                    }
                }
            });
            
            System.out.println("✅ Eventos del formulario de registros médicos configurados correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar eventos: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar eventos del formulario de registros médicos", e);
        }
    }
    
    // ========================================
    // INICIALIZACIÓN DEL CONTROLADOR
    // ========================================
    private void inicializarControlador() {
        try {
            controlador = new ControladorRegistroMedico(this);
            System.out.println("✅ Controlador de registros médicos inicializado correctamente");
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
    
    private void cargarRegistroSeleccionado() {
        try {
            int filaSeleccionada = tblRegistrosMedicos.getSelectedRow();
            if (filaSeleccionada >= 0) {
                // Aquí se implementaría la lógica para cargar el registro seleccionado
                System.out.println("Cargando registro de la fila: " + filaSeleccionada);
            }
        } catch (Exception e) {
            System.err.println("Error al cargar registro seleccionado: " + e.getMessage());
        }
    }
    
    // ========================================
    // MÉTODOS GETTERS PARA EL CONTROLADOR
    // ========================================
    public String getCodigo() { 
        try {
            return txtCodigo.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener código: " + e.getMessage());
            return "";
        }
    }
    
    public String getFecha() { 
        try {
            return txtFecha.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener fecha: " + e.getMessage());
            return "";
        }
    }
    
    public String getPeso() { 
        try {
            return txtPeso.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener peso: " + e.getMessage());
            return "";
        }
    }
    
    public String getAltura() { 
        try {
            return txtAltura.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener altura: " + e.getMessage());
            return "";
        }
    }
    
    public String getPresionArterial() { 
        try {
            return txtPresionArterial.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener presión arterial: " + e.getMessage());
            return "";
        }
    }
    
    public String getSintomas() { 
        try {
            return txtSintomas.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener síntomas: " + e.getMessage());
            return "";
        }
    }
    
    public String getDiagnostico() { 
        try {
            return txtDiagnostico.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener diagnóstico: " + e.getMessage());
            return "";
        }
    }
    
    public String getTratamiento() { 
        try {
            return txtTratamiento.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener tratamiento: " + e.getMessage());
            return "";
        }
    }
    
    public String getObservaciones() { 
        try {
            return txtObservaciones.getText().trim(); 
        } catch (Exception e) {
            System.err.println("Error al obtener observaciones: " + e.getMessage());
            return "";
        }
    }
    
    public String getTipoConsulta() { 
        try {
            return (String) cmbTipoConsulta.getSelectedItem(); 
        } catch (Exception e) {
            System.err.println("Error al obtener tipo de consulta: " + e.getMessage());
            return "";
        }
    }
    
    public String getEstado() { 
        try {
            return (String) cmbEstado.getSelectedItem(); 
        } catch (Exception e) {
            System.err.println("Error al obtener estado: " + e.getMessage());
            return "";
        }
    }
    
    public String getUrgencia() { 
        try {
            return (String) cmbUrgencia.getSelectedItem(); 
        } catch (Exception e) {
            System.err.println("Error al obtener urgencia: " + e.getMessage());
            return "";
        }
    }
    
    // Métodos adicionales necesarios para el controlador
    public String getCedulaPaciente() {
        try {
            // Por ahora usamos el código como cédula del paciente
            return txtCodigo.getText().trim();
        } catch (Exception e) {
            System.err.println("Error al obtener cédula del paciente: " + e.getMessage());
            return "";
        }
    }
    
    public String getCedulaProfesional() {
        try {
            // Por ahora retornamos un valor por defecto
            return "PROF001";
        } catch (Exception e) {
            System.err.println("Error al obtener cédula del profesional: " + e.getMessage());
            return "PROF001";
        }
    }
    
    public String getPrioridad() {
        try {
            return (String) cmbUrgencia.getSelectedItem();
        } catch (Exception e) {
            System.err.println("Error al obtener prioridad: " + e.getMessage());
            return "";
        }
    }
    
    // Métodos setter necesarios para el controlador
    public void setCodigo(String codigo) {
        try {
            txtCodigo.setText(codigo != null ? codigo : "");
        } catch (Exception e) {
            System.err.println("Error al establecer código: " + e.getMessage());
        }
    }
    
    public void setPaciente(String paciente) {
        try {
            // Por ahora no tenemos campo específico para paciente
            System.out.println("Campo paciente establecido: " + paciente);
        } catch (Exception e) {
            System.err.println("Error al establecer paciente: " + e.getMessage());
        }
    }
    
    public void setProfesional(String profesional) {
        try {
            // Por ahora no tenemos campo específico para profesional
            System.out.println("Campo profesional establecido: " + profesional);
        } catch (Exception e) {
            System.err.println("Error al establecer profesional: " + e.getMessage());
        }
    }
    
    public void setDiagnostico(String diagnostico) {
        try {
            txtDiagnostico.setText(diagnostico != null ? diagnostico : "");
        } catch (Exception e) {
            System.err.println("Error al establecer diagnóstico: " + e.getMessage());
        }
    }
    
    public void setTratamiento(String tratamiento) {
        try {
            txtTratamiento.setText(tratamiento != null ? tratamiento : "");
        } catch (Exception e) {
            System.err.println("Error al establecer tratamiento: " + e.getMessage());
        }
    }
    
    public void setObservaciones(String observaciones) {
        try {
            txtObservaciones.setText(observaciones != null ? observaciones : "");
        } catch (Exception e) {
            System.err.println("Error al establecer observaciones: " + e.getMessage());
        }
    }
    
    public void setTipoConsulta(String tipoConsulta) {
        try {
            if (tipoConsulta != null && !tipoConsulta.isEmpty()) {
                for (int i = 0; i < cmbTipoConsulta.getItemCount(); i++) {
                    if (cmbTipoConsulta.getItemAt(i).equals(tipoConsulta)) {
                        cmbTipoConsulta.setSelectedIndex(i);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al establecer tipo de consulta: " + e.getMessage());
        }
    }
    
    public void setEstado(String estado) {
        try {
            if (estado != null && !estado.isEmpty()) {
                for (int i = 0; i < cmbEstado.getItemCount(); i++) {
                    if (cmbEstado.getItemAt(i).equals(estado)) {
                        cmbEstado.setSelectedIndex(i);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al establecer estado: " + e.getMessage());
        }
    }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void cargarRegistrosMedicos(List<RegistroMedico> registros) {
        try {
            DefaultTableModel modelo = (DefaultTableModel) tblRegistrosMedicos.getModel();
            modelo.setRowCount(0);
            
            if (registros != null) {
                for (RegistroMedico registro : registros) {
                    Object[] fila = {
                        registro.getCodigo(),
                        registro.getFecha(),
                        "No especificado", // Peso - usar valor por defecto
                        "No especificado", // Altura - usar valor por defecto
                        "No especificado", // Presión Arterial - usar valor por defecto
                        registro.getTipoConsulta(),
                        registro.getEstado(),
                        "No especificado", // Urgencia - usar valor por defecto
                        "No especificado", // Síntomas - usar valor por defecto
                        registro.getDiagnostico()
                    };
                    modelo.addRow(fila);
                }
            }
            
            mostrarMensaje("Se cargaron " + (registros != null ? registros.size() : 0) + " registros médicos");
            
        } catch (Exception e) {
            System.err.println("Error al cargar registros médicos: " + e.getMessage());
            mostrarError("Error al cargar registros médicos: " + e.getMessage());
        }
    }
    
    public void limpiarFormulario() {
        try {
            txtCodigo.setText("");
            txtFecha.setText("");
            txtPeso.setText("");
            txtAltura.setText("");
            txtPresionArterial.setText("");
            txtSintomas.setText("");
            txtDiagnostico.setText("");
            txtTratamiento.setText("");
            txtObservaciones.setText("");
            cmbTipoConsulta.setSelectedIndex(0);
            cmbEstado.setSelectedIndex(0);
            cmbUrgencia.setSelectedIndex(0);
            txtCodigo.requestFocus();
            lblMensaje.setText("Complete los campos para registrar un nuevo registro médico");
            lblMensaje.setForeground(UIThemeManager.COLOR_TEXTO);
        } catch (Exception e) {
            System.err.println("Error al limpiar formulario: " + e.getMessage());
        }
    }
}
