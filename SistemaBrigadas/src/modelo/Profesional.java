
package modelo;

import modelo.interfaces.IEntidad;
import modelo.interfaces.IValidacion;

public class Profesional implements IEntidad, IValidacion {
    
    private String nombres;
    private String apellidos;
    private String cedula;
    private String profesion;
    private String especialidad;
    private String comunidad;
    private String tipo;
    private String telefono;
    private String correo;
    private String experiencia;
    private String observaciones;
    private String estado;
    private String nivelEducativo;

    public Profesional(String nombres, String apellidos, String cedula, String profesion, String especialidad, String comunidad, String tipo) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.profesion = profesion;
        this.especialidad = especialidad;
        this.comunidad = comunidad;
        this.tipo = tipo;
        this.telefono = "";
        this.correo = "";
        this.experiencia = "";
        this.observaciones = "";
        this.estado = "Activo";
        this.nivelEducativo = "Universitario";
    }

    // Constructor por defecto
    public Profesional() {
        this.estado = "Activo";
        this.nivelEducativo = "Universitario";
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    // Método de compatibilidad
    public String getNombre() {
        return nombres + " " + apellidos;
    }

    public void setNombre(String nombre) {
        String[] partes = nombre.split(" ", 2);
        this.nombres = partes[0];
        this.apellidos = partes.length > 1 ? partes[1] : "";
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getComunidad() {
        return comunidad;
    }

    public void setComunidad(String comunidad) {
        this.comunidad = comunidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public String getEmail() {
        return correo; // Para compatibilidad, email y correo son el mismo campo
    }
    
    public void setEmail(String email) {
        this.correo = email; // Para compatibilidad, email y correo son el mismo campo
    }

    public String getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }
    
    public int getAniosExperiencia() {
        try {
            return Integer.parseInt(experiencia);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    public void setAniosExperiencia(int anios) {
        this.experiencia = String.valueOf(anios);
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(String nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    @Override
    public String getId() {
        return cedula;
    }

    @Override
    public boolean validar() {
        return nombres != null && !nombres.trim().isEmpty() &&
               apellidos != null && !apellidos.trim().isEmpty() &&
               cedula != null && !cedula.trim().isEmpty() &&
               profesion != null && !profesion.trim().isEmpty() &&
               especialidad != null && !especialidad.trim().isEmpty() &&
               comunidad != null && !comunidad.trim().isEmpty() &&
               tipo != null && !tipo.trim().isEmpty();
    }

    @Override
    public String obtenerErrores() {
        StringBuilder errores = new StringBuilder();
        
        if (nombres == null || nombres.trim().isEmpty()) {
            errores.append("Nombres son requeridos\n");
        }
        if (apellidos == null || apellidos.trim().isEmpty()) {
            errores.append("Apellidos son requeridos\n");
        }
        if (cedula == null || cedula.trim().isEmpty()) {
            errores.append("Cédula es requerida\n");
        }
        if (profesion == null || profesion.trim().isEmpty()) {
            errores.append("Profesión es requerida\n");
        }
        if (especialidad == null || especialidad.trim().isEmpty()) {
            errores.append("Especialidad es requerida\n");
        }
        if (comunidad == null || comunidad.trim().isEmpty()) {
            errores.append("Comunidad es requerida\n");
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            errores.append("Tipo es requerido\n");
        }
        
        return errores.toString();
    }

    @Override
    public void setId(String id) {
        this.cedula = id; // Usar cédula como ID
    }

    @Override
    public boolean esValidoParaOperacion() {
        return validar();
    }
}
