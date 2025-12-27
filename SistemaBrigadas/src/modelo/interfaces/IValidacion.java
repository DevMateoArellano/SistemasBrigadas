package modelo.interfaces;

/**
 * Interfaz para validación de entidades
 * Define los métodos que deben implementar todas las entidades para validación
 */
public interface IValidacion {
    
    /**
     * Valida si la entidad cumple con todas las reglas de negocio
     * @return true si la entidad es válida, false en caso contrario
     */
    boolean validar();
    
    /**
     * Obtiene una lista de errores de validación encontrados
     * @return String con los errores de validación, o cadena vacía si no hay errores
     */
    String obtenerErrores();
    
    /**
     * Verifica si la entidad está en un estado válido para operaciones
     * @return true si la entidad está en estado válido, false en caso contrario
     */
    boolean esValidoParaOperacion();
}
