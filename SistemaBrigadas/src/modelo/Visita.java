package modelo;

import modelo.interfaces.IEntidad;
import modelo.interfaces.IValidacion;
import java.util.Date;
import java.util.List;

public class Visita implements IEntidad, IValidacion {
    private String id;
    private String idComunidad;
    private Date fechaVisita;
    private String tipoVisita;
    private List<String> idProfesionales;
    private String observaciones;
    private String estado;

    public Visita(String id, String idComunidad, Date fechaVisita, String tipoVisita) {
        this.id = id;
        this.idComunidad = idComunidad;
        this.fechaVisita = fechaVisita;
        this.tipoVisita = tipoVisita;
        this.estado = "PLANIFICADA";
    }

    public Visita(String id, String idComunidad, Date fechaVisita, String tipoVisita, 
                  List<String> idProfesionales, String observaciones) {
        this.id = id;
        this.idComunidad = idComunidad;
        this.fechaVisita = fechaVisita;
        this.tipoVisita = tipoVisita;
        this.idProfesionales = idProfesionales;
        this.observaciones = observaciones;
        this.estado = "PLANIFICADA";
    }

    // Getters y Setters
    public String getIdComunidad() { return idComunidad; }
    public void setIdComunidad(String idComunidad) { this.idComunidad = idComunidad; }
    
    public Date getFechaVisita() { return fechaVisita; }
    public void setFechaVisita(Date fechaVisita) { this.fechaVisita = fechaVisita; }
    
    public String getTipoVisita() { return tipoVisita; }
    public void setTipoVisita(String tipoVisita) { this.tipoVisita = tipoVisita; }
    
    public List<String> getIdProfesionales() { return idProfesionales; }
    public void setIdProfesionales(List<String> idProfesionales) { this.idProfesionales = idProfesionales; }
    
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    // Métodos de compatibilidad con la vista
    public String getCodigo() { return getId(); }
    public String getFamilia() { return getIdComunidad(); }
    public String getProfesional() { return ""; } // Campo no implementado en el modelo actual
    public String getComunidad() { return getIdComunidad(); }
    public String getFecha() { return getFechaVisita() != null ? getFechaVisita().toString() : ""; }

    @Override
    public String getId() {
        return id;
    }
    
    @Override
    public void setId(String id) {
        this.id = id;
    }
    
    @Override
    public String getNombre() {
        return id; // Usar ID como nombre para compatibilidad
    }
    
    @Override
    public void setNombre(String nombre) {
        this.id = nombre; // Usar ID como nombre para compatibilidad
    }
    
    @Override
    public boolean esValidoParaOperacion() {
        return validar();
    }

    @Override
    public boolean validar() {
        return id != null && !id.trim().isEmpty() &&
               idComunidad != null && !idComunidad.trim().isEmpty() &&
               fechaVisita != null &&
               tipoVisita != null && !tipoVisita.trim().isEmpty();
    }

    @Override
    public String obtenerErrores() {
        StringBuilder errores = new StringBuilder();
        
        if (id == null || id.trim().isEmpty()) {
            errores.append("ID de visita es requerido\n");
        }
        if (idComunidad == null || idComunidad.trim().isEmpty()) {
            errores.append("ID de comunidad es requerido\n");
        }
        if (fechaVisita == null) {
            errores.append("Fecha de visita es requerida\n");
        }
        if (tipoVisita == null || tipoVisita.trim().isEmpty()) {
            errores.append("Tipo de visita es requerido\n");
        }
        
        return errores.toString();
    }
}
