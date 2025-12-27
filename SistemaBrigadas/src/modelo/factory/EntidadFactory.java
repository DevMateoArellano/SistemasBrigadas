package modelo.factory;

import modelo.*;
import java.util.Date;
import java.util.List;

public class EntidadFactory {
    
    public static Usuario crearUsuario(String usuario, String contrasena, String nombre, String perfil, String correo) {
        return new Usuario(usuario, contrasena, nombre, perfil, correo);
    }
    
    public static Persona crearPersona(String cedula, String nombres, String fechaNacimiento, 
                                     String genero, String nivelInstruccion, String comunidad, String grupoPrioritario) {
        return new Persona(cedula, nombres, fechaNacimiento, genero, nivelInstruccion, comunidad, grupoPrioritario);
    }
    
    public static Familia crearFamilia(String id, String apellidoPrincipal, int numeroMiembros, String tipoVivienda, 
                                     String estadoEconomico, String telefono, String direccion, String observaciones) {
        return new Familia(id, apellidoPrincipal, numeroMiembros, tipoVivienda, estadoEconomico, telefono, direccion, observaciones);
    }
    
    public static Profesional crearProfesional(String nombre, String cedula, String profesion, 
                                             String especialidad, String comunidad, String tipo) {
        return new Profesional(nombre, cedula, profesion, especialidad, comunidad, tipo, "");
    }
    
    public static RegistroMedico crearRegistroMedico(String cedulaPersona, String enfermedad, 
                                                    String diagnostico, String observaciones, String fecha, String profesional) {
        return new RegistroMedico(cedulaPersona, enfermedad, diagnostico, observaciones, fecha, profesional);
    }
    
    public static Comunidad crearComunidad(String id, String nombre, String ubicacion, 
                                         String tipoComunidad, int poblacionAproximada, String caracteristicas) {
        return new Comunidad(id, nombre, ubicacion, tipoComunidad, poblacionAproximada, caracteristicas);
    }
    
    public static Visita crearVisita(String id, String idComunidad, Date fechaVisita, 
                                    String tipoVisita, List<String> idProfesionales, String observaciones) {
        return new Visita(id, idComunidad, fechaVisita, tipoVisita, idProfesionales, observaciones);
    }
}
