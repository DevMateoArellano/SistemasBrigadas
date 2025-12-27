
package modelo;

import modelo.interfaces.IEntidad;
import modelo.interfaces.IValidacion;

public class Usuario implements IEntidad, IValidacion {
    private String id;           // MongoDB _id
    private String usuario;
    private String contrasena;
    private String nombre;
    private String perfil;
    private String correo;
    private String salt;
    private boolean activo;
    private String fechaCreacion;

    public Usuario(String usuario, String contrasena, String nombre, String perfil) {
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.nombre = nombre;
        this.perfil = perfil;
        this.activo = true;
    }

    public Usuario(String usuario, String contrasena, String nombre, String perfil, String correo) {
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.nombre = nombre;
        this.perfil = perfil;
        this.correo = correo;
        this.activo = true;
    }
    
    public Usuario(String id, String usuario, String contrasena, String nombre, String perfil, String correo, String salt, boolean activo, String fechaCreacion) {
        this.id = id;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.nombre = nombre;
        this.perfil = perfil;
        this.correo = correo;
        this.salt = salt;
        this.activo = activo;
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuario() { 
        return usuario; 
    }
    public void setUsuario(String usuario) { 
        this.usuario = usuario; 
    }

    public String getContrasena() { 
        return contrasena; 
    }
    public void setContrasena(String contrasena) { 
        this.contrasena = contrasena; 
    }

    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getPerfil() { 
        return perfil; 
    }
    public void setPerfil(String perfil) { 
        this.perfil = perfil; 
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public String getSalt() {
        return salt;
    }
    
    public void setSalt(String salt) {
        this.salt = salt;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    public String getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getMongoId() {
        return id;
    }
    
    public void setMongoId(String id) {
        this.id = id;
    }
    
    @Override
    public String getId() {
        return usuario;
    }
    
    @Override
    public void setId(String id) {
        this.usuario = id;
    }
    
    // Los métodos getNombre y setNombre ya están implementados arriba
    
    @Override
    public String getEstado() {
        return activo ? "Activo" : "Inactivo";
    }
    
    @Override
    public void setEstado(String estado) {
        this.activo = "Activo".equals(estado);
    }
    
    @Override
    public boolean esValidoParaOperacion() {
        return validar() && activo;
    }

    @Override
    public boolean validar() {
        return usuario != null && !usuario.trim().isEmpty() &&
               contrasena != null && !contrasena.trim().isEmpty() &&
               nombre != null && !nombre.trim().isEmpty() &&
               perfil != null && !perfil.trim().isEmpty();
    }

    @Override
    public String obtenerErrores() {
        StringBuilder errores = new StringBuilder();
        
        if (usuario == null || usuario.trim().isEmpty()) {
            errores.append("Usuario es requerido\n");
        }
        if (contrasena == null || contrasena.trim().isEmpty()) {
            errores.append("Contraseña es requerida\n");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            errores.append("Nombre es requerido\n");
        }
        if (perfil == null || perfil.trim().isEmpty()) {
            errores.append("Perfil es requerido\n");
        }
        
        return errores.toString();
    }
    
    // Métodos adicionales necesarios para la vista
    public String getCedula() {
        return usuario; // Usar usuario como cédula
    }
    
    public void setCedula(String cedula) {
        this.usuario = cedula;
    }
    
    public String getNombres() {
        return nombre;
    }
    
    public void setNombres(String nombres) {
        this.nombre = nombres;
    }
    
    public String getApellidos() {
        return nombre; // Por ahora usar nombre como apellidos
    }
    
    public void setApellidos(String apellidos) {
        this.nombre = apellidos;
    }
    
    public String getEmail() {
        return correo;
    }
    
    public void setEmail(String email) {
        this.correo = email;
    }
    
    public String getRol() {
        return perfil;
    }
    
    public void setRol(String rol) {
        this.perfil = rol;
    }
}
