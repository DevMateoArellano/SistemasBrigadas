import vista.FrmLoginMejorado;
import javax.swing.SwingUtilities;
import utilidades.InicializadorBDAutomatico;
import utilidades.UIThemeManager;

public class SistemaBrigadas {
    
    public static void main(String[] args) {
        try {
            System.out.println("🚀 Iniciando Sistema de Brigadas...");
            
            // ========================================
            // APLICAR TEMA MATERIAL DESIGN GLOBAL
            // ========================================
            System.out.println("🎨 Llamando a UIThemeManager.aplicarTemaGlobal()...");
            UIThemeManager.aplicarTemaGlobal();
            System.out.println("✅ Tema aplicado exitosamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error al aplicar tema: " + e.getMessage());
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            try {
                // Inicializar base de datos automáticamente
                System.out.println("Inicializando sistema...");
                InicializadorBDAutomatico.inicializarBaseDatos();
                
                // Mostrar la ventana de login
                FrmLoginMejorado login = new FrmLoginMejorado();
                login.setVisible(true);
                login.setLocationRelativeTo(null);
                
                System.out.println("Sistema de Brigadas Médicas iniciado correctamente");
                
            } catch (Exception e) {
                System.err.println("Error al iniciar el sistema: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}
