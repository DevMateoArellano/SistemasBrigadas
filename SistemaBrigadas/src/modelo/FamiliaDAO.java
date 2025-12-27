package modelo;

import com.mongodb.*;
import java.util.ArrayList;
import java.util.List;
import modelo.interfaces.IDAO;

public class FamiliaDAO implements IDAO<Familia> {
    private DBCollection coleccion;

    public FamiliaDAO() {
        Conexion conexion = new Conexion();
        coleccion = conexion.baseDatos.getCollection("familias");
    }

    @Override
    public void insertar(Familia f) {
        if (!f.validar()) {
            System.out.println("Error de validación: " + f.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject doc = new BasicDBObject();
            doc.put("id", f.getId());
            doc.put("apellidoPrincipal", f.getApellidoPrincipal());
            doc.put("numeroMiembros", f.getNumeroMiembros());
            doc.put("tipoVivienda", f.getTipoVivienda());
            doc.put("estadoEconomico", f.getEstadoEconomico());
            doc.put("telefono", f.getTelefono());
            doc.put("direccion", f.getDireccion());
            doc.put("observaciones", f.getObservaciones());

            coleccion.insert(doc);
        } catch (Exception e) {
            System.out.println("Error al insertar familia: " + e.getMessage());
        }
    }

    @Override
    public Familia buscarPorId(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            DBObject resultado = coleccion.findOne(consulta);

            if (resultado != null) {
                String apellidoPrincipal = (String) resultado.get("apellidoPrincipal");
                Integer numeroMiembros = (Integer) resultado.get("numeroMiembros");
                String tipoVivienda = (String) resultado.get("tipoVivienda");
                String estadoEconomico = (String) resultado.get("estadoEconomico");
                String telefono = (String) resultado.get("telefono");
                String direccion = (String) resultado.get("direccion");
                String observaciones = (String) resultado.get("observaciones");
                
                return new Familia(id, apellidoPrincipal, numeroMiembros, tipoVivienda, 
                                 estadoEconomico, telefono, direccion, observaciones);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar familia: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actualizar(Familia f) {
        if (!f.validar()) {
            System.out.println("Error de validación: " + f.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject filtro = new BasicDBObject("id", f.getId());
            BasicDBObject nuevosDatos = new BasicDBObject();
            nuevosDatos.put("apellidoPrincipal", f.getApellidoPrincipal());
            nuevosDatos.put("numeroMiembros", f.getNumeroMiembros());
            nuevosDatos.put("tipoVivienda", f.getTipoVivienda());
            nuevosDatos.put("estadoEconomico", f.getEstadoEconomico());
            nuevosDatos.put("telefono", f.getTelefono());
            nuevosDatos.put("direccion", f.getDireccion());
            nuevosDatos.put("observaciones", f.getObservaciones());

            BasicDBObject update = new BasicDBObject("$set", nuevosDatos);
            coleccion.update(filtro, update);
        } catch (Exception e) {
            System.out.println("Error al modificar familia: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            coleccion.remove(consulta);
        } catch (Exception e) {
            System.out.println("Error al eliminar familia: " + e.getMessage());
        }
    }

    @Override
    public List<Familia> obtenerTodos() {
        List<Familia> lista = new ArrayList<>();
        try {
            DBCursor cursor = coleccion.find();
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String id = (String) obj.get("id");
                String apellidoPrincipal = (String) obj.get("apellidoPrincipal");
                Integer numeroMiembros = (Integer) obj.get("numeroMiembros");
                String tipoVivienda = (String) obj.get("tipoVivienda");
                String estadoEconomico = (String) obj.get("estadoEconomico");
                String telefono = (String) obj.get("telefono");
                String direccion = (String) obj.get("direccion");
                String observaciones = (String) obj.get("observaciones");

                Familia f = new Familia(id, apellidoPrincipal, numeroMiembros, tipoVivienda, 
                                      estadoEconomico, telefono, direccion, observaciones);
                lista.add(f);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener familias: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public List<Familia> buscar(String criterio) {
        List<Familia> lista = new ArrayList<>();
        try {
            BasicDBObject consulta = new BasicDBObject("$or", 
                java.util.Arrays.asList(
                    new BasicDBObject("apellidoPrincipal", new BasicDBObject("$regex", criterio)),
                    new BasicDBObject("direccion", new BasicDBObject("$regex", criterio))
                )
            );
            
            DBCursor cursor = coleccion.find(consulta);
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String id = (String) obj.get("id");
                String apellidoPrincipal = (String) obj.get("apellidoPrincipal");
                Integer numeroMiembros = (Integer) obj.get("numeroMiembros");
                String tipoVivienda = (String) obj.get("tipoVivienda");
                String estadoEconomico = (String) obj.get("estadoEconomico");
                String telefono = (String) obj.get("telefono");
                String direccion = (String) obj.get("direccion");
                String observaciones = (String) obj.get("observaciones");

                Familia f = new Familia(id, apellidoPrincipal, numeroMiembros, tipoVivienda, 
                                      estadoEconomico, telefono, direccion, observaciones);
                lista.add(f);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar familias: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public boolean existe(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            return coleccion.findOne(consulta) != null;
        } catch (Exception e) {
            System.out.println("Error al verificar existencia de familia: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public int contar() {
        try {
            return (int) coleccion.count();
        } catch (Exception e) {
            System.out.println("Error al contar familias: " + e.getMessage());
            return 0;
        }
    }
}
