package utilidades;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class SeguridadUtil {
    
    private static final String ALGORITMO_HASH = "SHA-256";
    private static final SecureRandom RANDOM = new SecureRandom();
    
    /**
     * Genera un salt aleatorio para la contraseña
     */
    public static String generarSalt() {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
    
    /**
     * Encripta una contraseña con salt usando SHA-256
     */
    public static String encriptarContrasena(String contrasena, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance(ALGORITMO_HASH);
            md.update(salt.getBytes());
            byte[] bytes = md.digest(contrasena.getBytes());
            return Base64.getEncoder().encodeToString(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al encriptar contraseña", e);
        }
    }
    
    /**
     * Verifica si una contraseña coincide con su hash encriptado
     */
    public static boolean verificarContrasena(String contrasena, String hash, String salt) {
        String hashCalculado = encriptarContrasena(contrasena, salt);
        return hashCalculado.equals(hash);
    }
    
    /**
     * Valida la fuerza de una contraseña
     */
    public static boolean validarFuerzaContrasena(String contrasena) {
        if (contrasena == null || contrasena.length() < 8) {
            return false;
        }
        
        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;
        boolean tieneCaracterEspecial = false;
        
        for (char c : contrasena.toCharArray()) {
            if (Character.isUpperCase(c)) tieneMayuscula = true;
            if (Character.isLowerCase(c)) tieneMinuscula = true;
            if (Character.isDigit(c)) tieneNumero = true;
            if (!Character.isLetterOrDigit(c)) tieneCaracterEspecial = true;
        }
        
        return tieneMayuscula && tieneMinuscula && tieneNumero && tieneCaracterEspecial;
    }
    
    /**
     * Sanitiza un input para prevenir inyección
     */
    public static String sanitizarInput(String input) {
        if (input == null) return null;
        
        // Eliminar caracteres peligrosos
        return input.replaceAll("[<>\"'&;]", "")
                   .replaceAll("javascript:", "")
                   .replaceAll("on\\w+\\s*=", "")
                   .trim();
    }
    
    /**
     * Valida formato de correo electrónico
     */
    public static boolean validarCorreo(String correo) {
        if (correo == null) return false;
        
        // Regex más estricto para validación de correo
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return correo.matches(regex);
    }
}
