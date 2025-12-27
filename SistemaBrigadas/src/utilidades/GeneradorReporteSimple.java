package utilidades;

import modelo.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class GeneradorReporteSimple {
    
    public static void generarReporteVisitas(List<Visita> visitas, String rutaArchivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(rutaArchivo))) {
            writer.println("REPORTE DE VISITAS MÉDICAS");
            writer.println("============================");
            writer.println();
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            writer.println("Fecha del reporte: " + sdf.format(new Date()));
            writer.println();
            
            writer.println("ID\tComunidad\tFecha\tTipo\tEstado");
            writer.println("--\t---------\t-----\t----\t------");
            
            for (Visita visita : visitas) {
                writer.printf("%s\t%s\t%s\t%s\t%s%n",
                    visita.getId(),
                    visita.getIdComunidad(),
                    sdf.format(visita.getFechaVisita()),
                    visita.getTipoVisita(),
                    visita.getEstado()
                );
            }
            
            writer.println();
            writer.println("Total de visitas: " + visitas.size());
            
        } catch (IOException e) {
            System.out.println("Error al generar reporte: " + e.getMessage());
        }
    }
    
    public static void generarReporteComunidades(List<Comunidad> comunidades, String rutaArchivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(rutaArchivo))) {
            writer.println("REPORTE DE COMUNIDADES");
            writer.println("=======================");
            writer.println();
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            writer.println("Fecha del reporte: " + sdf.format(new Date()));
            writer.println();
            
            writer.println("ID\tNombre\tUbicación\tTipo\tPoblación");
            writer.println("--\t------\t---------\t----\t---------");
            
            for (Comunidad comunidad : comunidades) {
                writer.printf("%s\t%s\t%s\t%s\t%d%n",
                    comunidad.getId(),
                    comunidad.getNombre(),
                    comunidad.getUbicacion(),
                    comunidad.getTipoComunidad(),
                    comunidad.getPoblacionAproximada()
                );
            }
            
            writer.println();
            writer.println("Total de comunidades: " + comunidades.size());
            
        } catch (IOException e) {
            System.out.println("Error al generar reporte: " + e.getMessage());
        }
    }
    
    public static void generarReporteRegistrosMedicos(List<RegistroMedico> registros, String rutaArchivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(rutaArchivo))) {
            writer.println("REPORTE DE REGISTROS MÉDICOS");
            writer.println("=============================");
            writer.println();
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            writer.println("Fecha del reporte: " + sdf.format(new Date()));
            writer.println();
            
            writer.println("Persona\tEnfermedad\tDiagnóstico\tFecha\tProfesional");
            writer.println("-------\t----------\t-----------\t-----\t-----------");
            
            for (RegistroMedico registro : registros) {
                writer.printf("%s\t%s\t%s\t%s\t%s%n",
                    registro.getCedulaPersona(),
                    registro.getEnfermedad(),
                    registro.getDiagnostico(),
                    registro.getFecha(),
                    registro.getProfesional()
                );
            }
            
            writer.println();
            writer.println("Total de registros: " + registros.size());
            
        } catch (IOException e) {
            System.out.println("Error al generar reporte: " + e.getMessage());
        }
    }
    
    public static void generarReportePersonas(List<Persona> personas, String rutaArchivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(rutaArchivo))) {
            writer.println("REPORTE DE PERSONAS");
            writer.println("===================");
            writer.println();
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            writer.println("Fecha del reporte: " + sdf.format(new Date()));
            writer.println();
            
            writer.println("Cédula\tNombres\tFecha Nacimiento\tGénero\tNivel Instrucción\tComunidad\tGrupo Prioritario");
            writer.println("-------\t--------\t-----------------\t-------\t------------------\t----------\t----------------");
            
            for (Persona persona : personas) {
                writer.printf("%s\t%s\t%s\t%s\t%s\t%s\t%s%n",
                    persona.getCedula(),
                    persona.getNombres(),
                    persona.getFechaNacimiento(),
                    persona.getGenero(),
                    persona.getNivelInstruccion(),
                    persona.getComunidad(),
                    persona.getGrupoPrioritario()
                );
            }
            
            writer.println();
            writer.println("Total de personas: " + personas.size());
            
        } catch (IOException e) {
            System.out.println("Error al generar reporte: " + e.getMessage());
        }
    }
    
    public static void generarReporteGeneral(String rutaArchivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(rutaArchivo))) {
            writer.println("SISTEMA DE BRIGADAS MÉDICAS COMUNITARIAS");
            writer.println("==========================================");
            writer.println();
            
            writer.println("Reporte General del Sistema");
            writer.println("---------------------------");
            writer.println();
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            writer.println("Fecha del reporte: " + sdf.format(new Date()));
            writer.println();
            
            writer.println("Este reporte contiene información general del sistema de brigadas médicas comunitarias.");
            writer.println();
            
            String[] secciones = {
                "• Gestión de Usuarios y Perfiles",
                "• Registro de Comunidades",
                "• Gestión de Personas y Familias",
                "• Control de Profesionales de Salud",
                "• Programación de Visitas Médicas",
                "• Registros Médicos de Pacientes"
            };
            
            for (String seccion : secciones) {
                writer.println(seccion);
            }
            
            writer.println();
            writer.println("El sistema está diseñado para facilitar la gestión integral de las brigadas médicas comunitarias.");
            
        } catch (IOException e) {
            System.out.println("Error al generar reporte: " + e.getMessage());
        }
    }
}
