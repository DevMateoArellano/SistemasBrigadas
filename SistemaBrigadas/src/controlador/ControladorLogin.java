
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Usuario;
import modelo.UsuarioDAO;
import vista.FrmLoginMejorado;
import vista.FrmMenuPrincipal;
import vista.FrmRegistroUsuario;
import utilidades.SeguridadUtil;
import utilidades.LoggerAuditoria;

public class ControladorLogin implements java.awt.event.ActionListener{
    FrmLoginMejorado vista;
    UsuarioDAO dao;

    public ControladorLogin(FrmLoginMejorado vista, UsuarioDAO dao) {
        this.vista = vista;
        this.dao = dao;

        this.vista.btnLogin.addActionListener(this); // Vincula el botón
        this.vista.btnRegistro.addActionListener(this); // Vincula el botón de registro
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnRegistro) {
            // Abrir formulario de registro de usuario
            FrmRegistroUsuario frmRegistro = new FrmRegistroUsuario();
            frmRegistro.setVisible(true);
        } else if (e.getSource() == vista.btnLogin) {
            String usuario = vista.txtUsuario.getText().trim();
            String contrasena = String.valueOf(vista.txtContrasena.getPassword());

            // Validación básica
            if (usuario.isEmpty() || contrasena.isEmpty()) {
                vista.lblMensaje.setText("Complete todos los campos");
                return;
            }

            // Sanitizar inputs
            String usuarioSanitizado = SeguridadUtil.sanitizarInput(usuario);
            String contrasenaSanitizada = SeguridadUtil.sanitizarInput(contrasena);
            
            // Mostrar mensaje de procesamiento
            vista.lblMensaje.setText("Procesando login...");
            
            Usuario u = dao.validarLogin(usuarioSanitizado, contrasenaSanitizada);
        if (u != null) {
            // Log de login exitoso
            LoggerAuditoria.loginExitoso(u.getUsuario(), u.getPerfil());
            
            vista.dispose(); // Cierra FrmLogin

            // Abrir menú principal con el usuario autenticado
            FrmMenuPrincipal menuPrincipal = new FrmMenuPrincipal(u);
            menuPrincipal.setVisible(true);

        } else {
            // Log de login fallido
            LoggerAuditoria.loginFallido(usuarioSanitizado, "Credenciales inválidas");
            vista.lblMensaje.setText("Usuario o contraseña incorrectos");
        }
    }
    }
}
