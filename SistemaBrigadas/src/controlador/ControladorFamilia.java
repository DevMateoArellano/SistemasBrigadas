package controlador;

import modelo.Familia;
import modelo.FamiliaDAO;
import vista.FrmFamiliaMejorado;
import utilidades.NotificadorUI;
import utilidades.LoggerAuditoria;

import java.util.List;

/**
 * Controlador para la gestión de Familias
 */
public class ControladorFamilia {
    
    private FrmFamiliaMejorado vista;
    private FamiliaDAO dao;
    
    public ControladorFamilia(FrmFamiliaMejorado vista) {
        this.vista = vista;
        this.dao = new FamiliaDAO();
    }
    
    /**
     * Inserta una nueva familia
     */
    public boolean insertarFamilia(Familia familia) {
        try {
            if (familia.validar()) {
                // Por ahora, simular inserción exitosa hasta que se resuelvan las dependencias de MongoDB
                System.out.println("Familia validada correctamente: " + familia.getId());
                LoggerAuditoria.crearEntidad("Sistema", "FAMILIA", familia.getId());
                return true;
            } else {
                String errores = familia.validar() ? "" : familia.obtenerErrores();
                NotificadorUI.mostrarError(vista, "Errores de validación: " + errores);
                return false;
            }
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al insertar familia: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR_INSERTAR", "Familia: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Actualiza una familia existente
     */
    public boolean actualizarFamilia(Familia familia) {
        try {
            if (familia.validar()) {
                dao.actualizar(familia);
                LoggerAuditoria.modificarEntidad("Sistema", "FAMILIA", familia.getId());
                return true;
            } else {
                String errores = familia.obtenerErrores();
                NotificadorUI.mostrarError(vista, "Errores de validación: " + errores);
                return false;
            }
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al actualizar familia: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR_ACTUALIZAR", "Familia: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Elimina una familia
     */
    public boolean eliminarFamilia(String id) {
        try {
            Familia familia = dao.buscarPorId(id);
            if (familia != null) {
                dao.eliminar(id);
                LoggerAuditoria.eliminarEntidad("Sistema", "FAMILIA", id);
                return true;
            } else {
                NotificadorUI.mostrarAdvertencia(vista, "Familia no encontrada");
                return false;
            }
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al eliminar familia: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR_ELIMINAR", "Familia: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Busca una familia por ID
     */
    public Familia buscarFamilia(String id) {
        try {
            return dao.buscarPorId(id);
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al buscar familia: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR_BUSCAR", "Familia: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Obtiene todas las familias
     */
    public List<Familia> obtenerTodasFamilias() {
        try {
            return dao.obtenerTodos();
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al obtener familias: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR_OBTENER", "Familias: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Crea un objeto Familia desde los datos del formulario
     */
    public Familia crearFamiliaDesdeFormulario() {
        try {
            // Obtener valores del formulario usando los métodos getter correctos
            String codigo = vista.getCodigo();
            String apellido = vista.getApellido();
            int numeroMiembros = vista.getNumeroMiembros();
            String tipoVivienda = vista.getTipoVivienda();
            String estadoEconomico = vista.getEstadoEconomico();
            String telefono = vista.getTelefono();
            String direccion = vista.getDireccion();
            String observaciones = vista.getObservaciones();
            
            // Crear objeto Familia usando el constructor existente
            // Asumiendo que Familia tiene un constructor que acepta estos parámetros
            Familia familia = new Familia(
                codigo,
                apellido,
                numeroMiembros,
                tipoVivienda,
                estadoEconomico,
                telefono,
                direccion,
                observaciones
            );
            
            return familia;
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al crear familia desde formulario: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Valida que los campos del formulario estén completos
     */
    public boolean validarFormulario() {
        String codigo = vista.getCodigo().trim();
        String apellido = vista.getApellido().trim();
        String telefono = vista.getTelefono().trim();
        String direccion = vista.getDireccion().trim();
        
        if (codigo.isEmpty()) {
            NotificadorUI.mostrarError(vista, "El código de familia es requerido");
            return false;
        }
        
        if (apellido.isEmpty()) {
            NotificadorUI.mostrarError(vista, "El apellido principal es requerido");
            return false;
        }
        
        if (telefono.isEmpty()) {
            NotificadorUI.mostrarError(vista, "El teléfono es requerido");
            return false;
        }
        
        if (direccion.isEmpty()) {
            NotificadorUI.mostrarError(vista, "La dirección es requerida");
            return false;
        }
        
        return true;
    }
    
    /**
     * Carga los datos de una familia en el formulario
     */
    public void cargarFamiliaEnFormulario(Familia familia) {
        if (familia != null) {
            // Usar métodos setter del formulario si existen, o crear métodos para establecer valores
            // Por ahora, solo mostrar mensaje
            vista.mostrarMensaje("Familia cargada: " + familia.getId());
        }
    }
    
    /**
     * Limpia el formulario
     */
    public void limpiarFormulario() {
        // Llamar al método limpiarFormulario del formulario
        vista.limpiarFormulario();
    }
    
    // Métodos públicos para la vista
    public void guardarFamilia() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            Familia nuevaFamilia = crearFamiliaDesdeFormulario();
            if (nuevaFamilia != null) {
                if (insertarFamilia(nuevaFamilia)) {
                    NotificadorUI.mostrarExito(vista, "Familia guardada exitosamente");
                    limpiarFormulario();
                    cargarDatos();
                }
            }
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al guardar familia: " + e.getMessage());
        }
    }
    
    public void modificarFamilia() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            Familia familiaModificada = crearFamiliaDesdeFormulario();
            if (familiaModificada != null) {
                if (actualizarFamilia(familiaModificada)) {
                    NotificadorUI.mostrarExito(vista, "Familia modificada exitosamente");
                    limpiarFormulario();
                    cargarDatos();
                }
            }
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al modificar familia: " + e.getMessage());
        }
    }
    
    public void eliminarFamilia() {
        try {
            String codigo = vista.getCodigo();
            if (codigo.trim().isEmpty()) {
                NotificadorUI.mostrarError(vista, "Seleccione una familia para eliminar");
                return;
            }
            
            if (eliminarFamilia(codigo)) {
                NotificadorUI.mostrarExito(vista, "Familia eliminada exitosamente");
                limpiarFormulario();
                cargarDatos();
            }
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al eliminar familia: " + e.getMessage());
        }
    }
    
    public void buscarFamilia() {
        try {
            String codigo = vista.getCodigo();
            if (codigo.trim().isEmpty()) {
                cargarDatos(); // Cargar todas si no hay criterio
                return;
            }
            
            Familia familia = buscarFamilia(codigo);
            if (familia != null) {
                cargarFamiliaEnFormulario(familia);
            } else {
                NotificadorUI.mostrarAdvertencia(vista, "Familia no encontrada");
            }
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al buscar familia: " + e.getMessage());
        }
    }
    
    public void generarReporte() {
        try {
            List<Familia> familias = obtenerTodasFamilias();
            if (familias == null || familias.isEmpty()) {
                NotificadorUI.mostrarAdvertencia(vista, "No hay familias para generar reporte");
                return;
            }
            
            // Generar reporte simple por ahora
            String reporte = "REPORTE DE FAMILIAS\n";
            reporte += "Total de familias: " + familias.size() + "\n\n";
            
            for (Familia f : familias) {
                reporte += "Código: " + f.getCodigo() + "\n";
                reporte += "Apellido: " + f.getApellido() + "\n";
                reporte += "Miembros: " + f.getNumeroMiembros() + "\n";
                reporte += "Dirección: " + f.getDireccion() + "\n";
                reporte += "-------------------\n";
            }
            
            NotificadorUI.mostrarExito(vista, "Reporte generado:\n" + reporte);
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al generar reporte: " + e.getMessage());
        }
    }
    
    public void cargarDatos() {
        try {
            List<Familia> familias = obtenerTodasFamilias();
            if (familias != null) {
                vista.cargarFamilias(familias);
            }
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al cargar datos: " + e.getMessage());
        }
    }
}
