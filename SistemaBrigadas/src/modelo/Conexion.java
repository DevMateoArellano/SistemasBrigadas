
package modelo;

import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.MongoClient;

public class Conexion {
    public DB baseDatos;
    private MongoClient mongo;

    public Conexion() {
        try {
            mongo = new MongoClient("localhost", 27017);
            baseDatos = mongo.getDB("brigadas");
        } catch (Exception e) {
            System.out.println("Error al conectar con MongoDB: " + e.getMessage());
        }
    }
    
    public DBCollection getColeccion(String nombreColeccion) {
        try {
            return baseDatos.getCollection(nombreColeccion);
        } catch (Exception e) {
            System.out.println("Error al obtener colección " + nombreColeccion + ": " + e.getMessage());
            return null;
        }
    }
    
    public void cerrarConexion() {
        if (mongo != null) {
            mongo.close();
        }
    }
}
