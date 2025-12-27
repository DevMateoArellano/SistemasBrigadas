package controlador;

import modelo.Usuario;
import modelo.UsuarioDAO;
import vista.FrmUsuario;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import utilidades.SeguridadUtil;

public class ControladorUsuario implements ActionListener {
    
    private FrmUsuario vista;
    private UsuarioDAO dao;
    
    public ControladorUsuario(FrmUsuario vista) {
        this.vista = vista;
        this.dao = new UsuarioDAO();
        
        // Configurar eventos
        this.vista.btnGuardar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);
        this.vista.btnBuscar.addActionListener(this);
        this.vista.btnGenerarReporte.addActionListener(this);
        
        // Cargar datos iniciales
        cargarUsuarios();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnGuardar) {
            guardarUsuario();
        } else if (e.getSource() == vista.btnModificar) {
            modificarUsuario();
        } else if (e.getSource() == vista.btnEliminar) {
            eliminarUsuario();
        } else if (e.getSource() == vista.btnLimpiar) {
            limpiarFormulario();
        } else if (e.getSource() == vista.btnBuscar) {
            buscarUsuario();
        } else if (e.getSource() == vista.btnGenerarReporte) {
            generarReporte();
        }
    }
    
    public void guardarUsuario() {
        try {
            // Verificar que las contraseñas coincidan
            String contrasena = new String(vista.txtContrasena.getPassword());
            String confirmarContrasena = new String(vista.txtConfirmarContrasena.getPassword());
            
            if (!contrasena.equals(confirmarContrasena)) {
                vista.mostrarMensaje("Las contraseñas no coinciden");
                return;
            }
            
            // Generar salt y encriptar contraseña
            String salt = SeguridadUtil.generarSalt();
            String contrasenaEncriptada = SeguridadUtil.encriptarContrasena(contrasena, salt);
            
            Usuario usuario = new Usuario(
                vista.txtUsuario.getText(),
                contrasenaEncriptada,
                vista.txtNombre.getText(),
                vista.cmbPerfil.getSelectedItem().toString()
            );
            
            // Establecer campos adicionales
            usuario.setCorreo(vista.txtCorreo.getText());
            usuario.setSalt(salt);
            usuario.setActivo(true);
            
            if (usuario.validar()) {
                dao.insertar(usuario);
                vista.mostrarMensaje("Usuario guardado exitosamente");
                limpiarFormulario();
                cargarUsuarios();
            } else {
                vista.mostrarMensaje("Error de validación: " + usuario.obtenerErrores());
            }
        } catch (Exception ex) {
            vista.mostrarMensaje("Error al guardar: " + ex.getMessage());
        }
    }
    
    public void modificarUsuario() {
        try {
            Usuario usuario = new Usuario(
                vista.txtUsuario.getText(),
                "", // No modificar contraseña por defecto
                vista.txtNombre.getText(),
                vista.cmbPerfil.getSelectedItem().toString()
            );
            
            // Establecer campos adicionales
            usuario.setCorreo(vista.txtCorreo.getText());
            usuario.setActivo(vista.cmbEstado.getSelectedItem().toString().equals("Activo"));
            
            if (usuario.validar()) {
                dao.actualizar(usuario);
                vista.mostrarMensaje("Usuario modificado exitosamente");
                limpiarFormulario();
                cargarUsuarios();
            } else {
                vista.mostrarMensaje("Error de validación: " + usuario.obtenerErrores());
            }
        } catch (Exception ex) {
            vista.mostrarMensaje("Error al modificar: " + ex.getMessage());
        }
    }
    
    public void eliminarUsuario() {
        String usuarioId = vista.txtUsuario.getText().trim();
        if (!usuarioId.isEmpty()) {
            int confirmacion = javax.swing.JOptionPane.showConfirmDialog(
                vista, 
                "¿Está seguro de eliminar al usuario " + usuarioId + "?",
                "Confirmar eliminación",
                javax.swing.JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
                dao.eliminar(usuarioId);
                vista.mostrarMensaje("Usuario eliminado exitosamente");
                limpiarFormulario();
                cargarUsuarios();
            }
        } else {
            vista.mostrarMensaje("Seleccione un usuario para eliminar");
        }
    }
    
    public void limpiarFormulario() {
        vista.txtUsuario.setText("");
        vista.txtNombre.setText("");
        vista.txtCorreo.setText("");
        vista.txtContrasena.setText("");
        vista.txtConfirmarContrasena.setText("");
        vista.txtObservaciones.setText("");
        vista.cmbPerfil.setSelectedIndex(0);
        vista.cmbEstado.setSelectedIndex(0);
        vista.tblUsuarios.clearSelection();
        vista.mostrarMensaje("Formulario limpiado");
    }
    
    public void buscarUsuario() {
        String usuarioId = vista.txtUsuario.getText().trim();
        if (!usuarioId.isEmpty()) {
            Usuario usuario = dao.buscarPorId(usuarioId);
            if (usuario != null) {
                cargarUsuarioEnFormulario(usuario);
                vista.mostrarMensaje("Usuario encontrado");
            } else {
                vista.mostrarMensaje("No se encontró el usuario");
            }
        } else {
            vista.mostrarMensaje("Ingrese un usuario para buscar");
        }
    }
    
    private void cargarUsuarioEnFormulario(Usuario usuario) {
        vista.txtUsuario.setText(usuario.getUsuario());
        vista.txtNombre.setText(usuario.getNombre());
        vista.txtCorreo.setText(usuario.getCorreo());
        vista.txtContrasena.setText("");
        vista.txtConfirmarContrasena.setText("");
        
        // Seleccionar en combo boxes
        seleccionarEnComboBox(vista.cmbPerfil, usuario.getPerfil());
        seleccionarEnComboBox(vista.cmbEstado, usuario.isActivo() ? "Activo" : "Inactivo");
    }
    
    private void seleccionarEnComboBox(javax.swing.JComboBox<String> combo, String valor) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).equals(valor)) {
                combo.setSelectedIndex(i);
                break;
            }
        }
    }
    
    public void generarReporte() {
        vista.mostrarMensaje("Generando reporte de usuarios...");
        // Implementar generación de reporte
    }
    
    public void cargarUsuarios() {
        try {
            List<Usuario> usuarios = dao.obtenerTodos();
            DefaultTableModel modelo = (DefaultTableModel) vista.tblUsuarios.getModel();
            modelo.setRowCount(0);
            
            for (Usuario u : usuarios) {
                Object[] fila = {
                    u.getUsuario(),
                    u.getNombre(),
                    u.getPerfil(),
                    u.getCorreo(),
                    u.isActivo() ? "Activo" : "Inactivo",
                    u.getFechaCreacion() != null ? u.getFechaCreacion() : "N/A"
                };
                modelo.addRow(fila);
            }
            
            vista.mostrarMensaje("Cargados " + usuarios.size() + " usuarios");
        } catch (Exception ex) {
            vista.mostrarMensaje("Error al cargar usuarios: " + ex.getMessage());
        }
    }
    
    public void cargarDatos() {
        cargarUsuarios();
    }
}
