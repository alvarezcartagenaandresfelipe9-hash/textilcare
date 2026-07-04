package textilcare.controlador;

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class RegistrarprovedorC {

    public static void guardar(
            JTextField txtEmpresa,
            JTextField txtNit,
            JComboBox<String> cmbSupervisor,
            JTextField txtCorreo,
            JTextField txtTelefono,
            JTextField txtProductos,
            JComboBox<String> cmbEstado) {

        // ── 1. Nombre empresa ──
        String empresa = txtEmpresa.getText().trim();
        if (empresa.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nombre de la empresa es obligatorio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtEmpresa.requestFocus();
            return;
        }
        if (empresa.length() < 3) {
            JOptionPane.showMessageDialog(null,
                    "El nombre de la empresa debe tener al menos 3 caracteres.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtEmpresa.requestFocus();
            return;
        }

        // ── 2. NIT ──
        String nit = txtNit.getText().trim();
        if (nit.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El NIT es obligatorio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtNit.requestFocus();
            return;
        }
        if (!nit.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(null,
                    "El NIT solo puede contener numeros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtNit.requestFocus();
            return;
        }

        // ── 3. Supervisor ──
        String nombreSupervisor = (String) cmbSupervisor.getSelectedItem();
        if (nombreSupervisor == null || nombreSupervisor.equals("-- Seleccione --")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar un supervisor.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            cmbSupervisor.requestFocus();
            return;
        }

        // ── 4. Correo ──
        String correo = txtCorreo.getText().trim();
        if (correo.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El correo es obligatorio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtCorreo.requestFocus();
            return;
        }
        if (!correo.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            JOptionPane.showMessageDialog(null,
                    "El correo no es valido. Ejemplo correcto: nombre@dominio.com",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtCorreo.requestFocus();
            return;
        }

        // ── 5. Telefono ──
        String telefono = txtTelefono.getText().trim();
        if (telefono.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El telefono es obligatorio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtTelefono.requestFocus();
            return;
        }
        if (!telefono.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(null,
                    "El telefono solo puede contener numeros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtTelefono.requestFocus();
            return;
        }
        if (telefono.length() != 10) {
            JOptionPane.showMessageDialog(null,
                    "El telefono debe tener exactamente 10 digitos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtTelefono.requestFocus();
            return;
        }

        // ── 6. Productos ──
        String productos = txtProductos.getText().trim();
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El campo productos es obligatorio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtProductos.requestFocus();
            return;
        }
        if (!productos.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            JOptionPane.showMessageDialog(null,
                    "El campo productos solo puede contener letras y espacios.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtProductos.requestFocus();
            return;
        }

        // ── 7. Estado ──
        String estado = (String) cmbEstado.getSelectedItem();
        if (estado == null || estado.equals("-- Seleccione --")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar un estado.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            cmbEstado.requestFocus();
            return;
        }

        // ── Buscar id del supervisor en BD ──
        try {
            Connection cn = Conexion.conectar();

            PreparedStatement psSupervisor = cn.prepareStatement(
                    "SELECT id FROM supervisores WHERE nombre = ?");
            psSupervisor.setString(1, nombreSupervisor);
            ResultSet rs = psSupervisor.executeQuery();

            int idSupervisor = 0;
            if (rs.next()) {
                idSupervisor = rs.getInt("id");
            } else {
                JOptionPane.showMessageDialog(null,
                        "El supervisor no existe en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // ── Guardar en BD ──
            String sql = "INSERT INTO proveedores "
                       + "(nombre_empresa, nit, correo, telefono, productos, estado, id_supervisor) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, empresa);
            ps.setString(2, nit);
            ps.setString(3, correo);
            ps.setString(4, telefono);
            ps.setString(5, productos);
            ps.setString(6, estado);
            ps.setInt(7, idSupervisor);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Proveedor registrado exitosamente.",
                    "Exito", JOptionPane.INFORMATION_MESSAGE);

            // ── Limpiar formulario ──
            txtEmpresa.setText("");
            txtNit.setText("");
            cmbSupervisor.setSelectedIndex(0);
            txtCorreo.setText("");
            txtTelefono.setText("");
            txtProductos.setText("");
            cmbEstado.setSelectedIndex(0);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al guardar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}