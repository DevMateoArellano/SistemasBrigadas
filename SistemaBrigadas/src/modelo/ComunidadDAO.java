package modelo;

import com.mongodb.*;
import java.util.ArrayList;
import java.util.List;
import modelo.interfaces.IDAO;

public class ComunidadDAO implements IDAO<Comunidad> {
    private DBCollection coleccion;

    public ComunidadDAO() {
        Conexion conexion = new Conexion();
        coleccion = conexion.getColeccion("comunidades");
    }

    @Override
    public void insertar(Comunidad c) {
        System.out.println("DEBUG: Intentando insertar comunidad: " + c.getCodigo() + " - " + c.getNombre());
        
        if (!c.validar()) {
            System.out.println("Error de validación: " + c.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject doc = new BasicDBObject();
            doc.put("id", c.getCodigo());
            doc.put("nombre", c.getNombre());
            doc.put("direccion", c.getDireccion());
            doc.put("tipoComunidad", c.getTipoComunidad());
            doc.put("poblacionAproximada", c.getPoblacionAproximada());
            doc.put("telefono", c.getTelefono());
            doc.put("estado", c.getEstado());

            System.out.println("DEBUG: Documento a insertar: " + doc.toString());
            coleccion.insert(doc);
            System.out.println("DEBUG: Comunidad insertada exitosamente en la base de datos");
            
        } catch (Exception e) {
            System.out.println("Error al insertar comunidad: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public Comunidad buscarPorId(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            DBObject resultado = coleccion.findOne(consulta);

            if (resultado != null) {
                String nombre = (String) resultado.get("nombre");
                String direccion = (String) resultado.get("direccion");
                String tipoComunidad = (String) resultado.get("tipoComunidad");
                int poblacion = (int) resultado.get("poblacionAproximada");
                String telefono = (String) resultado.get("telefono");
                String estado = (String) resultado.get("estado");
                
                Comunidad comunidad = new Comunidad(id, nombre, direccion, tipoComunidad, poblacion);
                comunidad.setTelefono(telefono);
                comunidad.setEstado(estado);
                return comunidad;
            }
        } catch (Exception e) {
            System.out.println("Error al buscar comunidad: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actualizar(Comunidad c) {
        if (!c.validar()) {
            System.out.println("Error de validación: " + c.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject filtro = new BasicDBObject("id", c.getCodigo());
            BasicDBObject nuevosDatos = new BasicDBObject();
            nuevosDatos.put("nombre", c.getNombre());
            nuevosDatos.put("direccion", c.getDireccion());
            nuevosDatos.put("tipoComunidad", c.getTipoComunidad());
            nuevosDatos.put("poblacionAproximada", c.getPoblacionAproximada());
            nuevosDatos.put("telefono", c.getTelefono());
            nuevosDatos.put("estado", c.getEstado());

            BasicDBObject update = new BasicDBObject("$set", nuevosDatos);
            coleccion.update(filtro, update);
        } catch (Exception e) {
            System.out.println("Error al modificar comunidad: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            coleccion.remove(consulta);
        } catch (Exception e) {
            System.out.println("Error al eliminar comunidad: " + e.getMessage());
        }
    }

    @Override
    public List<Comunidad> obtenerTodos() {
        List<Comunidad> lista = new ArrayList<>();
        try {
            DBCursor cursor = coleccion.find();
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String id = (String) obj.get("id");
                String nombre = (String) obj.get("nombre");
                String direccion = (String) obj.get("direccion");
                String tipoComunidad = (String) obj.get("tipoComunidad");
                int poblacion = (int) obj.get("poblacionAproximada");
                String telefono = (String) obj.get("telefono");
                String estado = (String) obj.get("estado");

                Comunidad c = new Comunidad(id, nombre, direccion, tipoComunidad, poblacion);
                c.setTelefono(telefono);
                c.setEstado(estado);
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener comunidades: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public List<Comunidad> buscar(String criterio) {
        List<Comunidad> comunidades = new ArrayList<>();
        
        try {
            BasicDBObject query = new BasicDBObject();
            query.put("$or", new BasicDBObject[]{
                new BasicDBObject("nombre", new BasicDBObject("$regex", criterio)),
                new BasicDBObject("direccion", new BasicDBObject("$regex", criterio)),
                new BasicDBObject("tipoComunidad", new BasicDBObject("$regex", criterio))
            });
            
            DBCursor cursor = coleccion.find(query);
            
            while (cursor.hasNext()) {
                DBObject doc = cursor.next();
                Comunidad comunidad = convertirDBObjectAComunidad(doc);
                if (comunidad != null) {
                    comunidades.add(comunidad);
                }
            }
            
            cursor.close();
            
        } catch (Exception e) {
            System.err.println("Error al buscar comunidades: " + e.getMessage());
            e.printStackTrace();
        }
        
        return comunidades;
    }
    
    @Override
    public boolean existe(String id) {
        try {
            BasicDBObject query = new BasicDBObject("id", id);
            return coleccion.findOne(query) != null;
            
        } catch (Exception e) {
            System.err.println("Error al verificar existencia de comunidad: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public int contar() {
        try {
            return (int) coleccion.count();
            
        } catch (Exception e) {
            System.err.println("Error al contar comunidades: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }
    
    /**
     * Convierte un DBObject de MongoDB a un objeto Comunidad
     */
    private Comunidad convertirDBObjectAComunidad(DBObject doc) {
        try {
            String id = (String) doc.get("id");
            String nombre = (String) doc.get("nombre");
            String direccion = (String) doc.get("direccion");
            String tipoComunidad = (String) doc.get("tipoComunidad");
            int poblacion = (int) doc.get("poblacionAproximada");
            String telefono = (String) doc.get("telefono");
            String estado = (String) doc.get("estado");
            
            Comunidad c = new Comunidad(id, nombre, direccion, tipoComunidad, poblacion);
            c.setTelefono(telefono);
            c.setEstado(estado);
            return c;
            
        } catch (Exception e) {
            System.err.println("Error al convertir DBObject a Comunidad: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
