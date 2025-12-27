package modelo;

import modelo.interfaces.IEntidad;
import modelo.interfaces.IValidacion;

public class Familia implements IEntidad, IValidacion {
    private String id;
    private String apellidoPrincipal;
    private int numeroMiembros;
    private String tipoVivienda;
    private String estadoEconomico;
    private String telefono;
    private String direccion;
    private String observaciones;

    public Familia(String id, String apellidoPrincipal, int numeroMiembros, String tipoVivienda, 
                   String estadoEconomico, String telefono, String direccion, String observaciones) {
        this.id = id;
        this.apellidoPrincipal = apellidoPrincipal;
        this.numeroMiembros = numeroMiembros;
        this.tipoVivienda = tipoVivienda;
        this.estadoEconomico = estadoEconomico;
        this.telefono = telefono;
        this.direccion = direccion;
        this.observaciones = observaciones;
    }

    public String getApellidoPrincipal() {
        return apellidoPrincipal;
    }

    public int getNumeroMiembros() {
        return numeroMiembros;
    }

    public String getTipoVivienda() {
        return tipoVivienda;
    }

    public String getEstadoEconomico() {
        return estadoEconomico;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public boolean validar() {
        return id != null && !id.trim().isEmpty() &&
               apellidoPrincipal != null && !apellidoPrincipal.trim().isEmpty() &&
               telefono != null && !telefono.trim().isEmpty() &&
               direccion != null && !direccion.trim().isEmpty();
    }

    @Override
    public String obtenerErrores() {
        StringBuilder errores = new StringBuilder();
        
        if (id == null || id.trim().isEmpty()) {
            errores.append("ID de familia es requerido\n");
        }
        if (apellidoPrincipal == null || apellidoPrincipal.trim().isEmpty()) {
            errores.append("Apellido principal es requerido\n");
        }
        if (telefono == null || telefono.trim().isEmpty()) {
            errores.append("Teléfono es requerido\n");
        }
        if (direccion == null || direccion.trim().isEmpty()) {
            errores.append("Dirección es requerida\n");
        }
        
        return errores.toString();
    }
    
    @Override
    public void setId(String id) {
        this.id = id;
    }
    
    @Override
    public String getNombre() {
        return apellidoPrincipal;
    }
    
    @Override
    public void setNombre(String nombre) {
        this.apellidoPrincipal = nombre;
    }
    
    @Override
    public String getEstado() {
        return "Activa"; // Por defecto
    }
    
    @Override
    public void setEstado(String estado) {
        // No implementado para Familia
    }
    
    @Override
    public boolean esValidoParaOperacion() {
        return validar();
    }
    
    // Métodos adicionales necesarios para la vista
    public String getCodigo() {
        return id;
    }
    
    public void setCodigo(String codigo) {
        this.id = codigo;
    }
    
    public String getApellido() {
        return apellidoPrincipal;
    }
    
    public void setApellido(String apellido) {
        this.apellidoPrincipal = apellido;
    }
    
    public String getComunidad() {
        return direccion; // Usar dirección como comunidad por ahora
    }
    
    public void setComunidad(String comunidad) {
        this.direccion = comunidad;
    }
    
    public void setTipoVivienda(String tipoVivienda) {
        this.tipoVivienda = tipoVivienda;
    }
    
    public void setEstadoEconomico(String estadoEconomico) {
        this.estadoEconomico = estadoEconomico;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public void setNumeroMiembros(int numeroMiembros) {
        this.numeroMiembros = numeroMiembros;
    }
}
