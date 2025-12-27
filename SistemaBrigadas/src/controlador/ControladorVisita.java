package controlador;

import modelo.Visita;
import modelo.VisitaDAO;
import vista.FrmVisita;
import utilidades.NotificadorUI;
import utilidades.LoggerAuditoria;
import utilidades.GeneradorReporteSimple;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;

public class ControladorVisita {
    
    private FrmVisita vista;
    private VisitaDAO dao;
    
    public ControladorVisita(FrmVisita vista, VisitaDAO dao) {
        this.vista = vista;
        this.dao = dao;
        configurarEventos();
        cargarVisitas();
    }
    
    private void configurarEventos() {
        vista.btnGuardar.addActionListener(e -> guardarVisita());
        vista.btnModificar.addActionListener(e -> modificarVisita());
        vista.btnEliminar.addActionListener(e -> eliminarVisita());
        vista.btnBuscar.addActionListener(e -> buscarVisita());
        vista.btnGenerarReporte.addActionListener(e -> generarReporte());
    }
    
    public void guardarVisita() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            // Verificar si la visita ya existe
            Visita visitaExistente = dao.buscarPorId(vista.getCodigo());
            if (visitaExistente != null) {
                JOptionPane.showMessageDialog(vista, "La visita ya existe en el sistema", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Crear nueva visita
            List<String> profesionales = new ArrayList<>();
            profesionales.add(vista.getCedulaProfesional());
            
            Visita nuevaVisita = new Visita(
                vista.getId(),
                vista.getCedulaPaciente(),
                new java.util.Date(), // fecha actual
                vista.getTipoVisita(),
                profesionales,
                vista.getObservaciones()
            );
            
            // Insertar en base de datos
            dao.insertar(nuevaVisita);
            
            JOptionPane.showMessageDialog(vista, "Visita guardada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarFormulario();
            cargarVisitas();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al guardar visita: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void modificarVisita() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            String id = vista.getCodigo();
            Visita visitaExistente = dao.buscarPorId(id);
            if (visitaExistente == null) {
                JOptionPane.showMessageDialog(vista, "Visita no encontrada", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Actualizar datos de la visita
            visitaExistente.setIdComunidad(vista.getCedulaPaciente());
            visitaExistente.setFechaVisita(new java.util.Date()); // fecha actual
            visitaExistente.setTipoVisita(vista.getTipoVisita());
            visitaExistente.setObservaciones(vista.getObservaciones());
            
            // Actualizar en base de datos
            dao.actualizar(visitaExistente);
            
            JOptionPane.showMessageDialog(vista, "Visita modificada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarFormulario();
            cargarVisitas();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al modificar visita: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void eliminarVisita() {
        try {
            String id = vista.getCodigo();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Seleccione una visita para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int confirmacion = JOptionPane.showConfirmDialog(vista,
                "¿Está seguro de eliminar la visita " + id + "?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                dao.eliminar(id);
                
                JOptionPane.showMessageDialog(vista, "Visita eliminada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
                limpiarFormulario();
                cargarVisitas();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar visita: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void buscarVisita() {
        try {
            String id = vista.getCodigo();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingrese un ID para buscar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Visita visita = dao.buscarPorId(id);
            if (visita != null) {
                cargarVisitaEnFormulario(visita);
                vista.mostrarMensaje("Visita encontrada: " + visita.getId());
            } else {
                JOptionPane.showMessageDialog(vista, "Visita no encontrada", "Error", JOptionPane.ERROR_MESSAGE);
                limpiarFormulario();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al buscar visita: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void generarReporte() {
        try {
            List<Visita> visitas = dao.obtenerTodos();
            if (visitas.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "No hay visitas para generar reporte", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String nombreArchivo = "Reporte_Visitas_" + System.currentTimeMillis() + ".txt";
            String rutaArchivo = "reportes/" + nombreArchivo;
            
            // Crear directorio si no existe
            java.io.File directorio = new java.io.File("reportes");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }
            
            // Generar reporte simple
            GeneradorReporteSimple.generarReporteVisitas(visitas, rutaArchivo);
            
            JOptionPane.showMessageDialog(vista, "Reporte generado: " + nombreArchivo, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al generar reporte: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void cargarVisitas() {
        try {
            List<Visita> visitas = dao.obtenerTodos();
            vista.cargarVisitas(visitas);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al cargar visitas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void cargarDatos() {
        cargarVisitas();
    }
    
    private void cargarVisitaEnFormulario(Visita visita) {
        vista.setCodigo(visita.getId());
        vista.setFamilia(visita.getIdComunidad());
        vista.setProfesional(visita.getProfesional());
        vista.setObservaciones(visita.getObservaciones());
        vista.setTipoVisita(visita.getTipoVisita());
        vista.setEstado(visita.getEstado());
    }
    
    private void configurarComboBox(JComboBox<String> combo, String valor) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).equals(valor)) {
                combo.setSelectedIndex(i);
                break;
            }
        }
    }
    
    private boolean validarFormulario() {
        if (vista.getCedulaPaciente().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "La cédula del paciente es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (vista.getTipoVisita() == null || vista.getTipoVisita().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El tipo de visita es obligatorio", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (vista.getEstado() == null || vista.getEstado().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El estado es obligatorio", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
    
    private void limpiarFormulario() {
        vista.limpiarFormulario();
    }
}
