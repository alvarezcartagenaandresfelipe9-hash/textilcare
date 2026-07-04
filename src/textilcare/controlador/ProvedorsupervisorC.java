package textilcare.controlador;

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ProvedorsupervisorC {

    // ── Cargar proveedores en la tabla ──
    public static void cargarTabla(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        try {
            Connection cn = Conexion.conectar();
            String sql = "SELECT p.nombre_empresa, p.nit, p.telefono, p.correo, "
                       + "p.productos, p.estado, s.nombre AS supervisor "
                       + "FROM proveedores p "
                       + "JOIN supervisores s ON p.id_supervisor = s.id";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("nombre_empresa"),
                    rs.getString("nit"),
                    rs.getString("telefono"),
                    rs.getString("correo"),
                    rs.getString("productos"),
                    rs.getString("estado"),
                    rs.getString("supervisor")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al cargar proveedores: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Contar total de proveedores ──
    public static int contarTotal() {
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT COUNT(*) AS total FROM proveedores");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("total");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
        return 0;
    }

    // ── Contar proveedores activos ──
    public static int contarActivos() {
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT COUNT(*) AS total FROM proveedores WHERE estado = 'Activo'");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("total");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
        return 0;
    }

    // ── Contar proveedores nuevos hoy ──
    public static int contarNuevos() {
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT COUNT(*) AS total FROM proveedores WHERE DATE(fecha_registro) = CURDATE()");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("total");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
        return 0;
    }

    // ── Cambiar estado del proveedor ──
    public static void cambiarEstado(String nombreEmpresa, String nuevoEstado) {
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "UPDATE proveedores SET estado = ? WHERE nombre_empresa = ?");
            ps.setString(1, nuevoEstado);
            ps.setString(2, nombreEmpresa);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null,
                    "Estado cambiado a " + nuevoEstado + " exitosamente.",
                    "Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al cambiar estado: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}