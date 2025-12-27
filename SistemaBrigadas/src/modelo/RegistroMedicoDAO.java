package modelo;

import com.mongodb.*;
import java.util.ArrayList;
import java.util.List;
import modelo.interfaces.IDAO;

public class RegistroMedicoDAO implements IDAO<RegistroMedico> {
    private DBCollection coleccion;

    public RegistroMedicoDAO() {
        Conexion conexion = new Conexion();
        coleccion = conexion.baseDatos.getCollection("registrosMedicos");
    }

    @Override
    public void insertar(RegistroMedico r) {
        if (!r.validar()) {
            System.out.println("Error de validación: " + r.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject doc = new BasicDBObject();
            doc.put("cedulaPersona", r.getCedulaPersona());
            doc.put("enfermedad", r.getEnfermedad());
            doc.put("diagnostico", r.getDiagnostico());
            doc.put("observaciones", r.getObservaciones());
            doc.put("fecha", r.getFecha());
            doc.put("profesional", r.getProfesional());

            coleccion.insert(doc);
        } catch (Exception e) {
            System.out.println("Error al insertar registro médico: " + e.getMessage());
        }
    }

    @Override
    public RegistroMedico buscarPorId(String id) {
        try {
            String[] partes = id.split("_");
            if (partes.length != 2) return null;
            
            BasicDBObject consulta = new BasicDBObject();
            consulta.put("cedulaPersona", partes[0]);
            consulta.put("fecha", partes[1]);
            
            DBObject resultado = coleccion.findOne(consulta);

            if (resultado != null) {
                String enfermedad = (String) resultado.get("enfermedad");
                String diagnostico = (String) resultado.get("diagnostico");
                String observaciones = (String) resultado.get("observaciones");
                String profesional = (String) resultado.get("profesional");
                
                return new RegistroMedico(partes[0], enfermedad, diagnostico, observaciones, partes[1], profesional);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar registro médico: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actualizar(RegistroMedico r) {
        if (!r.validar()) {
            System.out.println("Error de validación: " + r.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject filtro = new BasicDBObject();
            filtro.put("cedulaPersona", r.getCedulaPersona());
            filtro.put("fecha", r.getFecha());
            
            BasicDBObject nuevosDatos = new BasicDBObject();
            nuevosDatos.put("enfermedad", r.getEnfermedad());
            nuevosDatos.put("diagnostico", r.getDiagnostico());
            nuevosDatos.put("observaciones", r.getObservaciones());
            nuevosDatos.put("profesional", r.getProfesional());

            BasicDBObject update = new BasicDBObject("$set", nuevosDatos);
            coleccion.update(filtro, update);
        } catch (Exception e) {
            System.out.println("Error al modificar registro médico: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) {
        try {
            String[] partes = id.split("_");
            if (partes.length != 2) return;
            
            BasicDBObject consulta = new BasicDBObject();
            consulta.put("cedulaPersona", partes[0]);
            consulta.put("fecha", partes[1]);
            
            coleccion.remove(consulta);
        } catch (Exception e) {
            System.out.println("Error al eliminar registro médico: " + e.getMessage());
        }
    }

    @Override
    public List<RegistroMedico> obtenerTodos() {
        List<RegistroMedico> lista = new ArrayList<>();
        try {
            DBCursor cursor = coleccion.find();
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String cedulaPersona = (String) obj.get("cedulaPersona");
                String enfermedad = (String) obj.get("enfermedad");
                String diagnostico = (String) obj.get("diagnostico");
                String observaciones = (String) obj.get("observaciones");
                String fecha = (String) obj.get("fecha");
                String profesional = (String) obj.get("profesional");

                RegistroMedico r = new RegistroMedico(cedulaPersona, enfermedad, diagnostico, observaciones, fecha, profesional);
                lista.add(r);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener registros médicos: " + e.getMessage());
        }
        return lista;
    }
    
    public List<RegistroMedico> obtenerPorCedula(String cedula) {
        List<RegistroMedico> lista = new ArrayList<>();
        try {
            BasicDBObject consulta = new BasicDBObject();
            consulta.put("cedulaPersona", cedula);
            
            DBCursor cursor = coleccion.find(consulta);
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String enfermedad = (String) obj.get("enfermedad");
                String diagnostico = (String) obj.get("diagnostico");
                String observaciones = (String) obj.get("observaciones");
                String fecha = (String) obj.get("fecha");
                String profesional = (String) obj.get("profesional");

                RegistroMedico r = new RegistroMedico(cedula, enfermedad, diagnostico, observaciones, fecha, profesional);
                lista.add(r);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener registros por cédula: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<RegistroMedico> buscar(String criterio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean existe(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int contar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
