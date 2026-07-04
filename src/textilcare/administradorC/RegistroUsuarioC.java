package textilcare.administradorC;

import textilcare.administrador.view.RegistroUsuarioView;
import javax.swing.*;

public class RegistroUsuarioC {

    private RegistroUsuarioView vista;
    private AdministradorC adminControlador;
    private String rol;

    public RegistroUsuarioC(RegistroUsuarioView vista, AdministradorC adminControlador, String rol) {
        this.vista             = vista;
        this.adminControlador  = adminControlador;
        this.rol               = rol;
        inicializarEventos();
    }

    // ── EVENTOS ───────────────────────────────────────────────────────────
    private void inicializarEventos() {
        vista.getBtnGuardar().addActionListener(e  -> guardar());
        vista.getBtnCancelar().addActionListener(e -> vista.dispose());
    }

    // ── GUARDAR ───────────────────────────────────────────────────────────
    private void guardar() {
        String nombre   = vista.getTxtNombre().getText().trim();
        String correo   = vista.getTxtCorreo().getText().trim();
        String telefono = vista.getTxtTelefono().getText().trim();
        String extra    = vista.getTxtExtra().getText().trim();

        // Validaciones
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                    "El nombre es obligatorio.",
                    "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (correo.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                    "El correo es obligatorio.",
                    "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            JOptionPane.showMessageDialog(vista,
                    "El correo no tiene un formato válido.",
                    "Correo inválido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!telefono.isEmpty() && telefono.length() < 7) {
            JOptionPane.showMessageDialog(vista,
                    "El teléfono debe tener al menos 7 dígitos.",
                    "Teléfono inválido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // TODO: insertar en BD según el rol
        // try (Connection con = Conexion.getConnection()) {
        //     String tabla = switch (rol) {
        //         case "Cliente"    -> "clientes";
        //         case "Supervisor" -> "supervisores";
        //         case "Técnico"    -> "tecnicos";
        //         case "Vendedor"   -> "vendedores";
        //         default -> throw new IllegalArgumentException("Rol desconocido");
        //     };
        //     PreparedStatement ps = con.prepareStatement(
        //         "INSERT INTO " + tabla + " (nombre, correo, telefono, extra) VALUES (?, ?, ?, ?)");
        //     ps.setString(1, nombre);
        //     ps.setString(2, correo);
        //     ps.setString(3, telefono);
        //     ps.setString(4, extra);
        //     ps.executeUpdate();
        // } catch (SQLException ex) {
        //     JOptionPane.showMessageDialog(vista, "Error al guardar: " + ex.getMessage(),
        //             "Error BD", JOptionPane.ERROR_MESSAGE);
        //     return;
        // }

        // Notifica al AdminC para actualizar la tabla
        adminControlador.guardarUsuario(nombre, correo, telefono, extra, rol);

        JOptionPane.showMessageDialog(vista,
                rol + " registrado correctamente.",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

        vista.limpiarFormulario();
        vista.dispose();
    }
}