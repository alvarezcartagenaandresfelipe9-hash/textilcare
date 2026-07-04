/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package textilcare.tecnicoC;

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TecnicoC {

    // ── Cargar prendas del tecnico por su id ──
    public static void cargarTabla(DefaultTableModel modelo, int idTecnico) {
        modelo.setRowCount(0);
        try {
            Connection cn = Conexion.conectar();
            String sql = "SELECT p.id, p.tipo, c.nombre AS cliente, "
                       + "p.fecha, p.estado "
                       + "FROM prendas p "
                       + "JOIN clientes c ON p.id_cliente = c.id "
                       + "WHERE p.id_tecnico = ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, idTecnico);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("tipo"),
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
}