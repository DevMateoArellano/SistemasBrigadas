package utilidades;

import javax.swing.*;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Componente de validación en tiempo real para formularios
 */
public class ValidadorTiempoReal {
    
    private Map<JComponent, ValidacionCampo> validaciones;
    private JLabel lblMensaje;
    private JButton btnEnviar;
    
    public ValidadorTiempoReal(JLabel lblMensaje, JButton btnEnviar) {
        this.lblMensaje = lblMensaje;
        this.btnEnviar = btnEnviar;
        this.validaciones = new HashMap<>();
    }
    
    /**
     * Agrega validación a un campo de texto
     */
    public void agregarValidacion(JTextField campo, String nombreCampo, 
                                 boolean requerido, int longitudMinima, int longitudMaxima) {
        ValidacionCampo validacion = new ValidacionCampo(nombreCampo, requerido, longitudMinima, longitudMaxima);
        validaciones.put(campo, validacion);
        
        campo.getDocument().addDocumentListener(new DocumentListener() {
            public void changedUpdate(DocumentEvent e) { validarCampo(campo); }
            public void removeUpdate(DocumentEvent e) { validarCampo(campo); }
            public void insertUpdate(DocumentEvent e) { validarCampo(campo); }
        });
        
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validarCampo(campo);
            }
        });
    }
    
    /**
     * Agrega validación de email a un campo
     */
    public void agregarValidacionEmail(JTextField campo, String nombreCampo, boolean requerido) {
        ValidacionCampo validacion = new ValidacionCampo(nombreCampo, requerido, 0, 0);
        validacion.setValidacionEmail(true);
        validaciones.put(campo, validacion);
        
        campo.getDocument().addDocumentListener(new DocumentListener() {
            public void changedUpdate(DocumentEvent e) { validarCampo(campo); }
            public void removeUpdate(DocumentEvent e) { validarCampo(campo); }
            public void insertUpdate(DocumentEvent e) { validarCampo(campo); }
        });
        
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validarCampo(campo);
            }
        });
    }
    
    /**
     * Agrega validación de contraseña
     */
    public void agregarValidacionContrasena(JPasswordField campo, String nombreCampo, 
                                           boolean requerido, int longitudMinima) {
        ValidacionCampo validacion = new ValidacionCampo(nombreCampo, requerido, longitudMinima, 0);
        validacion.setValidacionContrasena(true);
        validaciones.put(campo, validacion);
        
        campo.getDocument().addDocumentListener(new DocumentListener() {
            public void changedUpdate(DocumentEvent e) { validarCampo(campo); }
            public void removeUpdate(DocumentEvent e) { validarCampo(campo); }
            public void insertUpdate(DocumentEvent e) { validarCampo(campo); }
        });
        
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validarCampo(campo);
            }
        });
    }
    
    /**
     * Valida un campo específico
     */
    private void validarCampo(JComponent campo) {
        ValidacionCampo validacion = validaciones.get(campo);
        if (validacion == null) return;
        
        String valor = obtenerValorCampo(campo);
        String mensaje = validacion.validar(valor);
        
        if (mensaje == null) {
            // Campo válido
            campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(NotificadorUI.COLOR_EXITO, 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
        } else {
            // Campo inválido
            campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(NotificadorUI.COLOR_ERROR, 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
        }
        
        actualizarMensaje();
        actualizarBotonEnviar();
    }
    
    /**
     * Obtiene el valor de un campo
     */
    private String obtenerValorCampo(JComponent campo) {
        if (campo instanceof JTextField) {
            return ((JTextField) campo).getText();
        } else if (campo instanceof JPasswordField) {
            return new String(((JPasswordField) campo).getPassword());
        }
        return "";
    }
    
    /**
     * Actualiza el mensaje de estado
     */
    private void actualizarMensaje() {
        boolean todosValidos = true;
        StringBuilder mensaje = new StringBuilder();
        
        for (ValidacionCampo validacion : validaciones.values()) {
            if (!validacion.isValido()) {
                todosValidos = false;
                if (mensaje.length() > 0) mensaje.append(", ");
                mensaje.append(validacion.getMensajeError());
            }
        }
        
        if (todosValidos) {
            lblMensaje.setText("Todos los campos son válidos");
            lblMensaje.setForeground(NotificadorUI.COLOR_EXITO);
        } else {
            lblMensaje.setText(mensaje.toString());
            lblMensaje.setForeground(NotificadorUI.COLOR_ERROR);
        }
    }
    
    /**
     * Actualiza el estado del botón enviar
     */
    private void actualizarBotonEnviar() {
        boolean todosValidos = true;
        for (ValidacionCampo validacion : validaciones.values()) {
            if (!validacion.isValido()) {
                todosValidos = false;
                break;
            }
        }
        
        btnEnviar.setEnabled(todosValidos);
    }
    
    /**
     * Valida todos los campos
     */
    public boolean validarTodos() {
        boolean todosValidos = true;
        for (JComponent campo : validaciones.keySet()) {
            validarCampo(campo);
            if (!validaciones.get(campo).isValido()) {
                todosValidos = false;
            }
        }
        return todosValidos;
    }
    
    /**
     * Limpia todas las validaciones
     */
    public void limpiarValidaciones() {
        for (JComponent campo : validaciones.keySet()) {
            campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
        }
        validaciones.clear();
        lblMensaje.setText("");
        btnEnviar.setEnabled(false);
    }
    
    /**
     * Clase interna para manejar la validación de cada campo
     */
    private static class ValidacionCampo {
        private String nombreCampo;
        private boolean requerido;
        private int longitudMinima;
        private int longitudMaxima;
        private boolean validacionEmail;
        private boolean validacionContrasena;
        private String mensajeError;
        private boolean valido;
        
        public ValidacionCampo(String nombreCampo, boolean requerido, int longitudMinima, int longitudMaxima) {
            this.nombreCampo = nombreCampo;
            this.requerido = requerido;
            this.longitudMinima = longitudMinima;
            this.longitudMaxima = longitudMaxima;
            this.validacionEmail = false;
            this.validacionContrasena = false;
            this.valido = false;
        }
        
        public void setValidacionEmail(boolean validacionEmail) {
            this.validacionEmail = validacionEmail;
        }
        
        public void setValidacionContrasena(boolean validacionContrasena) {
            this.validacionContrasena = validacionContrasena;
        }
        
        public String validar(String valor) {
            // Validar campo requerido
            if (requerido && (valor == null || valor.trim().isEmpty())) {
                mensajeError = "El campo '" + nombreCampo + "' es requerido";
                valido = false;
                return mensajeError;
            }
            
            // Si no es requerido y está vacío, es válido
            if (!requerido && (valor == null || valor.trim().isEmpty())) {
                mensajeError = null;
                valido = true;
                return null;
            }
            
            // Validar longitud mínima
            if (longitudMinima > 0 && valor.trim().length() < longitudMinima) {
                mensajeError = "El campo '" + nombreCampo + "' debe tener al menos " + longitudMinima + " caracteres";
                valido = false;
                return mensajeError;
            }
            
            // Validar longitud máxima
            if (longitudMaxima > 0 && valor.trim().length() > longitudMaxima) {
                mensajeError = "El campo '" + nombreCampo + "' debe tener máximo " + longitudMaxima + " caracteres";
                valido = false;
                return mensajeError;
            }
            
            // Validar formato de email
            if (validacionEmail && !validarFormatoEmail(valor)) {
                mensajeError = "El formato del email no es válido";
                valido = false;
                return mensajeError;
            }
            
            // Validar contraseña
            if (validacionContrasena && !validarFormatoContrasena(valor)) {
                mensajeError = "La contraseña debe contener mayúsculas, minúsculas, números y caracteres especiales";
                valido = false;
                return mensajeError;
            }
            
            mensajeError = null;
            valido = true;
            return null;
        }
        
        private boolean validarFormatoEmail(String email) {
            String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
            return Pattern.matches(regex, email);
        }
        
        private boolean validarFormatoContrasena(String contrasena) {
            boolean tieneMayuscula = Pattern.compile("[A-Z]").matcher(contrasena).find();
            boolean tieneMinuscula = Pattern.compile("[a-z]").matcher(contrasena).find();
            boolean tieneNumero = Pattern.compile("[0-9]").matcher(contrasena).find();
            boolean tieneEspecial = Pattern.compile("[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]").matcher(contrasena).find();
            
            return tieneMayuscula && tieneMinuscula && tieneNumero && tieneEspecial;
        }
        
        public boolean isValido() {
            return valido;
        }
        
        public String getMensajeError() {
            return mensajeError;
        }
    }
}
