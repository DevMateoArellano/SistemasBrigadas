package modelo;

import modelo.interfaces.IDAO;
import modelo.Conexion;
import com.mongodb.BasicDBObject;
import com.mongodb.DBCollection;
import com.mongodb.DBCursor;
import com.mongodb.DBObject;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la gestión de roles en la base de datos MongoDB
 * Implementa la interfaz IDAO<Rol>
 */
public class RolDAO implements IDAO<Rol> {
    
    private DBCollection coleccion;
    
    /**
     * Constructor del DAO
     * Inicializa la conexión a la colección de roles
     */
    public RolDAO() {
        Conexion conexion = new Conexion();
        this.coleccion = conexion.getColeccion("roles");
    }
    
    @Override
    public void insertar(Rol rol) {
        try {
            if (!rol.validar()) {
                System.out.println("Error de validación: " + rol.obtenerErrores());
                return;
            }
            
            BasicDBObject doc = new BasicDBObject();
            doc.put("id", rol.getId());
            doc.put("codigo", rol.getCodigo());
            doc.put("nombre", rol.getNombre());
            doc.put("descripcion", rol.getDescripcion());
            doc.put("permisos", rol.getPermisos());
            doc.put("estado", rol.getEstado());
            
            coleccion.insert(doc);
            System.out.println("Rol insertado exitosamente: " + rol.getCodigo());
            
        } catch (Exception e) {
            System.err.println("Error al insertar rol: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void actualizar(Rol rol) {
        try {
            if (!rol.validar()) {
                System.out.println("Error de validación: " + rol.obtenerErrores());
                return;
            }
            
            BasicDBObject query = new BasicDBObject("id", rol.getId());
            BasicDBObject update = new BasicDBObject();
            update.put("$set", new BasicDBObject()
                .append("codigo", rol.getCodigo())
                .append("nombre", rol.getNombre())
                .append("descripcion", rol.getDescripcion())
                .append("permisos", rol.getPermisos())
                .append("estado", rol.getEstado())
            );
            
            coleccion.update(query, update);
            System.out.println("Rol actualizado exitosamente: " + rol.getCodigo());
            
        } catch (Exception e) {
            System.err.println("Error al actualizar rol: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void eliminar(String id) {
        try {
            BasicDBObject query = new BasicDBObject("id", id);
            coleccion.remove(query);
            System.out.println("Rol eliminado exitosamente: " + id);
            
        } catch (Exception e) {
            System.err.println("Error al eliminar rol: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public Rol buscarPorId(String id) {
        try {
            BasicDBObject query = new BasicDBObject("id", id);
            DBObject doc = coleccion.findOne(query);
            
            if (doc != null) {
                return convertirDBObjectARol(doc);
            }
            
        } catch (Exception e) {
            System.err.println("Error al buscar rol por ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public List<Rol> obtenerTodos() {
        List<Rol> roles = new ArrayList<>();
        
        try {
            DBCursor cursor = coleccion.find();
            
            while (cursor.hasNext()) {
                DBObject doc = cursor.next();
                Rol rol = convertirDBObjectARol(doc);
                if (rol != null) {
                    roles.add(rol);
                }
            }
            
            cursor.close();
            
        } catch (Exception e) {
            System.err.println("Error al obtener todos los roles: " + e.getMessage());
            e.printStackTrace();
        }
        
        return roles;
    }
    
    @Override
    public List<Rol> buscar(String criterio) {
        List<Rol> roles = new ArrayList<>();
        
        try {
            BasicDBObject query = new BasicDBObject();
            query.put("$or", new BasicDBObject[]{
                new BasicDBObject("codigo", new BasicDBObject("$regex", criterio)),
                new BasicDBObject("nombre", new BasicDBObject("$regex", criterio)),
                new BasicDBObject("descripcion", new BasicDBObject("$regex", criterio))
            });
            
            DBCursor cursor = coleccion.find(query);
            
            while (cursor.hasNext()) {
                DBObject doc = cursor.next();
                Rol rol = convertirDBObjectARol(doc);
                if (rol != null) {
                    roles.add(rol);
                }
            }
            
            cursor.close();
            
        } catch (Exception e) {
            System.err.println("Error al buscar roles: " + e.getMessage());
            e.printStackTrace();
        }
        
        return roles;
    }
    
    @Override
    public boolean existe(String id) {
        try {
            BasicDBObject query = new BasicDBObject("id", id);
            return coleccion.findOne(query) != null;
            
        } catch (Exception e) {
            System.err.println("Error al verificar existencia de rol: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public int contar() {
        try {
            return (int) coleccion.count();
            
        } catch (Exception e) {
            System.err.println("Error al contar roles: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }
    
    /**
     * Convierte un DBObject de MongoDB a un objeto Rol
     */
    private Rol convertirDBObjectARol(DBObject doc) {
        try {
            Rol rol = new Rol();
            
            rol.setId((String) doc.get("id"));
            rol.setCodigo((String) doc.get("codigo"));
            rol.setNombre((String) doc.get("nombre"));
            rol.setDescripcion((String) doc.get("descripcion"));
            rol.setPermisos((String) doc.get("permisos"));
            rol.setEstado((String) doc.get("estado"));
            
            return rol;
            
        } catch (Exception e) {
            System.err.println("Error al convertir DBObject a Rol: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
