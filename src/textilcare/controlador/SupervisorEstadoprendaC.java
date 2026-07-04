package textilcare.controlador;

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class SupervisorEstadoprendaC {

    public static Object[] buscarPrenda(String tipo) {
        try {
            Connection cn = Conexion.conectar();
            String sql = "SELECT p.tipo, p.fecha, p.descripcion, p.estado, "
                       + "c.nombre AS cliente, t.nombre AS tecnico "
                       + "FROM prendas p "
                       + "JOIN clientes c ON p.id_cliente = c.id "
                       + "JOIN tecnicos t ON p.id_tecnico = t.id "
                       + "WHERE p.tipo = ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, tipo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Object[]{
                    rs.getString("tipo"),
                    rs.getString("fecha"),
                    rs.getString("descripcion"),
                    rs.getString("estado"),    // ← nuevo
                    rs.getString("cliente"),
                    rs.getString("tecnico")
                };
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al buscar prenda: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }
}