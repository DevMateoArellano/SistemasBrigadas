package modelo.adapter;

import com.mongodb.*;
import java.util.List;
import java.util.ArrayList;

public class MongoDBAdapter {
    private DB baseDatos;
    private DBCollection coleccion;
    
    public MongoDBAdapter(String nombreBaseDatos, String nombreColeccion) {
        try {
            MongoClient mongo = new MongoClient("localhost", 27017);
            baseDatos = mongo.getDB(nombreBaseDatos);
            coleccion = baseDatos.getCollection(nombreColeccion);
        } catch (Exception e) {
            System.out.println("Error al conectar con MongoDB: " + e.getMessage());
        }
    }
    
    public void insertarDocumento(BasicDBObject documento) {
        try {
            coleccion.insert(documento);
        } catch (Exception e) {
            System.out.println("Error al insertar documento: " + e.getMessage());
        }
    }
    
    public DBObject buscarDocumento(BasicDBObject consulta) {
        try {
            return coleccion.findOne(consulta);
        } catch (Exception e) {
            System.out.println("Error al buscar documento: " + e.getMessage());
            return null;
        }
    }
    
    public void actualizarDocumento(BasicDBObject filtro, BasicDBObject nuevosDatos) {
        try {
            BasicDBObject update = new BasicDBObject("$set", nuevosDatos);
            coleccion.update(filtro, update);
        } catch (Exception e) {
            System.out.println("Error al actualizar documento: " + e.getMessage());
        }
    }
    
    public void eliminarDocumento(BasicDBObject filtro) {
        try {
            coleccion.remove(filtro);
        } catch (Exception e) {
            System.out.println("Error al eliminar documento: " + e.getMessage());
        }
    }
    
    public List<DBObject> obtenerTodos() {
        List<DBObject> documentos = new ArrayList<>();
        try {
            DBCursor cursor = coleccion.find();
            while (cursor.hasNext()) {
                documentos.add(cursor.next());
            }
        } catch (Exception e) {
            System.out.println("Error al obtener documentos: " + e.getMessage());
        }
        return documentos;
    }
    
    public DBCollection getColeccion() {
        return coleccion;
    }
}
