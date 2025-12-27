package modelo;

import modelo.interfaces.IEntidad;
import modelo.interfaces.IValidacion;

public class Comunidad implements IEntidad, IValidacion {
    private String id;
    private String nombre;
    private String ubicacion;
    private String tipoComunidad;
    private int poblacionAproximada;
    private String caracteristicas;
    private String direccion;
    private String telefono;
    private String estado;

    public Comunidad(String id, String nombre, String ubicacion, String tipoComunidad, int poblacionAproximada) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.tipoComunidad = tipoComunidad;
        this.poblacionAproximada = poblacionAproximada;
        this.direccion = ubicacion;
        this.telefono = "No especificado";
        this.estado = "Activa";
        this.caracteristicas = "";
    }

    public Comunidad(String id, String nombre, String ubicacion, String tipoComunidad, int poblacionAproximada, String caracteristicas) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.tipoComunidad = tipoComunidad;
        this.poblacionAproximada = poblacionAproximada;
        this.caracteristicas = caracteristicas;
        this.direccion = ubicacion;
        this.telefono = "No especificado";
        this.estado = "Activa";
    }

    // Constructor por defecto
    public Comunidad() {
        this.estado = "Activa";
        this.caracteristicas = "";
    }

    // Getters y Setters
    public String getCodigo() { return id; }
    public void setCodigo(String codigo) { this.id = codigo; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    
    public String getTipo() { return tipoComunidad; }
    public void setTipo(String tipo) { this.tipoComunidad = tipo; }
    
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { 
        this.direccion = direccion; 
        this.ubicacion = direccion; // Mantener consistencia entre direccion y ubicacion
    }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public int getPoblacion() { return poblacionAproximada; }
    public void setPoblacion(int poblacion) { this.poblacionAproximada = poblacion; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public String getTipoComunidad() { return tipoComunidad; }
    public void setTipoComunidad(String tipoComunidad) { this.tipoComunidad = tipoComunidad; }
    
    public int getPoblacionAproximada() { return poblacionAproximada; }
    public void setPoblacionAproximada(int poblacionAproximada) { this.poblacionAproximada = poblacionAproximada; }
    
    public String getCaracteristicas() { return caracteristicas; }
    public void setCaracteristicas(String caracteristicas) { this.caracteristicas = caracteristicas; }

    @Override
    public String getId() {
        return id;
    }
    
    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean validar() {
        return id != null && !id.trim().isEmpty() &&
               nombre != null && !nombre.trim().isEmpty() &&
               direccion != null && !direccion.trim().isEmpty() &&
               tipoComunidad != null && !tipoComunidad.trim().isEmpty() &&
               poblacionAproximada > 0;
    }

    @Override
    public String obtenerErrores() {
        StringBuilder errores = new StringBuilder();
        
        if (id == null || id.trim().isEmpty()) {
            errores.append("ID de comunidad es requerido\n");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            errores.append("Nombre de comunidad es requerido\n");
        }
        if (direccion == null || direccion.trim().isEmpty()) {
            errores.append("Dirección es requerida\n");
        }
        if (tipoComunidad == null || tipoComunidad.trim().isEmpty()) {
            errores.append("Tipo de comunidad es requerido\n");
        }
        if (poblacionAproximada <= 0) {
            errores.append("Población debe ser mayor a 0\n");
        }
        
        return errores.toString();
    }
    
    @Override
    public boolean esValidoParaOperacion() {
        return validar() && "Activa".equals(estado);
    }
}
