package controlador;

import modelo.RegistroMedico;
import modelo.RegistroMedicoDAO;
import vista.FrmRegistroMedico;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

public class ControladorRegistroMedico implements ActionListener {
    
    private FrmRegistroMedico vista;
    private RegistroMedicoDAO registroDAO;
    
    public ControladorRegistroMedico(FrmRegistroMedico vista) {
        this.vista = vista;
        this.registroDAO = new RegistroMedicoDAO();
        
        // Configurar eventos
        this.vista.btnGuardar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);
        this.vista.btnBuscar.addActionListener(this);
        this.vista.btnGenerarReporte.addActionListener(this);
        
        // Cargar datos iniciales
        cargarRegistros();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnGuardar) {
            guardarRegistro();
        } else if (e.getSource() == vista.btnModificar) {
            modificarRegistro();
        } else if (e.getSource() == vista.btnEliminar) {
            eliminarRegistro();
        } else if (e.getSource() == vista.btnLimpiar) {
            limpiarFormulario();
        } else if (e.getSource() == vista.btnBuscar) {
            buscarRegistro();
        } else if (e.getSource() == vista.btnGenerarReporte) {
            generarReporte();
        }
    }
    
    public void guardarRegistro() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            // Verificar si el registro ya existe
            RegistroMedico registroExistente = registroDAO.buscarPorId(vista.getCodigo());
            if (registroExistente != null) {
                JOptionPane.showMessageDialog(vista, "El registro ya existe en el sistema", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Crear nuevo registro
            RegistroMedico nuevoRegistro = new RegistroMedico(
                vista.getCedulaPaciente(),
                "", // enfermedad - no implementado en la vista actual
                "", // diagnostico - no implementado en la vista actual
                "", // observaciones - no implementado en la vista actual
                vista.getFecha(),
                vista.getCedulaProfesional()
            );
            
            // Establecer campos adicionales
            nuevoRegistro.setPrioridad(vista.getPrioridad());
            nuevoRegistro.setEstado(vista.getEstado());
            
            // Insertar en base de datos
            registroDAO.insertar(nuevoRegistro);
            
            JOptionPane.showMessageDialog(vista, "Registro guardado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarFormulario();
            cargarRegistros();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al guardar registro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void modificarRegistro() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            String codigo = vista.getCodigo();
            RegistroMedico registroExistente = registroDAO.buscarPorId(codigo);
            if (registroExistente == null) {
                JOptionPane.showMessageDialog(vista, "Registro no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Actualizar datos del registro
            registroExistente.setCedulaPaciente(vista.getCedulaPaciente());
            registroExistente.setFecha(vista.getFecha());
            registroExistente.setCedulaProfesional(vista.getCedulaProfesional());
            registroExistente.setPrioridad(vista.getPrioridad());
            registroExistente.setEstado(vista.getEstado());
            
            // Actualizar en base de datos
            registroDAO.actualizar(registroExistente);
            
            JOptionPane.showMessageDialog(vista, "Registro modificado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarFormulario();
            cargarRegistros();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al modificar registro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void eliminarRegistro() {
        try {
            String codigo = vista.getCodigo();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Seleccione un registro para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int confirmacion = JOptionPane.showConfirmDialog(vista,
                "¿Está seguro de eliminar el registro " + codigo + "?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                registroDAO.eliminar(codigo);
                
                JOptionPane.showMessageDialog(vista, "Registro eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
                limpiarFormulario();
                cargarRegistros();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar registro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarFormulario() {
        vista.limpiarFormulario();
    }
    
    public void buscarRegistro() {
        try {
            String codigo = vista.getCodigo();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingrese un código para buscar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            RegistroMedico registro = registroDAO.buscarPorId(codigo);
            if (registro != null) {
                cargarRegistroEnFormulario(registro);
                vista.mostrarMensaje("Registro encontrado: " + registro.getCodigo());
            } else {
                JOptionPane.showMessageDialog(vista, "Registro no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                limpiarFormulario();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al buscar registro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void cargarRegistroEnFormulario(RegistroMedico registro) {
        vista.setCodigo(registro.getCodigo());
        vista.setPaciente(registro.getCedulaPaciente());
        vista.setProfesional(registro.getCedulaProfesional());
        vista.setDiagnostico(registro.getDiagnostico());
        vista.setTratamiento(registro.getTratamiento());
        vista.setObservaciones(registro.getObservaciones());
        vista.setTipoConsulta(registro.getTipoConsulta());
        vista.setEstado(registro.getEstado());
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
            List<RegistroMedico> registros = registroDAO.obtenerTodos();
            if (registros.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "No hay registros para generar reporte", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String nombreArchivo = "Reporte_RegistrosMedicos_" + System.currentTimeMillis() + ".txt";
            String rutaArchivo = "reportes/" + nombreArchivo;
            
            // Crear directorio si no existe
            java.io.File directorio = new java.io.File("reportes");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }
            
            // Generar reporte simple
            generarReporteSimple(registros, rutaArchivo);
            
            JOptionPane.showMessageDialog(vista, "Reporte generado: " + nombreArchivo, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al generar reporte: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void cargarDatos() {
        cargarRegistros();
    }
    
    private void cargarRegistros() {
        try {
            List<RegistroMedico> registros = registroDAO.obtenerTodos();
            DefaultTableModel modelo = (DefaultTableModel) vista.tblRegistrosMedicos.getModel();
            modelo.setRowCount(0);
            
            for (RegistroMedico r : registros) {
                Object[] fila = {
                    r.getCodigo(),
                    r.getCedulaPaciente(),
                    r.getCedulaProfesional(),
                    r.getFecha(),
                    r.getTipoConsulta(),
                    r.getEstado(),
                    r.getPrioridad()
                };
                modelo.addRow(fila);
            }
            
            vista.mostrarMensaje("Cargados " + registros.size() + " registros médicos");
        } catch (Exception ex) {
            vista.mostrarMensaje("Error al cargar registros: " + ex.getMessage());
        }
    }

    private boolean validarFormulario() {
        String codigo = vista.getCodigo();
        String cedulaPaciente = vista.getCedulaPaciente();
        String cedulaProfesional = vista.getCedulaProfesional();
        String fecha = vista.getFecha();
        String prioridad = vista.getPrioridad();
        String estado = vista.getEstado();

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El código del registro es obligatorio", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (cedulaPaciente.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "La cédula del paciente es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (cedulaProfesional.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "La cédula del profesional es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (fecha.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "La fecha del registro es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (prioridad.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "La prioridad del registro es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (estado.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El estado del registro es obligatorio", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void generarReporteSimple(List<RegistroMedico> registros, String rutaArchivo) {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileOutputStream(rutaArchivo))) {
            writer.println("Reporte de Registros Médicos");
            writer.println("==========================");
            writer.println();

            for (RegistroMedico registro : registros) {
                writer.println("Código: " + registro.getCodigo());
                writer.println("Cédula Paciente: " + registro.getCedulaPaciente());
                writer.println("Cédula Profesional: " + registro.getCedulaProfesional());
                writer.println("Fecha: " + registro.getFecha());
                writer.println("Tipo de Consulta: " + registro.getTipoConsulta());
                writer.println("Estado: " + registro.getEstado());
                writer.println("Prioridad: " + registro.getPrioridad());
                writer.println("Diagnóstico: " + registro.getDiagnostico());
                writer.println("Tratamiento: " + registro.getTratamiento());
                writer.println("Observaciones: " + registro.getObservaciones());
                writer.println("-------------------------------");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al generar el reporte: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
