package utilidades;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggerAuditoria {
    
    private static final String ARCHIVO_LOG = "logs/auditoria_sistema.log";
    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    
    static {
        // Crear directorio de logs si no existe
        File directorio = new File("logs");
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
    }
    
    /**
     * Registra un evento de auditoría
     */
    public static void registrarEvento(String usuario, String accion, String detalles) {
        try (FileWriter fw = new FileWriter(ARCHIVO_LOG, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            
            String timestamp = SDF.format(new Date());
            String logEntry = String.format("[%s] Usuario: %s | Acción: %s | Detalles: %s%n", 
                timestamp, usuario, accion, detalles);
            
            out.print(logEntry);
            
        } catch (IOException e) {
            System.err.println("Error al escribir log: " + e.getMessage());
        }
    }
    
    /**
     * Registra inicio de sesión
     */
    public static void loginExitoso(String usuario, String perfil) {
        registrarEvento(usuario, "LOGIN_EXITOSO", "Perfil: " + perfil);
    }
    
    /**
     * Registra intento de login fallido
     */
    public static void loginFallido(String usuario, String motivo) {
        registrarEvento(usuario, "LOGIN_FALLIDO", "Motivo: " + motivo);
    }
    
    /**
     * Registra cierre de sesión
     */
    public static void logout(String usuario) {
        registrarEvento(usuario, "LOGOUT", "Sesión cerrada");
    }
    
    /**
     * Registra creación de entidad
     */
    public static void crearEntidad(String usuario, String tipoEntidad, String id) {
        registrarEvento(usuario, "CREAR_" + tipoEntidad.toUpperCase(), "ID: " + id);
    }
    
    /**
     * Registra modificación de entidad
     */
    public static void modificarEntidad(String usuario, String tipoEntidad, String id) {
        registrarEvento(usuario, "MODIFICAR_" + tipoEntidad.toUpperCase(), "ID: " + id);
    }
    
    /**
     * Registra eliminación de entidad
     */
    public static void eliminarEntidad(String usuario, String tipoEntidad, String id) {
        registrarEvento(usuario, "ELIMINAR_" + tipoEntidad.toUpperCase(), "ID: " + id);
    }
    
    /**
     * Registra cambio de rol
     */
    public static void cambioRol(String usuarioAdmin, String usuarioModificado, String nuevoRol) {
        registrarEvento(usuarioAdmin, "CAMBIO_ROL", 
            "Usuario: " + usuarioModificado + " | Nuevo rol: " + nuevoRol);
    }
    
    /**
     * Registra acceso denegado
     */
    public static void accesoDenegado(String usuario, String recurso, String motivo) {
        registrarEvento(usuario, "ACCESO_DENEGADO", 
            "Recurso: " + recurso + " | Motivo: " + motivo);
    }
}
