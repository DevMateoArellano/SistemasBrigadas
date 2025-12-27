package modelo;

import modelo.interfaces.IEntidad;
import modelo.interfaces.IValidacion;

/**
 * Clase modelo para representar un rol en el sistema
 * Implementa las interfaces IEntidad e IValidacion
 */
public class Rol implements IEntidad, IValidacion {
    
    // Atributos de la entidad
    private String id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private String permisos;
    private String estado;
    
    /**
     * Constructor por defecto
     */
    public Rol() {
        this.id = "";
        this.codigo = "";
        this.nombre = "";
        this.descripcion = "";
        this.permisos = "";
        this.estado = "Activo";
    }
    
    /**
     * Constructor con parámetros
     */
    public Rol(String id, String codigo, String nombre, String descripcion, String permisos, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.permisos = permisos;
        this.estado = estado;
    }
    
    // Getters y Setters
    @Override
    public String getId() {
        return id;
    }
    
    @Override
    public void setId(String id) {
        this.id = id;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
    
    @Override
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getPermisos() {
        return permisos;
    }
    
    public void setPermisos(String permisos) {
        this.permisos = permisos;
    }
    
    @Override
    public String getEstado() {
        return estado;
    }
    
    @Override
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    // Implementación de IValidacion
    @Override
    public boolean validar() {
        return !codigo.trim().isEmpty() && 
               !nombre.trim().isEmpty() && 
               !estado.trim().isEmpty();
    }
    
    @Override
    public String obtenerErrores() {
        StringBuilder errores = new StringBuilder();
        
        if (codigo.trim().isEmpty()) {
            errores.append("El código del rol es obligatorio. ");
        }
        
        if (nombre.trim().isEmpty()) {
            errores.append("El nombre del rol es obligatorio. ");
        }
        
        if (estado.trim().isEmpty()) {
            errores.append("El estado del rol es obligatorio. ");
        }
        
        return errores.toString().trim();
    }
    
    @Override
    public boolean esValidoParaOperacion() {
        return validar() && "Activo".equals(estado);
    }
    
    @Override
    public String toString() {
        return "Rol{" +
                "id='" + id + '\'' +
                ", codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", permisos='" + permisos + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
