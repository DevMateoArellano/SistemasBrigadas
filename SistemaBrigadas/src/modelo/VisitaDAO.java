package modelo;

import com.mongodb.*;
import java.util.ArrayList;
import java.util.List;
import modelo.interfaces.IDAO;

public class VisitaDAO implements IDAO<Visita> {
    private DBCollection coleccion;

    public VisitaDAO() {
        Conexion conexion = new Conexion();
        coleccion = conexion.baseDatos.getCollection("visitas");
    }

    @Override
    public void insertar(Visita v) {
        if (!v.validar()) {
            System.out.println("Error de validación: " + v.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject doc = new BasicDBObject();
            doc.put("id", v.getId());
            doc.put("idComunidad", v.getIdComunidad());
            doc.put("fechaVisita", v.getFechaVisita());
            doc.put("tipoVisita", v.getTipoVisita());
            doc.put("idProfesionales", v.getIdProfesionales());
            doc.put("observaciones", v.getObservaciones());
            doc.put("estado", v.getEstado());

            coleccion.insert(doc);
        } catch (Exception e) {
            System.out.println("Error al insertar visita: " + e.getMessage());
        }
    }

    @Override
    public Visita buscarPorId(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            DBObject resultado = coleccion.findOne(consulta);

            if (resultado != null) {
                String idComunidad = (String) resultado.get("idComunidad");
                java.util.Date fechaVisita = (java.util.Date) resultado.get("fechaVisita");
                String tipoVisita = (String) resultado.get("tipoVisita");
                List<String> idProfesionales = (List<String>) resultado.get("idProfesionales");
                String observaciones = (String) resultado.get("observaciones");
                
                return new Visita(id, idComunidad, fechaVisita, tipoVisita, idProfesionales, observaciones);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar visita: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actualizar(Visita v) {
        if (!v.validar()) {
            System.out.println("Error de validación: " + v.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject filtro = new BasicDBObject("id", v.getId());
            BasicDBObject nuevosDatos = new BasicDBObject();
            nuevosDatos.put("idComunidad", v.getIdComunidad());
            nuevosDatos.put("fechaVisita", v.getFechaVisita());
            nuevosDatos.put("tipoVisita", v.getTipoVisita());
            nuevosDatos.put("idProfesionales", v.getIdProfesionales());
            nuevosDatos.put("observaciones", v.getObservaciones());
            nuevosDatos.put("estado", v.getEstado());

            BasicDBObject update = new BasicDBObject("$set", nuevosDatos);
            coleccion.update(filtro, update);
        } catch (Exception e) {
            System.out.println("Error al modificar visita: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            coleccion.remove(consulta);
        } catch (Exception e) {
            System.out.println("Error al eliminar visita: " + e.getMessage());
        }
    }

    @Override
    public List<Visita> obtenerTodos() {
        List<Visita> lista = new ArrayList<>();
        try {
            DBCursor cursor = coleccion.find();
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String id = (String) obj.get("id");
                String idComunidad = (String) obj.get("idComunidad");
                java.util.Date fechaVisita = (java.util.Date) obj.get("fechaVisita");
                String tipoVisita = (String) obj.get("tipoVisita");
                List<String> idProfesionales = (List<String>) obj.get("idProfesionales");
                String observaciones = (String) obj.get("observaciones");

                Visita v = new Visita(id, idComunidad, fechaVisita, tipoVisita, idProfesionales, observaciones);
                lista.add(v);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener visitas: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public List<Visita> buscar(String criterio) {
        List<Visita> lista = new ArrayList<>();
        try {
            BasicDBObject consulta = new BasicDBObject();
            consulta.put("$or", java.util.Arrays.asList(
                new BasicDBObject("id", new BasicDBObject("$regex", criterio).append("$options", "i")),
                new BasicDBObject("tipoVisita", new BasicDBObject("$regex", criterio).append("$options", "i")),
                new BasicDBObject("estado", new BasicDBObject("$regex", criterio).append("$options", "i"))
            ));
            
            DBCursor cursor = coleccion.find(consulta);
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String id = (String) obj.get("id");
                String idComunidad = (String) obj.get("idComunidad");
                java.util.Date fechaVisita = (java.util.Date) obj.get("fechaVisita");
                String tipoVisita = (String) obj.get("tipoVisita");
                List<String> idProfesionales = (List<String>) obj.get("idProfesionales");
                String observaciones = (String) obj.get("observaciones");

                Visita v = new Visita(id, idComunidad, fechaVisita, tipoVisita, idProfesionales, observaciones);
                lista.add(v);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar visitas: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public boolean existe(String id) {
        return buscarPorId(id) != null;
    }
    
    @Override
    public int contar() {
        try {
            return (int) coleccion.count();
        } catch (Exception e) {
            System.out.println("Error al contar visitas: " + e.getMessage());
            return 0;
        }
    }
}
