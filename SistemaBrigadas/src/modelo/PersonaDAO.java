package modelo;

import com.mongodb.*;
import java.util.ArrayList;
import java.util.List;
import modelo.interfaces.IDAO;

public class PersonaDAO implements IDAO<Persona> {
    private DBCollection coleccion;

    public PersonaDAO() {
        Conexion conexion = new Conexion();
        coleccion = conexion.baseDatos.getCollection("personas");
    }

    @Override
    public void insertar(Persona p) {
        if (!p.validar()) {
            System.out.println("Error de validación: " + p.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject doc = new BasicDBObject();
            doc.put("cedula", p.getCedula());
            doc.put("nombres", p.getNombres());
            doc.put("fechaNacimiento", p.getFechaNacimiento());
            doc.put("genero", p.getGenero());
            doc.put("nivelInstruccion", p.getNivelInstruccion());
            doc.put("comunidad", p.getComunidad());
            doc.put("grupoPrioritario", p.getGrupoPrioritario());

            coleccion.insert(doc);
        } catch (Exception e) {
            System.out.println("Error al insertar persona: " + e.getMessage());
        }
    }

    @Override
    public Persona buscarPorId(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("cedula", id);
            DBObject resultado = coleccion.findOne(consulta);

            if (resultado != null) {
                String nombres = (String) resultado.get("nombres");
                String fechaNacimiento = (String) resultado.get("fechaNacimiento");
                String genero = (String) resultado.get("genero");
                String nivelInstruccion = (String) resultado.get("nivelInstruccion");
                String comunidad = (String) resultado.get("comunidad");
                String grupoPrioritario = (String) resultado.get("grupoPrioritario");
                
                return new Persona(id, nombres, fechaNacimiento, genero, nivelInstruccion, comunidad, grupoPrioritario);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar persona: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actualizar(Persona p) {
        if (!p.validar()) {
            System.out.println("Error de validación: " + p.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject filtro = new BasicDBObject("cedula", p.getCedula());
            BasicDBObject nuevosDatos = new BasicDBObject();
            nuevosDatos.put("nombres", p.getNombres());
            nuevosDatos.put("fechaNacimiento", p.getFechaNacimiento());
            nuevosDatos.put("genero", p.getGenero());
            nuevosDatos.put("nivelInstruccion", p.getNivelInstruccion());
            nuevosDatos.put("comunidad", p.getComunidad());
            nuevosDatos.put("grupoPrioritario", p.getGrupoPrioritario());

            BasicDBObject update = new BasicDBObject("$set", nuevosDatos);
            coleccion.update(filtro, update);
        } catch (Exception e) {
            System.out.println("Error al modificar persona: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("cedula", id);
            coleccion.remove(consulta);
        } catch (Exception e) {
            System.out.println("Error al eliminar persona: " + e.getMessage());
        }
    }

    @Override
    public List<Persona> obtenerTodos() {
        List<Persona> lista = new ArrayList<>();
        try {
            DBCursor cursor = coleccion.find();
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String cedula = (String) obj.get("cedula");
                String nombres = (String) obj.get("nombres");
                String fechaNacimiento = (String) obj.get("fechaNacimiento");
                String genero = (String) obj.get("genero");
                String nivelInstruccion = (String) obj.get("nivelInstruccion");
                String comunidad = (String) obj.get("comunidad");
                String grupoPrioritario = (String) obj.get("grupoPrioritario");

                Persona p = new Persona(cedula, nombres, fechaNacimiento, genero, nivelInstruccion, comunidad, grupoPrioritario);
                lista.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener personas: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public List<Persona> buscar(String criterio) {
        List<Persona> lista = new ArrayList<>();
        try {
            BasicDBObject consulta = new BasicDBObject("$or", 
                java.util.Arrays.asList(
                    new BasicDBObject("cedula", new BasicDBObject("$regex", criterio)),
                    new BasicDBObject("nombres", new BasicDBObject("$regex", criterio))
                )
            );
            
            DBCursor cursor = coleccion.find(consulta);
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String id = (String) obj.get("id");
                String cedula = (String) obj.get("cedula");
                String nombres = (String) obj.get("nombres");
                String fechaNacimiento = (String) obj.get("fechaNacimiento");
                String telefono = (String) obj.get("telefono");
                String direccion = (String) obj.get("direccion");
                String comunidad = (String) obj.get("comunidad");
                String estado = (String) obj.get("estado");

                Persona p = new Persona(cedula, nombres, fechaNacimiento, telefono, direccion, comunidad, estado);
                lista.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar personas: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public boolean existe(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            return coleccion.findOne(consulta) != null;
        } catch (Exception e) {
            System.out.println("Error al verificar existencia de persona: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public int contar() {
        try {
            return (int) coleccion.count();
        } catch (Exception e) {
            System.out.println("Error al contar personas: " + e.getMessage());
            return 0;
        }
    }
}
