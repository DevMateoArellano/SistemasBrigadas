package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import modelo.Profesional;
import controlador.ControladorProfesional;
import utilidades.UIThemeManager;

public class FrmProfesional extends JFrame {
    
    // ========================================
    // COMPONENTES DE LA INTERFAZ
    // ========================================
    public JTextField txtCedula, txtNombres, txtApellidos, txtTelefono, txtEmail;
    public JTextArea txtEspecialidad, txtObservaciones;
    public JComboBox<String> cmbGenero, cmbTipoProfesional, cmbEstado;
    public JButton btnGuardar, btnModificar, btnEliminar, btnBuscar, btnGenerarReporte, btnLimpiar, btnVolverMenu;
    public JTable tblProfesionales;
    public JLabel lblMensaje;
    
    // ========================================
    // CONTROLADOR
    // ========================================
    private ControladorProfesional controlador;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    public FrmProfesional() {
        try {
            configurarEstilosGlobales();
            configurarVentana();
            crearComponentes();
            configurarLayout();
            configurarEventos();
            inicializarControlador();
            setLocationRelativeTo(null);
            
            System.out.println("Formulario de profesionales inicializado correctamente");
            
        } catch (Exception e) {
            System.err.println("Error al inicializar formulario de profesionales: " + e.getMessage());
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
        setTitle("Gestión de Profesionales - Sistema de Brigadas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    // ========================================
    // CREACIÓN DE COMPONENTES
    // ========================================
    private void crearComponentes() {
        try {
            System.out.println("Creando componentes del formulario de profesionales...");
            
            // Campos de texto usando UIThemeManager
            txtCedula = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese la cédula de identidad");
            txtNombres = UIThemeManager.crearCampoTextoMaterial(20, "Ingrese los nombres");
            txtApellidos = UIThemeManager.crearCampoTextoMaterial(20, "Ingrese los apellidos");
            txtTelefono = UIThemeManager.crearCampoTextoMaterial(15, "Ingrese el teléfono");
            txtEmail = UIThemeManager.crearCampoTextoMaterial(25, "Ingrese el email");
            
            // Áreas de texto
            txtEspecialidad = crearAreaTexto(2, 25, "Ingrese la especialidad");
            txtObservaciones = crearAreaTexto(3, 25, "Ingrese observaciones adicionales");
            
            // Combo boxes usando UIThemeManager
            cmbGenero = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione género", "Masculino", "Femenino", "Otro"});
            cmbTipoProfesional = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione tipo", "Médico", "Enfermero", "Técnico", "Otro"});
            cmbEstado = UIThemeManager.crearComboBoxMaterial(new String[]{"Seleccione estado", "Activo", "Inactivo", "Vacaciones", "Licencia"});
            
            // Botones usando UIThemeManager
            btnGuardar = UIThemeManager.crearBotonRedondeado("Guardar", "guardar");
            btnModificar = UIThemeManager.crearBotonRedondeado("Modificar", "modificar");
            btnEliminar = UIThemeManager.crearBotonRedondeado("Eliminar", "eliminar");
            btnBuscar = UIThemeManager.crearBotonRedondeado("Buscar", "buscar");
            btnGenerarReporte = UIThemeManager.crearBotonRedondeado("Reporte", "reporte");
            btnLimpiar = UIThemeManager.crearBotonRedondeado("Limpiar", "limpiar");
            btnVolverMenu = UIThemeManager.crearBotonRedondeado("Volver al Menú", "default");
            
            // Tabla
            tblProfesionales = new JTable();
            configurarTabla();
            
            // Mensaje
            lblMensaje = crearLabel("Complete los campos para registrar un nuevo profesional", 12, Font.PLAIN);
            lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
            
            System.out.println("Componentes del formulario de profesionales creados exitosamente");
            
        } catch (Exception e) {
            System.err.println("Error al crear componentes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear componentes del formulario de profesionales", e);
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
            throw new RuntimeException("Error al configurar layout del formulario de profesionales", e);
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
        JLabel lblTitulo = crearLabel("FORMULARIO DE PROFESIONALES", 18, Font.BOLD, new Color(30, 136, 229));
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
        
        // Primera fila - Cédula
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(crearLabel("Cédula:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtCedula, gbc);
        
        // Segunda fila - Nombres
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Nombres:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtNombres, gbc);
        
        // Tercera fila - Apellidos
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Apellidos:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtApellidos, gbc);
        
        // Cuarta fila - Género
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Género:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbGenero, gbc);
        
        // Quinta fila - Tipo Profesional
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Tipo Profesional:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbTipoProfesional, gbc);
        
        // Sexta fila - Teléfono
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(crearLabel("Teléfono:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtTelefono, gbc);
        
        // Séptima fila - Email
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(crearLabel("Email:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(txtEmail, gbc);
        
        // Octava fila - Estado
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(crearLabel("Estado:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(cmbEstado, gbc);
        
        // Novena fila - Especialidad
        gbc.gridx = 0; gbc.gridy = 8;
        panel.add(crearLabel("Especialidad:", 12, Font.BOLD, Color.BLACK), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(txtEspecialidad), gbc);
        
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
        JLabel lblTabla = crearLabel("LISTA DE PROFESIONALES REGISTRADOS", 18, Font.BOLD, new Color(30, 136, 229));
        lblTabla.setHorizontalAlignment(SwingConstants.CENTER);
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        panel.add(lblTabla, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblProfesionales), BorderLayout.CENTER);
        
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
        String[] columnas = {"Cédula", "Nombres", "Apellidos", "Género", "Tipo Profesional", "Teléfono", "Email", "Estado", "Especialidad", "Observaciones"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tblProfesionales.setModel(modelo);
        tblProfesionales.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblProfesionales.setRowHeight(30);
        tblProfesionales.setGridColor(new Color(200, 200, 200));
        tblProfesionales.setSelectionBackground(new Color(100, 150, 200));
        tblProfesionales.setSelectionForeground(Color.WHITE);
        
        // Header styling - Aplicar estilos consistentes
        JTableHeader header = tblProfesionales.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(200, 200, 200));
        header.setForeground(Color.BLACK);
        header.setOpaque(true);
        header.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150)));
        
        // Alternating row colors para mejor legibilidad
        tblProfesionales.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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
            txtCedula.addActionListener(e -> txtNombres.requestFocus());
            txtNombres.addActionListener(e -> txtApellidos.requestFocus());
            txtApellidos.addActionListener(e -> cmbGenero.requestFocus());
            cmbGenero.addActionListener(e -> cmbTipoProfesional.requestFocus());
            cmbTipoProfesional.addActionListener(e -> txtTelefono.requestFocus());
            txtTelefono.addActionListener(e -> txtEmail.requestFocus());
            txtEmail.addActionListener(e -> cmbEstado.requestFocus());
            cmbEstado.addActionListener(e -> txtEspecialidad.requestFocus());
            // JTextArea no tiene addActionListener, usar FocusListener
            txtEspecialidad.addFocusListener(new FocusAdapter() {
                public void focusLost(FocusEvent e) {
                    txtObservaciones.requestFocus();
                }
            });
            
            // Selección en tabla
            tblProfesionales.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    cargarProfesionalSeleccionado();
                }
            });
            
            System.out.println("Eventos del formulario de profesionales configurados correctamente");
            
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
            controlador = new ControladorProfesional(this);
            if (controlador != null) {
                btnGuardar.addActionListener(e -> controlador.guardarProfesional());
                btnModificar.addActionListener(e -> controlador.modificarProfesional());
                btnEliminar.addActionListener(e -> controlador.eliminarProfesional());
                btnBuscar.addActionListener(e -> controlador.buscarProfesional());
                btnGenerarReporte.addActionListener(e -> controlador.generarReporte());
                lblMensaje.setText("Controlador y eventos configurados correctamente");
            } else {
                lblMensaje.setText("Error: Controlador no inicializado");
            }
            
            System.out.println("Controlador de profesionales inicializado correctamente");
            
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
        txtCedula.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtEspecialidad.setText("");
        txtObservaciones.setText("");
        cmbGenero.setSelectedIndex(0);
        cmbTipoProfesional.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        lblMensaje.setText("Formulario limpiado");
        
        // Limpiar selección de tabla
        tblProfesionales.clearSelection();
    }
    
    private void buscarProfesional() {
        String cedula = txtCedula.getText().trim();
        if (!cedula.isEmpty()) {
            lblMensaje.setText("Buscando profesional con cédula: " + cedula);
            // El controlador se encarga de la búsqueda
        } else {
            // Si no hay cédula, cargar todos los profesionales
            if (controlador != null) {
                controlador.cargarDatos();
            }
        }
    }
    
    private void cargarProfesionalSeleccionado() {
        int fila = tblProfesionales.getSelectedRow();
        if (fila >= 0) {
            // Aquí se cargarían los datos del profesional seleccionado en el formulario
            lblMensaje.setText("Profesional seleccionado de la tabla");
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
    public String getCedula() { return txtCedula.getText().trim(); }
    public String getNombres() { return txtNombres.getText().trim(); }
    public String getApellidos() { return txtApellidos.getText().trim(); }
    public String getTelefono() { return txtTelefono.getText().trim(); }
    public String getEmail() { return txtTelefono.getText().trim(); }
    public String getEspecialidad() { return txtEspecialidad.getText().trim(); }
    public String getObservaciones() { return txtObservaciones.getText().trim(); }
    public String getGenero() { return (String) cmbGenero.getSelectedItem(); }
    public String getTipoProfesional() { return (String) cmbTipoProfesional.getSelectedItem(); }
    public String getEstado() { return (String) cmbEstado.getSelectedItem(); }
    
    // Métodos adicionales requeridos por el controlador
    public String getComunidad() { return ""; } // No implementado en esta vista
    public String getCorreo() { return txtTelefono.getText().trim(); } // Usar teléfono como correo
    public String getExperiencia() { return ""; } // No implementado en esta vista
    public int getAniosExperiencia() { return 0; } // No implementado en esta vista
    public String getNivelEducativo() { return ""; } // No implementado en esta vista
    
    // ========================================
    // MÉTODOS SETTER PARA EL CONTROLADOR
    // ========================================
    public void setCedula(String cedula) { txtCedula.setText(cedula != null ? cedula : ""); }
    public void setNombres(String nombres) { txtNombres.setText(nombres != null ? nombres : ""); }
    public void setApellidos(String apellidos) { txtApellidos.setText(apellidos != null ? apellidos : ""); }
    public void setTelefono(String telefono) { txtTelefono.setText(telefono != null ? telefono : ""); }
    public void setEmail(String email) { txtTelefono.setText(email != null ? email : ""); }
    public void setEspecialidad(String especialidad) { txtEspecialidad.setText(especialidad != null ? especialidad : ""); }
    public void setObservaciones(String observaciones) { txtObservaciones.setText(observaciones != null ? observaciones : ""); }
    public void setComunidad(String comunidad) { /* No implementado en esta vista */ }
    public void setCorreo(String correo) { txtTelefono.setText(correo != null ? correo : ""); }
    public void setExperiencia(String experiencia) { /* No implementado en esta vista */ }
    public void setAniosExperiencia(int anios) { /* No implementado en esta vista */ }
    public void setTipoProfesional(String tipo) { 
        if (tipo != null && !tipo.isEmpty()) {
            for (int i = 0; i < cmbTipoProfesional.getItemCount(); i++) {
                if (cmbTipoProfesional.getItemAt(i).equals(tipo)) {
                    cmbTipoProfesional.setSelectedIndex(i);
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
    public void setNivelEducativo(String nivel) { /* No implementado en esta vista */ }
    
    // ========================================
    // MÉTODOS PARA ACTUALIZAR LA VISTA
    // ========================================
    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    
    public void cargarProfesionales(List<Profesional> profesionales) {
        try {
            DefaultTableModel modelo = (DefaultTableModel) tblProfesionales.getModel();
            modelo.setRowCount(0);
            
            if (profesionales != null && !profesionales.isEmpty()) {
                for (Profesional profesional : profesionales) {
                    Object[] fila = {
                        profesional.getCedula(),
                        profesional.getNombres(),
                        profesional.getApellidos(),
                        "", // Género no disponible en el modelo
                        profesional.getTipo(), // Usar getTipo() en lugar de getTipoProfesional()
                        profesional.getTelefono(),
                        profesional.getEmail(),
                        profesional.getEstado(),
                        profesional.getEspecialidad(),
                        profesional.getObservaciones()
                    };
                    modelo.addRow(fila);
                }
                lblMensaje.setText("Datos cargados: " + profesionales.size() + " profesionales");
            } else {
                lblMensaje.setText("No hay profesionales registrados");
            }
        } catch (Exception e) {
            System.err.println("Error al cargar profesionales en la tabla: " + e.getMessage());
            lblMensaje.setText("Error al cargar datos");
        }
    }
}
