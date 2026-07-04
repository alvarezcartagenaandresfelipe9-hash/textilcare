package textilcare.controlador;

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SupervisorC {

    // ── Cargar prendas en la tabla ──
    public static void cargarTabla(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        try {
            Connection cn = Conexion.conectar();
            String sql = "SELECT p.tipo, t.nombre AS tecnico, c.nombre AS cliente, "
                       + "p.fecha, p.estado "
                       + "FROM prendas p "
                       + "JOIN tecnicos t ON p.id_tecnico = t.id "
                       + "JOIN clientes c ON p.id_cliente = c.id";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("tipo"),
                    rs.getString("tecnico"),
                    rs.getString("cliente"),
                    rs.getString("fecha"),
                    rs.getString("estado")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al cargar prendas: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Contar total de prendas ──
    public static int contarTotal() {
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT COUNT(*) AS total FROM prendas");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("total");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
        return 0;
    }
}