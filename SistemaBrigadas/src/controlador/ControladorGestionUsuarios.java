package controlador;

import vista.FrmGestionUsuarios;
import modelo.Usuario;
import modelo.UsuarioDAO;
import utilidades.NotificadorUI;
import utilidades.LoggerAuditoria;
import utilidades.SeguridadUtil;
import utilidades.GeneradorReporteSimple;
import java.util.List;
import java.util.ArrayList;

public class ControladorGestionUsuarios {
    
    private FrmGestionUsuarios vista;
    private UsuarioDAO usuarioDAO;
    
    public ControladorGestionUsuarios(FrmGestionUsuarios vista) {
        this.vista = vista;
        this.usuarioDAO = new UsuarioDAO();
        configurarEventos();
        cargarUsuarios();
    }
    
    private void configurarEventos() {
        vista.btnGuardar.addActionListener(e -> guardarUsuario());
        vista.btnModificar.addActionListener(e -> modificarUsuario());
        vista.btnEliminar.addActionListener(e -> eliminarUsuario());
        vista.btnBuscar.addActionListener(e -> buscarUsuario());
        vista.btnGenerarReporte.addActionListener(e -> generarReporte());
    }
    
    private void guardarUsuario() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            if (!validarContrasenas()) {
                return;
            }
            
            // Verificar si el usuario ya existe
            Usuario usuarioExistente = usuarioDAO.buscarPorId(vista.getUsuario());
            if (usuarioExistente != null) {
                NotificadorUI.mostrarError(vista, "El usuario ya existe en el sistema");
                return;
            }
            
            // Crear nuevo usuario
            String salt = SeguridadUtil.generarSalt();
            String contrasenaEncriptada = SeguridadUtil.encriptarContrasena(vista.getContrasena(), salt);
            
                         Usuario nuevoUsuario = new Usuario(
                 vista.getUsuario(),
                 contrasenaEncriptada,
                 vista.getNombres() + " " + vista.getApellidos(),
                 vista.getRol(),
                 vista.getEmail()
             );
            
            nuevoUsuario.setSalt(salt);
            nuevoUsuario.setActivo("Activo".equals(vista.getEstado()));
            nuevoUsuario.setFechaCreacion(new java.util.Date().toString());
            
            // Insertar en base de datos
            usuarioDAO.insertar(nuevoUsuario);
            
            NotificadorUI.mostrarExito(vista, "Usuario guardado exitosamente");
            LoggerAuditoria.crearEntidad("Administrador", "Usuario", vista.getUsuario());
            
            limpiarFormulario();
            cargarUsuarios();
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al guardar usuario: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Administrador", "ERROR", "Error al guardar usuario: " + e.getMessage());
        }
    }
    
    private void modificarUsuario() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            String usuarioId = vista.getUsuario();
            Usuario usuarioExistente = usuarioDAO.buscarPorId(usuarioId);
            if (usuarioExistente == null) {
                NotificadorUI.mostrarError(vista, "Usuario no encontrado");
                return;
            }
            
                         // Actualizar datos del usuario
             usuarioExistente.setNombres(vista.getNombres());
             usuarioExistente.setApellidos(vista.getApellidos());
             usuarioExistente.setRol(vista.getRol());
             usuarioExistente.setEmail(vista.getEmail());
            usuarioExistente.setActivo("Activo".equals(vista.getEstado()));
            
            // Si se cambió la contraseña, encriptarla
            if (!vista.getContrasena().isEmpty()) {
                if (!validarContrasenas()) {
                    return;
                }
                String salt = SeguridadUtil.generarSalt();
                String contrasenaEncriptada = SeguridadUtil.encriptarContrasena(vista.getContrasena(), salt);
                usuarioExistente.setContrasena(contrasenaEncriptada);
                usuarioExistente.setSalt(salt);
            }
            
            // Actualizar en base de datos
            usuarioDAO.actualizar(usuarioExistente);
            
            NotificadorUI.mostrarExito(vista, "Usuario modificado exitosamente");
            LoggerAuditoria.modificarEntidad("Administrador", "Usuario", usuarioId);
            
            limpiarFormulario();
            cargarUsuarios();
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al modificar usuario: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Administrador", "ERROR", "Error al modificar usuario: " + e.getMessage());
        }
    }
    
    private void eliminarUsuario() {
        try {
            String usuarioId = vista.getUsuario();
            if (usuarioId.isEmpty()) {
                NotificadorUI.mostrarError(vista, "Seleccione un usuario para eliminar");
                return;
            }
            
            // Verificar que no se elimine el usuario administrador principal
            if ("admin".equals(usuarioId)) {
                NotificadorUI.mostrarError(vista, "No se puede eliminar el usuario administrador principal");
                return;
            }
            
            int confirmacion = javax.swing.JOptionPane.showConfirmDialog(vista,
                "¿Está seguro de eliminar el usuario " + usuarioId + "?",
                "Confirmar Eliminación",
                javax.swing.JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
                usuarioDAO.eliminar(usuarioId);
                
                NotificadorUI.mostrarExito(vista, "Usuario eliminado exitosamente");
                LoggerAuditoria.eliminarEntidad("Administrador", "Usuario", usuarioId);
                
                limpiarFormulario();
                cargarUsuarios();
            }
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al eliminar usuario: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Administrador", "ERROR", "Error al eliminar usuario: " + e.getMessage());
        }
    }
    
    private void buscarUsuario() {
        try {
            String usuarioId = vista.getUsuario();
            if (usuarioId.isEmpty()) {
                NotificadorUI.mostrarError(vista, "Ingrese un usuario para buscar");
                return;
            }
            
            Usuario usuario = usuarioDAO.buscarPorId(usuarioId);
            if (usuario != null) {
                // Cargar datos en el formulario
                vista.txtNombres.setText(usuario.getNombres());
                vista.txtApellidos.setText(usuario.getApellidos());
                vista.txtEmail.setText(usuario.getEmail());
                
                // Seleccionar rol
                for (int i = 0; i < vista.cmbRol.getItemCount(); i++) {
                    if (vista.cmbRol.getItemAt(i).equals(usuario.getRol())) {
                        vista.cmbRol.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Seleccionar estado
                for (int i = 0; i < vista.cmbEstado.getItemCount(); i++) {
                    String estado = usuario.isActivo() ? "Activo" : "Inactivo";
                    if (vista.cmbEstado.getItemAt(i).equals(estado)) {
                        vista.cmbEstado.setSelectedIndex(i);
                        break;
                    }
                }
                
                vista.mostrarMensaje("Usuario encontrado: " + usuario.getNombre());
            } else {
                NotificadorUI.mostrarError(vista, "Usuario no encontrado");
                limpiarFormulario();
            }
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al buscar usuario: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Administrador", "ERROR", "Error al buscar usuario: " + e.getMessage());
        }
    }
    
    private void generarReporte() {
        try {
            List<Usuario> usuarios = usuarioDAO.obtenerTodos();
            if (usuarios.isEmpty()) {
                NotificadorUI.mostrarAdvertencia(vista, "No hay usuarios para generar reporte");
                return;
            }
            
            String nombreArchivo = "Reporte_Usuarios_" + System.currentTimeMillis() + ".txt";
            String rutaArchivo = "reportes/" + nombreArchivo;
            
            // Crear directorio si no existe
            java.io.File directorio = new java.io.File("reportes");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }
            
            // Generar reporte simple
            GeneradorReporteSimple.generarReporteGeneral(rutaArchivo);
            
            NotificadorUI.mostrarExito(vista, "Reporte generado: " + nombreArchivo);
            LoggerAuditoria.registrarEvento("Administrador", "REPORTE", "Reporte de usuarios generado: " + nombreArchivo);
            
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al generar reporte: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Administrador", "ERROR", "Error al generar reporte de usuarios: " + e.getMessage());
        }
    }
    
    private void cargarUsuarios() {
        try {
            List<Usuario> usuarios = usuarioDAO.obtenerTodos();
            vista.cargarUsuarios(usuarios);
        } catch (Exception e) {
            NotificadorUI.mostrarError(vista, "Error al cargar usuarios: " + e.getMessage());
            LoggerAuditoria.registrarEvento("Administrador", "ERROR", "Error al cargar usuarios: " + e.getMessage());
        }
    }
    
    private boolean validarFormulario() {
        if (vista.getUsuario().trim().isEmpty()) {
            NotificadorUI.mostrarError(vista, "El nombre de usuario es requerido");
            return false;
        }
                     if (vista.getNombres().trim().isEmpty()) {
                 NotificadorUI.mostrarError(vista, "Los nombres son requeridos");
                 return false;
             }
             if (vista.getApellidos().trim().isEmpty()) {
                 NotificadorUI.mostrarError(vista, "Los apellidos son requeridos");
                 return false;
             }
                     if (vista.getRol() == null || vista.getRol().equals("Seleccione rol")) {
                 NotificadorUI.mostrarError(vista, "El rol es requerido");
                 return false;
             }
             if (vista.getEmail().trim().isEmpty()) {
                 NotificadorUI.mostrarError(vista, "El correo electrónico es requerido");
                 return false;
             }
                 if (!validarFormatoCorreo(vista.getEmail())) {
             NotificadorUI.mostrarError(vista, "El formato del correo electrónico no es válido");
             return false;
         }
        return true;
    }
    
    private boolean validarContrasenas() {
        String contrasena = vista.getContrasena();
        String confirmar = vista.getConfirmarContrasena();
        
        if (contrasena.isEmpty() && confirmar.isEmpty()) {
            // Si no se está cambiando la contraseña, está bien
            return true;
        }
        
        if (contrasena.isEmpty()) {
            NotificadorUI.mostrarError(vista, "La contraseña es requerida");
            return false;
        }
        
        if (confirmar.isEmpty()) {
            NotificadorUI.mostrarError(vista, "Debe confirmar la contraseña");
            return false;
        }
        
        if (!contrasena.equals(confirmar)) {
            NotificadorUI.mostrarError(vista, "Las contraseñas no coinciden");
            return false;
        }
        
        if (!SeguridadUtil.validarFuerzaContrasena(contrasena)) {
            NotificadorUI.mostrarError(vista, "La contraseña debe tener al menos 8 caracteres, incluyendo mayúsculas, minúsculas, números y caracteres especiales");
            return false;
        }
        
        return true;
    }
    
    private boolean validarFormatoCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            return false;
        }
        
        // Regex básico para validación de correo
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return correo.matches(regex);
    }
    
    private void limpiarFormulario() {
        vista.limpiarFormulario();
    }
}
