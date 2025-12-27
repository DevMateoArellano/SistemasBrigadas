package modelo;

import modelo.interfaces.IEntidad;
import modelo.interfaces.IValidacion;

public class Persona implements IEntidad, IValidacion {
    private String cedula;
    private String nombres;
    private String fechaNacimiento;
    private String genero;
    private String nivelInstruccion;
    private String comunidad;
    private String grupoPrioritario;

    public Persona(String cedula, String nombres, String fechaNacimiento, String genero,
                   String nivelInstruccion, String comunidad, String grupoPrioritario) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.nivelInstruccion = nivelInstruccion;
        this.comunidad = comunidad;
        this.grupoPrioritario = grupoPrioritario;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public String getNivelInstruccion() {
        return nivelInstruccion;
    }

    public String getComunidad() {
        return comunidad;
    }

    public String getGrupoPrioritario() {
        return grupoPrioritario;
    }

    @Override
    public String getId() {
        return cedula;
    }
    
    @Override
    public void setId(String id) {
        this.cedula = id;
    }
    
    @Override
    public String getNombre() {
        return nombres;
    }
    
    @Override
    public void setNombre(String nombre) {
        this.nombres = nombre;
    }
    
    @Override
    public String getEstado() {
        return "Activo"; // Por defecto activo
    }
    
    @Override
    public void setEstado(String estado) {
        // No implementado en este modelo
    }
    
    @Override
    public boolean esValidoParaOperacion() {
        return validar();
    }

    @Override
    public boolean validar() {
        return cedula != null && !cedula.trim().isEmpty() &&
               nombres != null && !nombres.trim().isEmpty() &&
               fechaNacimiento != null && !fechaNacimiento.trim().isEmpty() &&
               genero != null && !genero.trim().isEmpty() &&
               nivelInstruccion != null && !nivelInstruccion.trim().isEmpty() &&
               comunidad != null && !comunidad.trim().isEmpty();
    }

    @Override
    public String obtenerErrores() {
        StringBuilder errores = new StringBuilder();
        
        if (cedula == null || cedula.trim().isEmpty()) {
            errores.append("Cédula es requerida\n");
        }
        if (nombres == null || nombres.trim().isEmpty()) {
            errores.append("Nombres son requeridos\n");
        }
        if (fechaNacimiento == null || fechaNacimiento.trim().isEmpty()) {
            errores.append("Fecha de nacimiento es requerida\n");
        }
        if (genero == null || genero.trim().isEmpty()) {
            errores.append("Género es requerido\n");
        }
        if (nivelInstruccion == null || nivelInstruccion.trim().isEmpty()) {
            errores.append("Nivel de instrucción es requerido\n");
        }
        if (comunidad == null || comunidad.trim().isEmpty()) {
            errores.append("Comunidad es requerida\n");
        }
        
        return errores.toString();
    }
}
