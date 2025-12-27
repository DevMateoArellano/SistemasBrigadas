package utilidades;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import modelo.*;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Date;

public class GeneradorReportePDF {
    
    private static final Font FONT_TITULO = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
    private static final Font FONT_SUBTITULO = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
    private static final Font FONT_NORMAL = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);
    private static final Font FONT_HEADER = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD);
    
    public static void generarReporteComunidades(List<Comunidad> comunidades, String rutaArchivo) {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(rutaArchivo));
            document.open();
            
            // Título
            Paragraph titulo = new Paragraph("REPORTE DE COMUNIDADES", FONT_TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);
            document.add(new Paragraph(" "));
            
            // Fecha
            Paragraph fecha = new Paragraph("Fecha: " + new Date().toString(), FONT_NORMAL);
            fecha.setAlignment(Element.ALIGN_RIGHT);
            document.add(fecha);
            document.add(new Paragraph(" "));
            
            // Tabla
            PdfPTable tabla = new PdfPTable(6);
            tabla.setWidthPercentage(100);
            
            // Headers
            String[] headers = {"Código", "Nombre", "Dirección", "Tipo", "Población", "Estado"};
            for (String header : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(header, FONT_HEADER));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                tabla.addCell(cell);
            }
            
            // Datos
            for (Comunidad comunidad : comunidades) {
                tabla.addCell(new PdfPCell(new Phrase(comunidad.getCodigo(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(comunidad.getNombre(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(comunidad.getDireccion(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(comunidad.getTipoComunidad(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(String.valueOf(comunidad.getPoblacionAproximada()), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(comunidad.getEstado(), FONT_NORMAL)));
            }
            
            document.add(tabla);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Total de comunidades: " + comunidades.size(), FONT_SUBTITULO));
            
            document.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void generarReportePersonas(List<Persona> personas, String rutaArchivo) {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(rutaArchivo));
            document.open();
            
            // Título
            Paragraph titulo = new Paragraph("REPORTE DE PERSONAS", FONT_TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);
            document.add(new Paragraph(" "));
            
            // Fecha
            Paragraph fecha = new Paragraph("Fecha: " + new Date().toString(), FONT_NORMAL);
            fecha.setAlignment(Element.ALIGN_RIGHT);
            document.add(fecha);
            document.add(new Paragraph(" "));
            
            // Tabla
            PdfPTable tabla = new PdfPTable(7);
            tabla.setWidthPercentage(100);
            
            // Headers
            String[] headers = {"Cédula", "Nombres", "Fecha Nac.", "Género", "Nivel Inst.", "Comunidad", "Grupo Prior."};
            for (String header : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(header, FONT_HEADER));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                tabla.addCell(cell);
            }
            
            // Datos
            for (Persona persona : personas) {
                tabla.addCell(new PdfPCell(new Phrase(persona.getCedula(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(persona.getNombres(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(persona.getFechaNacimiento(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(persona.getGenero(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(persona.getNivelInstruccion(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(persona.getComunidad(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(persona.getGrupoPrioritario(), FONT_NORMAL)));
            }
            
            document.add(tabla);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Total de personas: " + personas.size(), FONT_SUBTITULO));
            
            document.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void generarReporteProfesionales(List<Profesional> profesionales, String rutaArchivo) {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(rutaArchivo));
            document.open();
            
            // Título
            Paragraph titulo = new Paragraph("REPORTE DE PROFESIONALES", FONT_TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);
            document.add(new Paragraph(" "));
            
            // Fecha
            Paragraph fecha = new Paragraph("Fecha: " + new Date().toString(), FONT_NORMAL);
            fecha.setAlignment(Element.ALIGN_RIGHT);
            document.add(fecha);
            document.add(new Paragraph(" "));
            
            // Tabla
            PdfPTable tabla = new PdfPTable(8);
            tabla.setWidthPercentage(100);
            
            // Headers
            String[] headers = {"Cédula", "Nombres", "Apellidos", "Especialidad", "Tipo", "Teléfono", "Correo", "Estado"};
            for (String header : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(header, FONT_HEADER));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                tabla.addCell(cell);
            }
            
            // Datos
            for (Profesional profesional : profesionales) {
                tabla.addCell(new PdfPCell(new Phrase(profesional.getCedula(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(profesional.getNombres(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(profesional.getApellidos(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(profesional.getEspecialidad(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(profesional.getTipo(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(profesional.getTelefono(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(profesional.getCorreo(), FONT_NORMAL)));
                tabla.addCell(new PdfPCell(new Phrase(profesional.getEstado(), FONT_NORMAL)));
            }
            
            document.add(tabla);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Total de profesionales: " + profesionales.size(), FONT_SUBTITULO));
            
            document.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void generarReporteGeneral(String rutaArchivo) {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(rutaArchivo));
            document.open();
            
            // Título
            Paragraph titulo = new Paragraph("REPORTE GENERAL DEL SISTEMA", FONT_TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);
            document.add(new Paragraph(" "));
            
            // Fecha
            Paragraph fecha = new Paragraph("Fecha: " + new Date().toString(), FONT_NORMAL);
            fecha.setAlignment(Element.ALIGN_RIGHT);
            document.add(fecha);
            document.add(new Paragraph(" "));
            
            // Información del sistema
            document.add(new Paragraph("Sistema de Brigadas Médicas Comunitarias", FONT_SUBTITULO));
            document.add(new Paragraph("Este reporte contiene información general del sistema.", FONT_NORMAL));
            document.add(new Paragraph(" "));
            
            // Estadísticas (ejemplo)
            document.add(new Paragraph("ESTADÍSTICAS DEL SISTEMA:", FONT_SUBTITULO));
            document.add(new Paragraph("• Módulo de Comunidades: Gestión de comunidades médicas", FONT_NORMAL));
            document.add(new Paragraph("• Módulo de Personas: Registro de pacientes y beneficiarios", FONT_NORMAL));
            document.add(new Paragraph("• Módulo de Profesionales: Gestión del personal médico", FONT_NORMAL));
            document.add(new Paragraph("• Módulo de Familias: Control de núcleos familiares", FONT_NORMAL));
            document.add(new Paragraph("• Módulo de Visitas: Seguimiento de visitas médicas", FONT_NORMAL));
            document.add(new Paragraph("• Módulo de Registros Médicos: Historial clínico", FONT_NORMAL));
            
            document.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
