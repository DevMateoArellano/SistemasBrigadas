
package modelo;

import com.mongodb.BasicDBObject;
import com.mongodb.DBCursor;
import com.mongodb.DBObject;
import java.util.ArrayList;
import java.util.List;
import modelo.interfaces.IDAO;

public class UsuarioDAO implements IDAO<Usuario> {
    private Conexion conexion;
    private com.mongodb.DBCollection coleccion;

    public UsuarioDAO() {
        conexion = new Conexion();
        coleccion = conexion.baseDatos.getCollection("usuarios");
    }

    @Override
    public void insertar(Usuario u) {
        if (!u.validar()) {
            System.out.println("Error de validación: " + u.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject doc = new BasicDBObject();
            doc.put("usuario", u.getUsuario());
            doc.put("contrasena", u.getContrasena());
            doc.put("nombre", u.getNombre());
            doc.put("perfil", u.getPerfil());
            doc.put("correo", u.getCorreo());
            doc.put("salt", u.getSalt());
            doc.put("activo", true);
            doc.put("fechaCreacion", new java.util.Date());

            coleccion.insert(doc);
        } catch (Exception e) {
            System.out.println("Error al insertar usuario: " + e.getMessage());
        }
    }

    @Override
    public Usuario buscarPorId(String id) {
        return buscarUsuarioPorNombre(id);
    }

    public Usuario validarLogin(String usuario, String contrasena) {
        try {
            BasicDBObject consulta = new BasicDBObject();
            consulta.put("usuario", usuario);

            DBObject resultado = coleccion.findOne(consulta);
            if (resultado != null) {
                String contrasenaAlmacenada = (String) resultado.get("contrasena");
                String salt = (String) resultado.get("salt");
                String nombre = (String) resultado.get("nombre");
                String perfil = (String) resultado.get("perfil");
                String correo = (String) resultado.get("correo");
                
                // Verificar contraseña encriptada
                if (utilidades.SeguridadUtil.verificarContrasena(contrasena, contrasenaAlmacenada, salt)) {
                    Usuario u = new Usuario(usuario, contrasenaAlmacenada, nombre, perfil, correo);
                    u.setSalt(salt);
                    return u;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al validar login: " + e.getMessage());
        }
        return null;
    }
    
    public Usuario buscarUsuarioPorNombre(String nombre) {
        try {
            BasicDBObject consulta = new BasicDBObject("nombre", nombre);
            DBObject resultado = coleccion.findOne(consulta);

            if (resultado != null) {
                String usuario = (String) resultado.get("usuario");
                String contrasena = (String) resultado.get("contrasena");
                String correo = (String) resultado.get("correo");
                String perfil = (String) resultado.get("perfil");
                return new Usuario(usuario, contrasena, nombre, perfil, correo);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar usuario: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actualizar(Usuario u) {
        if (!u.validar()) {
            System.out.println("Error de validación: " + u.obtenerErrores());
            return;
        }
        
        try {
            BasicDBObject filtro = new BasicDBObject("nombre", u.getNombre());
            BasicDBObject nuevosDatos = new BasicDBObject();
            nuevosDatos.put("usuario", u.getUsuario());
            nuevosDatos.put("contrasena", u.getContrasena());
            nuevosDatos.put("correo", u.getCorreo());
            nuevosDatos.put("perfil", u.getPerfil());

            BasicDBObject update = new BasicDBObject("$set", nuevosDatos);
            conexion.getColeccion("usuarios").update(filtro, update);
        } catch (Exception e) {
            System.out.println("Error al modificar usuario: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("nombre", id);
            conexion.getColeccion("usuarios").remove(consulta);
        } catch (Exception e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }
    }

    @Override
    public List<Usuario> obtenerTodos() {
        List<Usuario> lista = new ArrayList<>();
        try {
            DBCursor cursor = conexion.getColeccion("usuarios").find();
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String usuario = (String) obj.get("usuario");
                String contrasena = (String) obj.get("contrasena");
                String nombre = (String) obj.get("nombre");
                String perfil = (String) obj.get("perfil");

                Usuario u = new Usuario(usuario, contrasena, nombre, perfil);
                lista.add(u);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener usuarios: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public List<Usuario> buscar(String criterio) {
        List<Usuario> lista = new ArrayList<>();
        try {
            BasicDBObject consulta = new BasicDBObject("$or", 
                java.util.Arrays.asList(
                    new BasicDBObject("cedula", new BasicDBObject("$regex", criterio)),
                    new BasicDBObject("nombres", new BasicDBObject("$regex", criterio)),
                    new BasicDBObject("apellidos", new BasicDBObject("$regex", criterio))
                )
            );
            
            DBCursor cursor = coleccion.find(consulta);
            while (cursor.hasNext()) {
                DBObject obj = cursor.next();
                String id = (String) obj.get("id");
                String cedula = (String) obj.get("cedula");
                String nombres = (String) obj.get("nombres");
                String apellidos = (String) obj.get("apellidos");
                String email = (String) obj.get("email");
                String rol = (String) obj.get("rol");
                String estado = (String) obj.get("estado");

                Usuario u = new Usuario(cedula, "", nombres, rol, email);
                lista.add(u);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar usuarios: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public boolean existe(String id) {
        try {
            BasicDBObject consulta = new BasicDBObject("id", id);
            return coleccion.findOne(consulta) != null;
        } catch (Exception e) {
            System.out.println("Error al verificar existencia de usuario: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public int contar() {
        try {
            return (int) coleccion.count();
        } catch (Exception e) {
            System.out.println("Error al contar usuarios: " + e.getMessage());
            return 0;
        }
    }
}
