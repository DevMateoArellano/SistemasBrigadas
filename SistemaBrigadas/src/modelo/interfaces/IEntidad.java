package modelo.interfaces;

/**
 * Interfaz base para todas las entidades del sistema
 * Define los métodos comunes que deben implementar todas las entidades
 */
public interface IEntidad {
    
    /**
     * Obtiene el identificador único de la entidad
     * @return String con el ID de la entidad
     */
    String getId();
    
    /**
     * Establece el identificador único de la entidad
     * @param id String con el nuevo ID
     */
    void setId(String id);
    
    /**
     * Obtiene el nombre o descripción principal de la entidad
     * @return String con el nombre de la entidad
     */
    String getNombre();
    
    /**
     * Establece el nombre o descripción principal de la entidad
     * @param nombre String con el nuevo nombre
     */
    void setNombre(String nombre);
    
    /**
     * Obtiene el estado actual de la entidad
     * @return String con el estado (Activo, Inactivo, etc.)
     */
    String getEstado();
    
    /**
     * Establece el estado actual de la entidad
     * @param estado String con el nuevo estado
     */
    void setEstado(String estado);
}
