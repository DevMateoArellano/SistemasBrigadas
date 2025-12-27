package controlador;

import vista.FrmComunidad;
import modelo.Comunidad;
import modelo.ComunidadDAO;
import utilidades.NotificadorUI;
import utilidades.LoggerAuditoria;
import utilidades.GeneradorReporteSimple;
import utilidades.GeneradorReportePDF;
import java.util.List;
import java.util.ArrayList;

public class ControladorComunidad {
    
    private FrmComunidad vista;
    private ComunidadDAO comunidadDAO;
    
    public ControladorComunidad(FrmComunidad vista) {
        this.vista = vista;
        this.comunidadDAO = new ComunidadDAO();
        configurarEventos();
        // Cargar datos automáticamente al inicializar
        cargarComunidades();
    }
    
    private void configurarEventos() {
        // Validar que los botones existan antes de configurar eventos
        if (vista.btnGuardar != null) {
            vista.btnGuardar.addActionListener(e -> guardarComunidad());
        }
        if (vista.btnModificar != null) {
            vista.btnModificar.addActionListener(e -> modificarComunidad());
        }
        if (vista.btnEliminar != null) {
            vista.btnEliminar.addActionListener(e -> eliminarComunidad());
        }
        if (vista.btnBuscar != null) {
            vista.btnBuscar.addActionListener(e -> buscarComunidad());
        }
        if (vista.btnGenerarReporte != null) {
            vista.btnGenerarReporte.addActionListener(e -> generarReporte());
        }
    }
    
    public void guardarComunidad() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            // Verificar si la comunidad ya existe
            Comunidad comunidadExistente = comunidadDAO.buscarPorId(vista.getCodigo());
            if (comunidadExistente != null) {
                NotificadorUI.mostrarError(vista, "La comunidad ya existe en el sistema");
                return;
            }
            
            // Crear nueva comunidad
            Comunidad nuevaComunidad = new Comunidad();
            nuevaComunidad.setCodigo(vista.getCodigo());
            nuevaComunidad.setNombre(vista.getNombre());
            nuevaComunidad.setDireccion(vista.getDireccion());
            nuevaComunidad.setTelefono(vista.getTelefono());
            nuevaComunidad.setPoblacionAproximada(vista.getPoblacion());
            nuevaComunidad.setTipoComunidad(vista.getTipoComunidad());
            nuevaComunidad.setEstado(vista.getEstado());
            
            // Insertar en base de datos
            comunidadDAO.insertar(nuevaComunidad);
            
            NotificadorUI.mostrarExito(vista, "Comunidad guardada exitosamente");
            LoggerAuditoria.crearEntidad("Sistema", "Comunidad", vista.getCodigo());
            
            limpiarFormulario();
            cargarComunidades();
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al guardar comunidad: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al guardar comunidad: " + e.getMessage());
        }
    }
    
    public void modificarComunidad() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            String codigo = vista.getCodigo();
            Comunidad comunidadExistente = comunidadDAO.buscarPorId(codigo);
            if (comunidadExistente == null) {
                NotificadorUI.mostrarError(vista, "Comunidad no encontrada");
                return;
            }
            
            // Actualizar datos de la comunidad
            comunidadExistente.setNombre(vista.getNombre());
            comunidadExistente.setDireccion(vista.getDireccion());
            comunidadExistente.setTelefono(vista.getTelefono());
            comunidadExistente.setPoblacionAproximada(vista.getPoblacion());
            comunidadExistente.setTipoComunidad(vista.getTipoComunidad());
            comunidadExistente.setEstado(vista.getEstado());
            
            // Actualizar en base de datos
            comunidadDAO.actualizar(comunidadExistente);
            
            NotificadorUI.mostrarExito(vista, "Comunidad modificada exitosamente");
            LoggerAuditoria.modificarEntidad("Sistema", "Comunidad", codigo);
            
            limpiarFormulario();
            cargarComunidades();
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al modificar comunidad: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al modificar comunidad: " + e.getMessage());
        }
    }
    
    public void eliminarComunidad() {
        try {
            String codigo = vista.getCodigo();
            if (codigo.isEmpty()) {
                NotificadorUI.mostrarError(vista, "Seleccione una comunidad para eliminar");
                return;
            }
            
            int confirmacion = javax.swing.JOptionPane.showConfirmDialog(vista,
                "¿Está seguro de eliminar la comunidad " + codigo + "?",
                "Confirmar Eliminación",
                javax.swing.JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
                comunidadDAO.eliminar(codigo);
                
                NotificadorUI.mostrarExito(vista, "Comunidad eliminada exitosamente");
                LoggerAuditoria.eliminarEntidad("Sistema", "Comunidad", codigo);
                
                limpiarFormulario();
                cargarComunidades();
            }
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al eliminar comunidad: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al eliminar comunidad: " + e.getMessage());
        }
    }
    
    public void buscarComunidad() {
        try {
            String codigo = vista.getCodigo();
            if (codigo.isEmpty()) {
                NotificadorUI.mostrarError(vista, "Ingrese un código para buscar");
                return;
            }
            
            Comunidad comunidad = comunidadDAO.buscarPorId(codigo);
            if (comunidad != null) {
                // Cargar datos en el formulario
                vista.txtCodigo.setText(comunidad.getCodigo());
                vista.txtNombre.setText(comunidad.getNombre());
                vista.txtDireccion.setText(comunidad.getDireccion());
                vista.txtTelefono.setText(comunidad.getTelefono());
                vista.spnPoblacion.setValue(comunidad.getPoblacionAproximada());
                vista.cmbTipoComunidad.setSelectedItem(comunidad.getTipoComunidad());
                vista.cmbEstado.setSelectedItem(comunidad.getEstado());
                
                vista.mostrarMensaje("Comunidad encontrada: " + comunidad.getNombre());
            } else {
                NotificadorUI.mostrarError(vista, "Comunidad no encontrada");
                limpiarFormulario();
            }
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al buscar comunidad: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al buscar comunidad: " + e.getMessage());
        }
    }
    
    public void generarReporte() {
        try {
            List<Comunidad> comunidades = comunidadDAO.obtenerTodos();
            if (comunidades.isEmpty()) {
                NotificadorUI.mostrarAdvertencia(vista, "No hay comunidades para generar reporte");
                return;
            }
            
            String nombreArchivo = "Reporte_Comunidades_" + System.currentTimeMillis() + ".txt";
            String rutaArchivo = "reportes/" + nombreArchivo;
            
            // Crear directorio si no existe
            java.io.File directorio = new java.io.File("reportes");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }
            
            // Generar reporte PDF
            GeneradorReportePDF.generarReporteComunidades(comunidades, rutaArchivo.replace(".txt", ".pdf"));
            
            NotificadorUI.mostrarExito(vista, "Reporte generado: " + nombreArchivo);
            LoggerAuditoria.registrarEvento("Sistema", "REPORTE", "Reporte de comunidades generado: " + nombreArchivo);
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al generar reporte: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al generar reporte de comunidades: " + e.getMessage());
        }
    }
    
    private void cargarComunidades() {
        try {
            System.out.println("DEBUG: Iniciando carga de comunidades...");
            List<Comunidad> comunidades = comunidadDAO.obtenerTodos();
            System.out.println("DEBUG: Comunidades obtenidas de BD: " + (comunidades != null ? comunidades.size() : "null"));
            
            if (comunidades != null) {
                for (Comunidad c : comunidades) {
                    System.out.println("DEBUG: Comunidad - Código: " + c.getCodigo() + ", Nombre: " + c.getNombre());
                }
            }
            
            vista.cargarComunidades(comunidades);
            System.out.println("DEBUG: Comunidades cargadas en la vista");
            
        } catch (Exception e) {
            System.err.println("ERROR al cargar comunidades: " + e.getMessage());
            e.printStackTrace();
            NotificadorUI.mostrarError(vista, "Error al cargar comunidades: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al cargar comunidades: " + e.getMessage());
        }
    }
    
    // Método público para cargar datos cuando se solicite
    public void cargarDatos() {
        cargarComunidades();
    }
    
    private boolean validarFormulario() {
        if (vista.getCodigo().trim().isEmpty()) {
            NotificadorUI.mostrarError(vista, "El código de la comunidad es requerido");
            return false;
        }
        if (vista.getNombre().trim().isEmpty()) {
            NotificadorUI.mostrarError(vista, "El nombre de la comunidad es requerido");
            return false;
        }
        if (vista.getDireccion().trim().isEmpty()) {
            NotificadorUI.mostrarError(vista, "La dirección es requerida");
            return false;
        }
        if (vista.getTelefono().trim().isEmpty()) {
            NotificadorUI.mostrarError(vista, "El teléfono es requerido");
            return false;
        }
        if (vista.getPoblacion() <= 0) {
            NotificadorUI.mostrarError(vista, "La población debe ser mayor a 0");
            return false;
        }
        if (vista.getTipoComunidad() == null) {
            NotificadorUI.mostrarError(vista, "El tipo de comunidad es requerido");
            return false;
        }
        if (vista.getEstado() == null) {
            NotificadorUI.mostrarError(vista, "El estado es requerido");
            return false;
        }
        return true;
    }
    
    private void limpiarFormulario() {
        vista.limpiarFormulario();
    }
}
