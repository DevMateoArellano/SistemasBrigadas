
package modelo;

import com.mongodb.*;
import java.util.ArrayList;
import java.util.List;
import modelo.interfaces.IDAO;

public class ProfesionalDAO implements IDAO<Profesional> {
    private DBCollection coleccion;

    public ProfesionalDAO() {
        Conexion conexion = new Conexion();
        coleccion = conexion.baseDatos.getCollection("profesionales");
    }

    @Override
    public void insertar(Profesional p) {
        if (!p.validar()) {
            System.out.println("Error de validación: " + p.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject doc = new BasicDBObject();
            doc.put("nombres", p.getNombres());
            doc.put("apellidos", p.getApellidos());
            doc.put("cedula", p.getCedula());
            doc.put("profesion", p.getProfesion());
            doc.put("especialidad", p.getEspecialidad());
            doc.put("comunidad", p.getComunidad());
            doc.put("tipo", p.getTipo());
            doc.put("telefono", p.getTelefono());
            doc.put("correo", p.getCorreo());
            doc.put("experiencia", p.getExperiencia());
            doc.put("observaciones", p.getObservaciones());
            doc.put("estado", p.getEstado());
            doc.put("nivelEducativo", p.getNivelEducativo());

            coleccion.insert(doc);
        } catch (Exception e) {
            System.out.println("Error al insertar profesional: " + e.getMessage());
        }
    }

    @Override
    public Profesional buscarPorId(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("cedula", id);
            DBObject resultado = coleccion.findOne(consulta);

            if (resultado != null) {
                String nombres = (String) resultado.get("nombres");
                String apellidos = (String) resultado.get("apellidos");
                String profesion = (String) resultado.get("profesion");
                String especialidad = (String) resultado.get("especialidad");
                String comunidad = (String) resultado.get("comunidad");
                String tipo = (String) resultado.get("tipo");
                
                // Si no hay nombres/apellidos separados, usar el campo nombre antiguo
                if (nombres == null && apellidos == null) {
                    String nombre = (String) resultado.get("nombre");
                    if (nombre != null) {
                        String[] partes = nombre.split(" ", 2);
                        nombres = partes[0];
                        apellidos = partes.length > 1 ? partes[1] : "";
                    } else {
                        nombres = "";
                        apellidos = "";
                    }
                }
                
                return new Profesional(nombres, apellidos, id, profesion, especialidad, comunidad, tipo);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar profesional: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actualizar(Profesional p) {
        if (!p.validar()) {
            System.out.println("Error de validación: " + p.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject filtro = new BasicDBObject("cedula", p.getCedula());
            BasicDBObject nuevosDatos = new BasicDBObject();
            nuevosDatos.put("nombres", p.getNombres());
            nuevosDatos.put("apellidos", p.getApellidos());
            nuevosDatos.put("profesion", p.getProfesion());
            nuevosDatos.put("especialidad", p.getEspecialidad());
            nuevosDatos.put("comunidad", p.getComunidad());
            nuevosDatos.put("tipo", p.getTipo());
            nuevosDatos.put("telefono", p.getTelefono());
            nuevosDatos.put("correo", p.getCorreo());
            nuevosDatos.put("experiencia", p.getExperiencia());
            nuevosDatos.put("observaciones", p.getObservaciones());
            nuevosDatos.put("estado", p.getEstado());
            nuevosDatos.put("nivelEducativo", p.getNivelEducativo());

            BasicDBObject update = new BasicDBObject("$set", nuevosDatos);
            coleccion.update(filtro, update);
        } catch (Exception e) {
            System.out.println("Error al modificar profesional: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("cedula", id);
            coleccion.remove(consulta);
        } catch (Exception e) {
            System.out.println("Error al eliminar profesional: " + e.getMessage());
        }
    }

    @Override
    public List<Profesional> obtenerTodos() {
        List<Profesional> lista = new ArrayList<>();
        try {
            DBCursor cursor = coleccion.find();
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String nombres = (String) obj.get("nombres");
                String apellidos = (String) obj.get("apellidos");
                String cedula = (String) obj.get("cedula");
                String profesion = (String) obj.get("profesion");
                String especialidad = (String) obj.get("especialidad");
                String comunidad = (String) obj.get("comunidad");
                String tipo = (String) obj.get("tipo");

                // Si no hay nombres/apellidos separados, usar el campo nombre antiguo
                if (nombres == null && apellidos == null) {
                    String nombre = (String) obj.get("nombre");
                    if (nombre != null) {
                        String[] partes = nombre.split(" ", 2);
                        nombres = partes[0];
                        apellidos = partes.length > 1 ? partes[1] : "";
                    } else {
                        nombres = "";
                        apellidos = "";
                    }
                }

                Profesional p = new Profesional(nombres, apellidos, cedula, profesion, especialidad, comunidad, tipo);
                lista.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener profesionales: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<Profesional> buscar(String criterio) {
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
