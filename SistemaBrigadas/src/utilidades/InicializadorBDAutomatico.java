package utilidades;

import modelo.Usuario;
import modelo.UsuarioDAO;
import modelo.Comunidad;
import modelo.ComunidadDAO;
import java.util.List;

/**
 * Clase para inicializar automáticamente la base de datos
 * Crea un usuario administrador por defecto si no existe
 */
public class InicializadorBDAutomatico {
    
    private static final String ADMIN_USUARIO = "admin";
    private static final String ADMIN_CONTRASENA = "Admin123!";
    private static final String ADMIN_NOMBRE = "Administrador del Sistema";
    private static final String ADMIN_CORREO = "admin@sistemabrigadas.com";
    private static final String ADMIN_PERFIL = "Administrador";
    
    /**
     * Inicializa la base de datos con datos por defecto
     */
    public static void inicializarBaseDatos() {
        try {
            System.out.println("Inicializando base de datos...");
            
            // Verificar si existe el usuario administrador
            if (!existeUsuarioAdministrador()) {
                crearUsuarioAdministrador();
                System.out.println("Usuario administrador creado exitosamente");
            } else {
                System.out.println("Usuario administrador ya existe");
            }
            
            // Verificar si existen comunidades
            if (!existenComunidades()) {
                crearComunidadesPorDefecto();
                System.out.println("Comunidades por defecto creadas");
            }
            
            System.out.println("Base de datos inicializada correctamente");
            
        } catch (Exception e) {
            System.err.println("Error al inicializar base de datos: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Verifica si existe el usuario administrador
     */
    private static boolean existeUsuarioAdministrador() {
        try {
            UsuarioDAO dao = new UsuarioDAO();
            Usuario admin = dao.buscarUsuarioPorNombre(ADMIN_USUARIO);
            return admin != null;
        } catch (Exception e) {
            System.err.println("Error al verificar usuario administrador: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Crea el usuario administrador por defecto
     */
    private static void crearUsuarioAdministrador() {
        try {
            UsuarioDAO dao = new UsuarioDAO();
            
            // Generar salt y encriptar contraseña
            String salt = SeguridadUtil.generarSalt();
            String contrasenaEncriptada = SeguridadUtil.encriptarContrasena(ADMIN_CONTRASENA, salt);
            
            // Crear usuario administrador
            Usuario admin = new Usuario(
                ADMIN_USUARIO,
                contrasenaEncriptada,
                ADMIN_NOMBRE,
                ADMIN_PERFIL,
                ADMIN_CORREO
            );
            
            // Agregar salt
            admin.setSalt(salt);
            
            // Insertar en base de datos
            dao.insertar(admin);
            
            System.out.println("Usuario administrador creado:");
            System.out.println("  Usuario: " + ADMIN_USUARIO);
            System.out.println("  Contraseña: " + ADMIN_CONTRASENA);
            System.out.println("  Perfil: " + ADMIN_PERFIL);
            
        } catch (Exception e) {
            System.err.println("Error al crear usuario administrador: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Verifica si existen comunidades en la base de datos
     */
    private static boolean existenComunidades() {
        try {
            ComunidadDAO dao = new ComunidadDAO();
            List<Comunidad> comunidades = dao.obtenerTodos();
            return !comunidades.isEmpty();
        } catch (Exception e) {
            System.err.println("Error al verificar comunidades: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Crea comunidades por defecto
     */
    private static void crearComunidadesPorDefecto() {
        try {
            ComunidadDAO dao = new ComunidadDAO();
            
            // Crear algunas comunidades de ejemplo
            Comunidad comunidad1 = new Comunidad(
                "COM001", 
                "San José de los Altos", 
                "Zona rural, 15 km al norte del centro", 
                "Rural", 
                250, 
                "Comunidad agrícola con acceso limitado a servicios médicos"
            );
            
            Comunidad comunidad2 = new Comunidad(
                "COM002", 
                "Villa Esperanza", 
                "Zona urbana marginal, sector este", 
                "Urbana", 
                1800, 
                "Comunidad con alta densidad poblacional y necesidades básicas"
            );
            
            Comunidad comunidad3 = new Comunidad(
                "COM003", 
                "El Paraíso", 
                "Zona costera, 8 km de la playa", 
                "Costera", 
                320, 
                "Comunidad pesquera con acceso a servicios básicos"
            );
            
            // Insertar comunidades
            dao.insertar(comunidad1);
            dao.insertar(comunidad2);
            dao.insertar(comunidad3);
            
            System.out.println("Comunidades creadas: " + comunidad1.getNombre() + ", " + 
                             comunidad2.getNombre() + ", " + comunidad3.getNombre());
            
        } catch (Exception e) {
            System.err.println("Error al crear comunidades por defecto: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Método principal para pruebas
     */
    public static void main(String[] args) {
        inicializarBaseDatos();
    }
}
