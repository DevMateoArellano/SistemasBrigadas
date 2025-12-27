package controlador;

import modelo.Rol;
import modelo.RolDAO;
import vista.FrmGestionRoles;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Controlador para la gestión de roles
 * Maneja la lógica de negocio entre la vista y el modelo
 */
public class ControladorRol {
    
    private FrmGestionRoles vista;
    private RolDAO rolDAO;
    
    /**
     * Constructor del controlador
     * @param vista La vista asociada al controlador
     */
    public ControladorRol(FrmGestionRoles vista) {
        this.vista = vista;
        this.rolDAO = new RolDAO();
        configurarEventos();
        cargarDatos(); // Cargar datos automáticamente al abrir
    }
    
    /**
     * Configura los eventos de los botones de la vista
     */
    private void configurarEventos() {
        if (vista.getBtnGuardar() != null) {
            vista.getBtnGuardar().addActionListener(e -> guardarRol());
        }
        if (vista.getBtnModificar() != null) {
            vista.getBtnModificar().addActionListener(e -> modificarRol());
        }
        if (vista.getBtnEliminar() != null) {
            vista.getBtnEliminar().addActionListener(e -> eliminarRol());
        }
        if (vista.getBtnBuscar() != null) {
            vista.getBtnBuscar().addActionListener(e -> buscarRol());
        }
        if (vista.getBtnGenerarReporte() != null) {
            vista.getBtnGenerarReporte().addActionListener(e -> generarReporte());
        }
    }
    
    /**
     * Guarda un nuevo rol en la base de datos
     */
    public void guardarRol() {
        try {
            // Validar formulario
            if (!validarFormulario()) {
                return;
            }
            
            // Crear nuevo rol
            Rol nuevoRol = new Rol();
            nuevoRol.setId(generarIdUnico());
            nuevoRol.setCodigo(vista.getCodigo());
            nuevoRol.setNombre(vista.getNombre());
            nuevoRol.setDescripcion(vista.getDescripcion());
            nuevoRol.setPermisos(vista.getPermisos());
            nuevoRol.setEstado(vista.getEstado());
            
            // Validar entidad
            if (!nuevoRol.validar()) {
                JOptionPane.showMessageDialog(vista, 
                    "Error de validación: " + nuevoRol.obtenerErrores(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Verificar si ya existe
            if (rolDAO.existe(nuevoRol.getId())) {
                JOptionPane.showMessageDialog(vista, 
                    "Ya existe un rol con ese código", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Insertar en base de datos
            rolDAO.insertar(nuevoRol);
            
            JOptionPane.showMessageDialog(vista, 
                "Rol guardado exitosamente", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            // Limpiar formulario y recargar datos
            vista.limpiarFormulario();
            cargarDatos();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, 
                "Error al guardar rol: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Modifica un rol existente en la base de datos
     */
    public void modificarRol() {
        try {
            // Validar formulario
            if (!validarFormulario()) {
                return;
            }
            
            // Obtener rol seleccionado
            String codigoSeleccionado = vista.getCodigo();
            if (codigoSeleccionado.trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, 
                    "Debe seleccionar un rol para modificar", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Buscar rol existente
            Rol rolExistente = rolDAO.buscarPorId(codigoSeleccionado);
            if (rolExistente == null) {
                JOptionPane.showMessageDialog(vista, 
                    "No se encontró el rol a modificar", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Actualizar datos
            rolExistente.setNombre(vista.getNombre());
            rolExistente.setDescripcion(vista.getDescripcion());
            rolExistente.setPermisos(vista.getPermisos());
            rolExistente.setEstado(vista.getEstado());
            
            // Validar entidad
            if (!rolExistente.validar()) {
                JOptionPane.showMessageDialog(vista, 
                    "Error de validación: " + rolExistente.obtenerErrores(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Actualizar en base de datos
            rolDAO.actualizar(rolExistente);
            
            JOptionPane.showMessageDialog(vista, 
                "Rol modificado exitosamente", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            // Limpiar formulario y recargar datos
            vista.limpiarFormulario();
            cargarDatos();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, 
                "Error al modificar rol: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Elimina un rol de la base de datos
     */
    public void eliminarRol() {
        try {
            String codigo = vista.getCodigo();
            if (codigo.trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, 
                    "Debe seleccionar un rol para eliminar", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Confirmar eliminación
            int confirmacion = JOptionPane.showConfirmDialog(vista, 
                "¿Está seguro de que desea eliminar el rol '" + codigo + "'?", 
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                rolDAO.eliminar(codigo);
                JOptionPane.showMessageDialog(vista, 
                    "Rol eliminado exitosamente", 
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
                // Limpiar formulario y recargar datos
                vista.limpiarFormulario();
                cargarDatos();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, 
                "Error al eliminar rol: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Busca roles según criterios específicos
     */
    public void buscarRol() {
        try {
            String criterio = vista.getCodigo().trim();
            
            if (criterio.isEmpty()) {
                // Si no hay criterio, cargar todos
                cargarDatos();
            } else {
                // Buscar por criterio
                List<Rol> roles = rolDAO.buscar(criterio);
                vista.cargarRoles(roles);
                
                if (roles.isEmpty()) {
                    vista.getLblMensaje().setText("No se encontraron roles con el criterio: " + criterio);
                } else {
                    vista.getLblMensaje().setText("Se encontraron " + roles.size() + " roles");
                }
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, 
                "Error al buscar roles: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Genera un reporte de todos los roles
     */
    public void generarReporte() {
        try {
            List<Rol> roles = rolDAO.obtenerTodos();
            
            if (roles.isEmpty()) {
                JOptionPane.showMessageDialog(vista, 
                    "No hay roles para generar reporte", 
                    "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            // Generar reporte PDF
            generarReportePDF(roles);
            
            JOptionPane.showMessageDialog(vista, 
                "Reporte generado exitosamente", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, 
                "Error al generar reporte: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Carga todos los roles en la tabla
     */
    public void cargarDatos() {
        try {
            List<Rol> roles = rolDAO.obtenerTodos();
            vista.cargarRoles(roles);
            
            if (roles.isEmpty()) {
                vista.getLblMensaje().setText("No hay roles registrados");
            } else {
                vista.getLblMensaje().setText("Datos cargados: " + roles.size() + " roles");
            }
            
        } catch (Exception e) {
            vista.getLblMensaje().setText("Error al cargar datos: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Valida que el formulario tenga los datos requeridos
     */
    private boolean validarFormulario() {
        if (vista.getCodigo().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, 
                "El código del rol es obligatorio", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (vista.getNombre().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, 
                "El nombre del rol es obligatorio", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (vista.getEstado().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, 
                "El estado del rol es obligatorio", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    /**
     * Genera un ID único para el rol
     */
    private String generarIdUnico() {
        return "ROL_" + System.currentTimeMillis();
    }
    
    /**
     * Genera un reporte PDF con los roles
     */
    private void generarReportePDF(List<Rol> roles) {
        try {
            // TODO: Implementar generación de PDF
            // Por ahora solo muestra en consola
            System.out.println("=== REPORTE DE ROLES ===");
            System.out.println("Fecha: " + new java.util.Date());
            System.out.println("Total de roles: " + roles.size());
            System.out.println();
            
            for (Rol rol : roles) {
                System.out.println("Código: " + rol.getCodigo());
                System.out.println("Nombre: " + rol.getNombre());
                System.out.println("Descripción: " + rol.getDescripcion());
                System.out.println("Estado: " + rol.getEstado());
                System.out.println("---");
            }
            
        } catch (Exception e) {
            System.err.println("Error al generar reporte PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
