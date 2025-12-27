package modelo.interfaces;

import java.util.List;

/**
 * Interfaz genérica para acceso a datos (DAO - Data Access Object)
 * Define los métodos CRUD básicos que deben implementar todos los DAOs
 * @param <T> Tipo de entidad que maneja el DAO
 */
public interface IDAO<T> {
    
    /**
     * Inserta una nueva entidad en la base de datos
     * @param entidad La entidad a insertar
     */
    void insertar(T entidad);
    
    /**
     * Actualiza una entidad existente en la base de datos
     * @param entidad La entidad a actualizar
     */
    void actualizar(T entidad);
    
    /**
     * Elimina una entidad de la base de datos
     * @param id Identificador de la entidad a eliminar
     */
    void eliminar(String id);
    
    /**
     * Busca una entidad por su identificador
     * @param id Identificador de la entidad a buscar
     * @return La entidad encontrada o null si no existe
     */
    T buscarPorId(String id);
    
    /**
     * Obtiene todas las entidades de la base de datos
     * @return Lista con todas las entidades
     */
    List<T> obtenerTodos();
    
    /**
     * Busca entidades que coincidan con un criterio específico
     * @param criterio Criterio de búsqueda
     * @return Lista con las entidades que coinciden
     */
    List<T> buscar(String criterio);
    
    /**
     * Verifica si existe una entidad con el identificador especificado
     * @param id Identificador a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existe(String id);
    
    /**
     * Obtiene el número total de entidades en la base de datos
     * @return Número total de entidades
     */
    int contar();
}
