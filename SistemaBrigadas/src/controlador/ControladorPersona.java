package controlador;

import vista.FrmPersonaMejorado;
import modelo.Persona;
import modelo.PersonaDAO;
import utilidades.NotificadorUI;
import utilidades.LoggerAuditoria;
import utilidades.GeneradorReporteSimple;
import java.util.List;
import java.util.ArrayList;

public class ControladorPersona {
    
    private FrmPersonaMejorado vista;
    private PersonaDAO personaDAO;
    
    public ControladorPersona(FrmPersonaMejorado vista) {
        this.vista = vista;
        this.personaDAO = new PersonaDAO();
        configurarEventos();
        // No cargar personas automáticamente al inicializar el controlador
        // Solo cargar cuando se solicite explícitamente
    }
    
    private void configurarEventos() {
        // Validar que los botones existan antes de configurar eventos
        if (vista.btnGuardar != null) {
            vista.btnGuardar.addActionListener(e -> guardarPersona());
        }
        if (vista.btnModificar != null) {
            vista.btnModificar.addActionListener(e -> modificarPersona());
        }
        if (vista.btnEliminar != null) {
            vista.btnEliminar.addActionListener(e -> eliminarPersona());
        }
        if (vista.btnBuscar != null) {
            vista.btnBuscar.addActionListener(e -> buscarPersona());
        }
        if (vista.btnGenerarReporte != null) {
            vista.btnGenerarReporte.addActionListener(e -> generarReporte());
        }
    }
    
    public void guardarPersona() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            // Verificar si la persona ya existe
            Persona personaExistente = personaDAO.buscarPorId(vista.getCedula());
            if (personaExistente != null) {
                NotificadorUI.mostrarError(vista, "La persona ya existe en el sistema");
                return;
            }
            
            // Crear nueva persona
            Persona nuevaPersona = new Persona(
                vista.getCedula(),
                vista.getNombres(),
                vista.getFechaNacimiento(),
                vista.getGenero(),
                vista.getNivelInstruccion(),
                vista.getComunidad(),
                vista.getGrupoPrioritario()
            );
            
            // Insertar en base de datos
            personaDAO.insertar(nuevaPersona);
            
            NotificadorUI.mostrarExito(vista, "Persona guardada exitosamente");
            LoggerAuditoria.crearEntidad("Sistema", "Persona", vista.getCedula());
            
            limpiarFormulario();
            cargarPersonas();
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al guardar persona: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al guardar persona: " + e.getMessage());
        }
    }
    
    public void modificarPersona() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            String cedula = vista.getCedula();
            Persona personaExistente = personaDAO.buscarPorId(cedula);
            if (personaExistente == null) {
                NotificadorUI.mostrarError(vista, "Persona no encontrada");
                return;
            }
            
            // Crear nueva instancia con datos actualizados
            Persona personaActualizada = new Persona(
                cedula,
                vista.getNombres(),
                vista.getFechaNacimiento(),
                vista.getGenero(),
                vista.getNivelInstruccion(),
                vista.getComunidad(),
                vista.getGrupoPrioritario()
            );
            
            // Actualizar en base de datos
            personaDAO.actualizar(personaActualizada);
            
            NotificadorUI.mostrarExito(vista, "Persona modificada exitosamente");
            LoggerAuditoria.modificarEntidad("Sistema", "Persona", cedula);
            
            limpiarFormulario();
            cargarPersonas();
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al modificar persona: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al modificar persona: " + e.getMessage());
        }
    }
    
    public void eliminarPersona() {
        try {
            String cedula = vista.getCedula();
            if (cedula.isEmpty()) {
                NotificadorUI.mostrarError(vista, "Seleccione una persona para eliminar");
                return;
            }
            
            int confirmacion = javax.swing.JOptionPane.showConfirmDialog(vista,
                "¿Está seguro de eliminar la persona con cédula " + cedula + "?",
                "Confirmar Eliminación",
                javax.swing.JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
                personaDAO.eliminar(cedula);
                
                NotificadorUI.mostrarExito(vista, "Persona eliminada exitosamente");
                LoggerAuditoria.eliminarEntidad("Sistema", "Persona", cedula);
                
                limpiarFormulario();
                cargarPersonas();
            }
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al eliminar persona: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al eliminar persona: " + e.getMessage());
        }
    }
    
    public void buscarPersona() {
        try {
            String cedula = vista.getCedula();
            if (cedula.isEmpty()) {
                NotificadorUI.mostrarError(vista, "Ingrese una cédula para buscar");
                return;
            }
            
            Persona persona = personaDAO.buscarPorId(cedula);
            if (persona != null) {
                // Cargar datos en el formulario
                vista.txtNombres.setText(persona.getNombres());
                vista.txtFechaNacimiento.setText(persona.getFechaNacimiento());
                
                // Seleccionar género
                for (int i = 0; i < vista.cmbGenero.getItemCount(); i++) {
                    if (vista.cmbGenero.getItemAt(i).equals(persona.getGenero())) {
                        vista.cmbGenero.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Seleccionar nivel de instrucción
                for (int i = 0; i < vista.cmbNivelInstruccion.getItemCount(); i++) {
                    if (vista.cmbNivelInstruccion.getItemAt(i).equals(persona.getNivelInstruccion())) {
                        vista.cmbNivelInstruccion.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Seleccionar comunidad
                for (int i = 0; i < vista.cmbComunidad.getItemCount(); i++) {
                    if (vista.cmbComunidad.getItemAt(i).equals(persona.getComunidad())) {
                        vista.cmbComunidad.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Seleccionar grupo prioritario
                for (int i = 0; i < vista.cmbGrupoPrioritario.getItemCount(); i++) {
                    if (vista.cmbGrupoPrioritario.getItemAt(i).equals(persona.getGrupoPrioritario())) {
                        vista.cmbGrupoPrioritario.setSelectedIndex(i);
                        break;
                    }
                }
                
                vista.mostrarMensaje("Persona encontrada: " + persona.getNombres());
            } else {
                NotificadorUI.mostrarError(vista, "Persona no encontrada");
                limpiarFormulario();
            }
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al buscar persona: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al buscar persona: " + e.getMessage());
        }
    }
    
    public void generarReporte() {
        try {
            List<Persona> personas = personaDAO.obtenerTodos();
            if (personas.isEmpty()) {
                NotificadorUI.mostrarAdvertencia(vista, "No hay personas para generar reporte");
                return;
            }
            
            String nombreArchivo = "Reporte_Personas_" + System.currentTimeMillis() + ".txt";
            String rutaArchivo = "reportes/" + nombreArchivo;
            
            // Crear directorio si no existe
            java.io.File directorio = new java.io.File("reportes");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }
            
            // Generar reporte simple
            GeneradorReporteSimple.generarReportePersonas(personas, rutaArchivo);
            
            NotificadorUI.mostrarExito(vista, "Reporte generado: " + nombreArchivo);
            LoggerAuditoria.registrarEvento("Sistema", "REPORTE", "Reporte de personas generado: " + nombreArchivo);
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al generar reporte: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al generar reporte de personas: " + e.getMessage());
        }
    }
    
    private void cargarPersonas() {
        try {
            List<Persona> personas = personaDAO.obtenerTodos();
            vista.cargarPersonas(personas);
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al cargar personas: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Sistema", "ERROR", "Error al cargar personas: " + e.getMessage());
        }
    }
    
    // Método público para cargar datos cuando se solicite
    public void cargarDatos() {
        cargarPersonas();
    }
    
    private boolean validarFormulario() {
        if (vista.getCedula().trim().isEmpty()) {
            NotificadorUI.mostrarError(vista, "La cédula es requerida");
            return false;
        }
        if (vista.getNombres().trim().isEmpty()) {
            NotificadorUI.mostrarError(vista, "Los nombres son requeridos");
            return false;
        }
        if (vista.getFechaNacimiento().trim().isEmpty()) {
            NotificadorUI.mostrarError(vista, "La fecha de nacimiento es requerida");
            return false;
        }
        if (vista.getGenero() == null) {
            NotificadorUI.mostrarError(vista, "El género es requerido");
            return false;
        }
        if (vista.getNivelInstruccion() == null) {
            NotificadorUI.mostrarError(vista, "El nivel de instrucción es requerido");
            return false;
        }
        if (vista.getComunidad() == null) {
            NotificadorUI.mostrarError(vista, "La comunidad es requerida");
            return false;
        }
        if (vista.getGrupoPrioritario() == null) {
            NotificadorUI.mostrarError(vista, "El grupo prioritario es requerido");
            return false;
        }
        return true;
    }
    
    private void limpiarFormulario() {
        vista.limpiarFormulario();
    }
}
