package controlador;

import modelo.Profesional;
import modelo.ProfesionalDAO;
import vista.FrmProfesional;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

public class ControladorProfesional implements ActionListener {
    
    private FrmProfesional vista;
    private ProfesionalDAO profesionalDAO;
    
    public ControladorProfesional(FrmProfesional vista) {
        this.vista = vista;
        this.profesionalDAO = new ProfesionalDAO();
        
        // Configurar eventos
        this.vista.btnGuardar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);
        this.vista.btnBuscar.addActionListener(this);
        this.vista.btnGenerarReporte.addActionListener(this);
        
        // Cargar datos iniciales
        cargarProfesionales();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnGuardar) {
            guardarProfesional();
        } else if (e.getSource() == vista.btnModificar) {
            modificarProfesional();
        } else if (e.getSource() == vista.btnEliminar) {
            eliminarProfesional();
        } else if (e.getSource() == vista.btnLimpiar) {
            limpiarFormulario();
        } else if (e.getSource() == vista.btnBuscar) {
            buscarProfesional();
        } else if (e.getSource() == vista.btnGenerarReporte) {
            generarReporte();
        }
    }
    
    public void guardarProfesional() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            // Verificar si el profesional ya existe
            Profesional profesionalExistente = profesionalDAO.buscarPorId(vista.getCedula());
            if (profesionalExistente != null) {
                JOptionPane.showMessageDialog(vista, "El profesional ya existe en el sistema", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Crear nuevo profesional
            Profesional nuevoProfesional = new Profesional(
                vista.getNombres(),
                vista.getApellidos(),
                vista.getCedula(),
                vista.getEspecialidad(), // profesion
                vista.getEspecialidad(), // especialidad
                vista.getComunidad(),    // comunidad
                vista.getTipoProfesional() // tipo
            );
            
            // Establecer campos adicionales
            nuevoProfesional.setTelefono(vista.getTelefono());
            nuevoProfesional.setCorreo(vista.getCorreo());
            nuevoProfesional.setExperiencia(vista.getExperiencia());
            nuevoProfesional.setObservaciones(vista.getObservaciones());
            nuevoProfesional.setNivelEducativo(vista.getNivelEducativo());
            nuevoProfesional.setEstado(vista.getEstado());
            
            // Insertar en base de datos
            profesionalDAO.insertar(nuevoProfesional);
            
            JOptionPane.showMessageDialog(vista, "Profesional guardado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarFormulario();
            cargarProfesionales();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al guardar profesional: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void modificarProfesional() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            String cedula = vista.getCedula();
            Profesional profesionalExistente = profesionalDAO.buscarPorId(cedula);
            if (profesionalExistente == null) {
                JOptionPane.showMessageDialog(vista, "Profesional no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Actualizar datos del profesional
            profesionalExistente.setNombres(vista.getNombres());
            profesionalExistente.setApellidos(vista.getApellidos());
            profesionalExistente.setEspecialidad(vista.getEspecialidad());
            profesionalExistente.setComunidad(vista.getComunidad());
            profesionalExistente.setTipo(vista.getTipoProfesional());
            profesionalExistente.setTelefono(vista.getTelefono());
            profesionalExistente.setCorreo(vista.getCorreo());
            profesionalExistente.setExperiencia(vista.getExperiencia());
            profesionalExistente.setObservaciones(vista.getObservaciones());
            profesionalExistente.setNivelEducativo(vista.getNivelEducativo());
            profesionalExistente.setEstado(vista.getEstado());
            
            // Actualizar en base de datos
            profesionalDAO.actualizar(profesionalExistente);
            
            JOptionPane.showMessageDialog(vista, "Profesional modificado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarFormulario();
            cargarProfesionales();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al modificar profesional: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void eliminarProfesional() {
        try {
            String cedula = vista.getCedula();
            if (cedula.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Seleccione un profesional para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int confirmacion = JOptionPane.showConfirmDialog(vista,
                "¿Está seguro de eliminar el profesional " + cedula + "?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                profesionalDAO.eliminar(cedula);
                
                JOptionPane.showMessageDialog(vista, "Profesional eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
                limpiarFormulario();
                cargarProfesionales();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar profesional: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarFormulario() {
        vista.limpiarFormulario();
    }
    
    public void buscarProfesional() {
        try {
            String cedula = vista.getCedula();
            if (cedula.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingrese una cédula para buscar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Profesional profesional = profesionalDAO.buscarPorId(cedula);
            if (profesional != null) {
                cargarProfesionalEnFormulario(profesional);
                vista.mostrarMensaje("Profesional encontrado: " + profesional.getNombre());
            } else {
                JOptionPane.showMessageDialog(vista, "Profesional no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                limpiarFormulario();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al buscar profesional: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void cargarProfesionalEnFormulario(Profesional p) {
        vista.setCedula(p.getCedula());
        vista.setNombres(p.getNombres());
        vista.setApellidos(p.getApellidos());
        vista.setComunidad(p.getComunidad());
        vista.setEspecialidad(p.getEspecialidad());
        vista.setTelefono(p.getTelefono());
        vista.setEmail(p.getEmail());
        vista.setCorreo(p.getCorreo());
        vista.setExperiencia(p.getExperiencia());
        vista.setAniosExperiencia(p.getAniosExperiencia());
        vista.setObservaciones(p.getObservaciones());
        vista.setTipoProfesional(p.getTipo());
        vista.setEstado(p.getEstado());
        vista.setNivelEducativo(p.getNivelEducativo());
    }
    
    private void seleccionarEnComboBox(javax.swing.JComboBox<String> combo, String valor) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).equals(valor)) {
                combo.setSelectedIndex(i);
                break;
            }
        }
    }
    
    public void generarReporte() {
        try {
            List<Profesional> profesionales = profesionalDAO.obtenerTodos();
            if (profesionales.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "No hay profesionales para generar reporte", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String nombreArchivo = "Reporte_Profesionales_" + System.currentTimeMillis() + ".txt";
            String rutaArchivo = "reportes/" + nombreArchivo;
            
            // Crear directorio si no existe
            java.io.File directorio = new java.io.File("reportes");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }
            
            // Generar reporte simple
            generarReporteSimple(profesionales, rutaArchivo);
            
            JOptionPane.showMessageDialog(vista, "Reporte generado: " + nombreArchivo, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al generar reporte: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void cargarDatos() {
        cargarProfesionales();
    }
    
    private void cargarProfesionales() {
        try {
            List<Profesional> profesionales = profesionalDAO.obtenerTodos();
            DefaultTableModel modelo = (DefaultTableModel) vista.tblProfesionales.getModel();
            modelo.setRowCount(0);
            
            for (Profesional p : profesionales) {
                Object[] fila = {
                    p.getCedula(),
                    p.getNombres(),
                    p.getApellidos(),
                    p.getEspecialidad(),
                    p.getTipo(),
                    p.getTelefono(),
                    p.getEstado()
                };
                modelo.addRow(fila);
            }
            
            vista.mostrarMensaje("Cargados " + profesionales.size() + " profesionales");
        } catch (Exception ex) {
            vista.mostrarMensaje("Error al cargar profesionales: " + ex.getMessage());
        }
    }

    private boolean validarFormulario() {
        String cedula = vista.getCedula();
        String nombres = vista.getNombres();
        String apellidos = vista.getApellidos();
        String especialidad = vista.getEspecialidad();
        String tipoProfesional = vista.getTipoProfesional();
        String estado = vista.getEstado();
        String nivelEducativo = vista.getNivelEducativo();

        if (cedula.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "La cédula es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (nombres.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Los nombres son obligatorios", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (apellidos.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Los apellidos son obligatorios", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (especialidad.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "La especialidad es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (tipoProfesional.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El tipo de profesional es obligatorio", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (estado.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El estado es obligatorio", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (nivelEducativo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El nivel educativo es obligatorio", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void generarReporteSimple(List<Profesional> profesionales, String rutaArchivo) {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileOutputStream(rutaArchivo))) {
            writer.println("=== Reporte de Profesionales ===");
            writer.println("Fecha: " + new java.util.Date());
            writer.println("---------------------------------");
            writer.println();

            for (Profesional p : profesionales) {
                writer.println("Cédula: " + p.getCedula());
                writer.println("Nombres: " + p.getNombres());
                writer.println("Apellidos: " + p.getApellidos());
                writer.println("Especialidad: " + p.getEspecialidad());
                writer.println("Tipo: " + p.getTipo());
                writer.println("Telefono: " + p.getTelefono());
                writer.println("Correo: " + p.getCorreo());
                writer.println("Experiencia: " + p.getExperiencia());
                writer.println("Observaciones: " + p.getObservaciones());
                writer.println("Estado: " + p.getEstado());
                writer.println("Nivel Educativo: " + p.getNivelEducativo());
                writer.println("---------------------------------");
                writer.println();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al generar reporte simple: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
