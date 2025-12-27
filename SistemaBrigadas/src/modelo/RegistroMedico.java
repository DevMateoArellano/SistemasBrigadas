package modelo;

import modelo.interfaces.IEntidad;
import modelo.interfaces.IValidacion;

public class RegistroMedico implements IEntidad, IValidacion {
    private String codigo;
    private String cedulaPersona;
    private String cedulaProfesional;
    private String enfermedad;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;
    private String fecha;
    private String tipoConsulta;
    private String estado;
    private String prioridad;

    public RegistroMedico(String cedulaPersona, String enfermedad, String diagnostico, String observaciones, String fecha, String profesional) {
        this.cedulaPersona = cedulaPersona;
        this.enfermedad = enfermedad;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
        this.fecha = fecha;
        this.cedulaProfesional = profesional;
        this.codigo = cedulaPersona + "_" + fecha;
        this.tipoConsulta = "Consulta General";
        this.estado = "Activo";
        this.prioridad = "Media";
        this.tratamiento = "";
    }

    // Constructor por defecto
    public RegistroMedico() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCedulaPersona() {
        return cedulaPersona;
    }

    public void setCedulaPersona(String cedulaPersona) {
        this.cedulaPersona = cedulaPersona;
    }

    // Método de compatibilidad
    public String getCedulaPaciente() {
        return cedulaPersona;
    }

    public void setCedulaPaciente(String cedulaPaciente) {
        this.cedulaPersona = cedulaPaciente;
    }

    public String getCedulaProfesional() {
        return cedulaProfesional;
    }

    public void setCedulaProfesional(String cedulaProfesional) {
        this.cedulaProfesional = cedulaProfesional;
    }

    public String getEnfermedad() {
        return enfermedad;
    }

    public void setEnfermedad(String enfermedad) {
        this.enfermedad = enfermedad;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getProfesional() {
        return cedulaProfesional;
    }

    public void setProfesional(String profesional) {
        this.cedulaProfesional = profesional;
    }
    
    public String getPaciente() {
        return cedulaPersona; // Para compatibilidad
    }
    
    public void setPaciente(String paciente) {
        this.cedulaPersona = paciente; // Para compatibilidad
    }
    
    public String getComunidad() {
        return ""; // Campo no implementado en el modelo actual
    }
    
    public void setComunidad(String comunidad) {
        // Campo no implementado en el modelo actual
    }

    public String getTipoConsulta() {
        return tipoConsulta;
    }

    public void setTipoConsulta(String tipoConsulta) {
        this.tipoConsulta = tipoConsulta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    @Override
    public String getId() {
        return codigo != null ? codigo : cedulaPersona + "_" + fecha;
    }

    @Override
    public boolean validar() {
        return cedulaPersona != null && !cedulaPersona.trim().isEmpty() &&
               enfermedad != null && !enfermedad.trim().isEmpty() &&
               diagnostico != null && !diagnostico.trim().isEmpty() &&
               fecha != null && !fecha.trim().isEmpty() &&
               cedulaProfesional != null && !cedulaProfesional.trim().isEmpty();
    }

    @Override
    public String obtenerErrores() {
        StringBuilder errores = new StringBuilder();
        
        if (cedulaPersona == null || cedulaPersona.trim().isEmpty()) {
            errores.append("Cédula de persona es requerida\n");
        }
        if (enfermedad == null || enfermedad.trim().isEmpty()) {
            errores.append("Enfermedad es requerida\n");
        }
        if (diagnostico == null || diagnostico.trim().isEmpty()) {
            errores.append("Diagnóstico es requerido\n");
        }
        if (fecha == null || fecha.trim().isEmpty()) {
            errores.append("Fecha es requerida\n");
        }
        if (cedulaProfesional == null || cedulaProfesional.trim().isEmpty()) {
            errores.append("Profesional es requerido\n");
        }
        
        return errores.toString();
    }

    @Override
    public void setId(String id) {
        this.codigo = id;
    }

    @Override
    public String getNombre() {
        return codigo != null ? codigo : cedulaPersona + "_" + fecha;
    }

    @Override
    public void setNombre(String nombre) {
        this.codigo = nombre;
    }

    @Override
    public boolean esValidoParaOperacion() {
        return validar();
    }
}
