package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.Familia;
import controlador.ControladorFamilia;
import utilidades.UIThemeManager;

public class FrmFamiliaMejorado extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtCodigo, txtApellido, txtDireccion, txtTelefono;
    public JTextArea txtObservaciones;
    public JComboBox<String> cmbComunidad, cmbTipoVivienda, cmbEstado;
    public JButton btnGuardar, btnModificar, btnEliminar, btnBuscar, btnGenerarReporte, btnLimpiar, btnVolverMenu;
    public JTable tblFamilias;
    public JLabel lblMensaje;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private ControladorFamilia controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmFamiliaMejorado() {
        try {
            configurarEstilosGlobales();
            configurarVentana();
            crearComponentes();
            configurarLayout();
            configurarEventos();
            inicializarControlador();
            setLocationRelativeTo(null);
            
            System.out.println("✅ Formulario de familias inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al inicializar formulario de familias: " + e.getMessage());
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
        setTitle("Gestión de Familias - Sistema de Brigadas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        try {
            System.out.println("🏗️ Creando componentes del formulario de familias...");
            
            // Campos de texto usando UIThemeManager
            txtCodigo = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese el código de familia");
            txtApellido = UIThemeManager.crearCampoTextoMaterial(25, "Ingrese el apellido de la familia");
            txtDireccion = UIThemeManager.crearCampoTextoMaterial(30, "Ingrese la dirección");
            txtTelefono = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese el teléfono");
            
            // Área de texto
            txtObservaciones = crearAreaTexto(3, 25, "Ingrese observaciones adicionales");
            
            // Combo boxes usando UIThemeManager
            cmbComunidad = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione comunidad", "Comunidad A", "Comunidad B", "Comunidad C"});
            cmbTipoVivienda = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione tipo", "Casa", "Apartamento", "Rancho", "Otro"});
            cmbEstado = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione estado", "Activa", "Inactiva", "En proceso"});
            
            // Botones usando UIThemeManager
            btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
            btnModificar = UIThemeManager.crearBotonRedondeado("Modificar", "modificar");
            btnEliminar = UIThemeManager.crearBotonRedondeado("Eliminar", "eliminar");
            btnBuscar = UIThemeManager.crearBotonRedondeado("Buscar", "buscar");
            btnGenerarReporte = UIThemeManager.crearBotonRedondeado("Reporte", "buscar");
            btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
            btnVolverMenu = UIThemeManager.crearBotonRedondeado("Volver al Menú", "default");
            
            // Tabla
            tblFamilias = new JTable();
            configurarTabla();
            
            // Mensaje
            lblMensaje = crearLabel("Complete los campos para registrar una nueva familia", 12, Font.PLAIN);
            lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
            
            System.out.println("✅ Componentes del formulario de familias creados exitosamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al crear componentes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear componentes del formulario de familias", e);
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
            throw new RuntimeException("Error al configurar layout del formulario de familias", e);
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
        JLabel lblTitulo = crearLabelTitulo("GESTIÓN DE FAMILIAS");
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        // Panel central con formulario y tabla
        JPanel panelCentral = new JPanel(new BorderLayout(20, 0));
        panelCentral.setOpaque(false);
        
        // Panel del formulario (izquierda) con scroll
        JScrollPane scrollFormulario = new JScrollPane(crearPanelFormulario());
        scrollFormulario.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollFormulario.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        panelCentral.add(scrollFormulario, BorderLayout.WEST);
        
        // Panel de la tabla (derecha) con scroll
        JScrollPane scrollTabla = new JScrollPane(crearPanelTabla());
        scrollTabla.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollTabla.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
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
        JLabel lblFormulario = crearLabel("DATOS DE LA FAMILIA", 16, Font.BOLD);
        lblFormulario.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblFormulario.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(lblFormulario);
        
        // Campos del formulario
        panel.add(crearCampoFormulario("Código:", txtCodigo));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Apellido:", txtApellido));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Dirección:", txtDireccion));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Teléfono:", txtTelefono));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Comunidad:", cmbComunidad));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Tipo Vivienda:", cmbTipoVivienda));
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(crearCampoFormulario("Estado:", cmbEstado));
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
        JLabel lblTabla = crearLabel("LISTA DE FAMILIAS", 16, Font.BOLD);
        lblTabla.setHorizontalAlignment(SwingConstants.CENTER);
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        panel.add(lblTabla, BorderLayout.NORTH);
        
        // Tabla con scroll
        JScrollPane scrollPane = new JScrollPane(tblFamilias);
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
        String[] columnas = {"Código", "Apellido", "Dirección", "Teléfono", "Comunidad", "Tipo Vivienda", "Estado", "Observaciones"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer la tabla no editable
            }
        };
        tblFamilias.setModel(modelo);
        
        // Configurar encabezado de tabla
        JTableHeader header = tblFamilias.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(new Color(200, 200, 200));
        header.setForeground(Color.BLACK);
        header.setOpaque(true);
        header.setBorder(BorderFactory.createLineBorder(UIThemeManager.COLOR_BORDE, 1));
        
        // Configurar renderer para filas alternadas
        tblFamilias.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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
        tblFamilias.setRowHeight(25);
        tblFamilias.setSelectionBackground(UIThemeManager.COLOR_PRIMARIO_OSCURO);
        tblFamilias.setSelectionForeground(UIThemeManager.COLOR_BLANCO);
        tblFamilias.setGridColor(UIThemeManager.COLOR_BORDE);
        tblFamilias.setShowGrid(true);
        tblFamilias.setIntercellSpacing(new Dimension(1, 1));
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
                        controlador.guardarFamilia();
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
                        controlador.modificarFamilia();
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
                        controlador.eliminarFamilia();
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
                        controlador.buscarFamilia();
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
            tblFamilias.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        try {
                            cargarFamiliaSeleccionada();
                        } catch (Exception ex) {
                            System.err.println("Error al cargar familia: " + ex.getMessage());
                            mostrarError("Error al cargar familia: " + ex.getMessage());
                        }
                    }
                }
            });
            
            System.out.println("✅ Eventos del formulario de familias configurados correctamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al configurar eventos: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al configurar eventos del formulario de familias", e);
        }
    }
    
    // ========================================
    // INICIALIZACIÓN DEL CONTROLADOR
    // ========================================
    private void inicializarControlador() {
        try {
            controlador = new ControladorFamilia(this);
            System.out.println("✅ Controlador de familias inicializado correctamente");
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
    
    private void cargarFamiliaSeleccionada() {
        try {
            int filaSeleccionada = tblFamilias.getSelectedRow();
            if (filaSeleccionada >= 0) {
                // Aquí se implementaría la lógica para cargar la familia seleccionada
                System.out.println("Cargando familia de la fila: " + filaSeleccionada);
            }
        } catch (Exception e) {
            System.err.println("Error al cargar familia seleccionada: " + e.getMessage());
        }
    }
    
    // ========================================
    // MÉTODOS GETTER Y SETTER PARA EL CONTROLADOR
    // ========================================
    
    // Métodos getter para obtener valores del formulario
    public String getCodigo() {
        try {
            return txtCodigo.getText();
        } catch (Exception e) {
            System.err.println("Error al obtener código: " + e.getMessage());
            return "";
        }
    }
    
    public String getApellido() {
        try {
            return txtApellido.getText();
        } catch (Exception e) {
            System.err.println("Error al obtener apellido: " + e.getMessage());
            return "";
        }
    }
    
    public int getNumeroMiembros() {
        try {
            // Por ahora retornamos un valor por defecto ya que no tenemos este campo
            return 1;
        } catch (Exception e) {
            System.err.println("Error al obtener número de miembros: " + e.getMessage());
            return 1;
        }
    }
    
    public String getTipoVivienda() {
        try {
            return cmbTipoVivienda.getSelectedItem() != null ? cmbTipoVivienda.getSelectedItem().toString() : "";
        } catch (Exception e) {
            System.err.println("Error al obtener tipo de vivienda: " + e.getMessage());
            return "";
        }
    }
    
    public String getEstadoEconomico() {
        try {
            // Por ahora retornamos un valor por defecto ya que no tenemos este campo
            return "Medio";
        } catch (Exception e) {
            System.err.println("Error al obtener estado económico: " + e.getMessage());
            return "Medio";
        }
    }
    
    public String getTelefono() {
        try {
            return txtTelefono.getText();
        } catch (Exception e) {
            System.err.println("Error al obtener teléfono: " + e.getMessage());
            return "";
        }
    }
    
    public String getDireccion() {
        try {
            return txtDireccion.getText();
        } catch (Exception e) {
            System.err.println("Error al obtener dirección: " + e.getMessage());
            return "";
        }
    }
    
    public String getObservaciones() {
        try {
            return txtObservaciones.getText();
        } catch (Exception e) {
            System.err.println("Error al obtener observaciones: " + e.getMessage());
            return "";
        }
    }
    
    public String getComunidad() {
        try {
            return cmbComunidad.getSelectedItem() != null ? cmbComunidad.getSelectedItem().toString() : "";
        } catch (Exception e) {
            System.err.println("Error al obtener comunidad: " + e.getMessage());
            return "";
        }
    }
    
    public String getEstado() {
        try {
            return cmbEstado.getSelectedItem() != null ? cmbEstado.getSelectedItem().toString() : "";
        } catch (Exception e) {
            System.err.println("Error al obtener estado: " + e.getMessage());
            return "";
        }
    }
    
    // Métodos setter para establecer valores en el formulario
    public void setCodigo(String codigo) {
        try {
            txtCodigo.setText(codigo != null ? codigo : "");
        } catch (Exception e) {
            System.err.println("Error al establecer código: " + e.getMessage());
        }
    }
    
    public void setApellido(String apellido) {
        try {
            txtApellido.setText(apellido != null ? apellido : "");
        } catch (Exception e) {
            System.err.println("Error al establecer apellido: " + e.getMessage());
        }
    }
    
    public void setTelefono(String telefono) {
        try {
            txtTelefono.setText(telefono != null ? telefono : "");
        } catch (Exception e) {
            System.err.println("Error al establecer teléfono: " + e.getMessage());
        }
    }
    
    public void setDireccion(String direccion) {
        try {
            txtDireccion.setText(direccion != null ? direccion : "");
        } catch (Exception e) {
            System.err.println("Error al establecer dirección: " + e.getMessage());
        }
    }
    
    public void setObservaciones(String observaciones) {
        try {
            txtObservaciones.setText(observaciones != null ? observaciones : "");
        } catch (Exception e) {
            System.err.println("Error al establecer observaciones: " + e.getMessage());
        }
    }
    
    public void setComunidad(String comunidad) {
        try {
            if (comunidad != null && !comunidad.isEmpty()) {
                cmbComunidad.setSelectedItem(comunidad);
            }
        } catch (Exception e) {
            System.err.println("Error al establecer comunidad: " + e.getMessage());
        }
    }
    
    public void setTipoVivienda(String tipoVivienda) {
        try {
            if (tipoVivienda != null && !tipoVivienda.isEmpty()) {
                cmbTipoVivienda.setSelectedItem(tipoVivienda);
            }
        } catch (Exception e) {
            System.err.println("Error al establecer tipo de vivienda: " + e.getMessage());
        }
    }
    
    public void setEstado(String estado) {
        try {
            if (estado != null && !estado.isEmpty()) {
                cmbEstado.setSelectedItem(estado);
            }
        } catch (Exception e) {
            System.err.println("Error al establecer estado: " + e.getMessage());
        }
    }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void cargarFamilias(List<Familia> familias) {
        try {
            DefaultTableModel modelo = (DefaultTableModel) tblFamilias.getModel();
            modelo.setRowCount(0);
            
            if (familias != null) {
                for (Familia familia : familias) {
                    Object[] fila = {
                        familia.getCodigo(),
                        familia.getApellido(),
                        familia.getDireccion(),
                        familia.getTelefono(),
                        familia.getComunidad(),
                        familia.getTipoVivienda(),
                        familia.getEstado(),
                        familia.getObservaciones()
                    };
                    modelo.addRow(fila);
                }
            }
            
            mostrarMensaje("Se cargaron " + (familias != null ? familias.size() : 0) + " familias");
            
        } catch (Exception e) {
            System.err.println("Error al cargar familias: " + e.getMessage());
            mostrarError("Error al cargar familias: " + e.getMessage());
        }
    }
    
    public void limpiarFormulario() {
        try {
            txtCodigo.setText("");
            txtApellido.setText("");
            txtDireccion.setText("");
            txtTelefono.setText("");
            txtObservaciones.setText("");
            cmbComunidad.setSelectedIndex(0);
            cmbTipoVivienda.setSelectedIndex(0);
            cmbEstado.setSelectedIndex(0);
            txtCodigo.requestFocus();
            lblMensaje.setText("Complete los campos para registrar una nueva familia");
            lblMensaje.setForeground(UIThemeManager.COLOR_TEXTO);
        } catch (Exception e) {
            System.err.println("Error al limpiar formulario: " + e.getMessage());
        }
    }
}
