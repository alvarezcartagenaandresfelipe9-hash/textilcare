package textilcare.controlador;

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javax.swing.*;

public class RegistrarprendaC {

    public static void guardar(
            JComboBox<String> cmbTipo,
            JComboBox<String> cmbCliente,
            JComboBox<String> cmbTecnico,
            JComboBox<String> cmbDia,
            JComboBox<String> cmbMes,
            JComboBox<String> cmbAnio,
            JTextArea txtDescripcion) {

        // ── 1. Tipo de prenda ──
        String tipo = (String) cmbTipo.getSelectedItem();
        if (tipo == null || tipo.equals("-- Seleccione --")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar un tipo de prenda.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── 2. Cliente ──
        String nombreCliente = (String) cmbCliente.getSelectedItem();
        if (nombreCliente == null || nombreCliente.equals("-- Seleccione --")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar un cliente.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── 3. Tecnico ──
        String nombreTecnico = (String) cmbTecnico.getSelectedItem();
        if (nombreTecnico == null || nombreTecnico.equals("-- Seleccione --")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar un tecnico.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── 4. Fecha ──
        String dia  = (String) cmbDia.getSelectedItem();
        String mes  = (String) cmbMes.getSelectedItem();
        String anio = (String) cmbAnio.getSelectedItem();

        if (dia.equals("Dia") || mes.equals("Mes") || anio.equals("Año")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar dia, mes y año completos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] meses = {"Enero","Febrero","Marzo","Abril","Mayo","Junio",
                          "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};
        int numeroMes = 0;
        for (int i = 0; i < meses.length; i++) {
            if (meses[i].equals(mes)) { numeroMes = i + 1; break; }
        }

        LocalDate fechaSeleccionada;
        try {
            fechaSeleccionada = LocalDate.of(
                    Integer.parseInt(anio),
                    numeroMes,
                    Integer.parseInt(dia));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "La fecha no existe (ej: 31 de Febrero).",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (fechaSeleccionada.isBefore(LocalDate.now())) {
            JOptionPane.showMessageDialog(null,
                    "La fecha no puede ser anterior al dia de hoy.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (fechaSeleccionada.isAfter(LocalDate.now())) {
            JOptionPane.showMessageDialog(null,
                    "La fecha no puede ser futura.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── 5. Descripcion ──
        String descripcion = txtDescripcion.getText().trim();
        if (descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El campo Descripcion es obligatorio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (descripcion.length() < 10) {
            JOptionPane.showMessageDialog(null,
                    "La descripcion debe tener al menos 10 caracteres.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── Buscar id real del cliente en la BD ──
        int idCliente = 0;
        int idTecnico = 0;

        try {
            Connection cn = Conexion.conectar();

            // Buscar id del cliente por nombre
            PreparedStatement psCliente = cn.prepareStatement(
                    "SELECT id FROM clientes WHERE nombre = ?");
            psCliente.setString(1, nombreCliente);
            ResultSet rsCliente = psCliente.executeQuery();
            if (rsCliente.next()) {
                idCliente = rsCliente.getInt("id");
            } else {
                JOptionPane.showMessageDialog(null,
                        "El cliente no existe en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Buscar id del tecnico por nombre
            PreparedStatement psTecnico = cn.prepareStatement(
                    "SELECT id FROM tecnicos WHERE nombre = ?");
            psTecnico.setString(1, nombreTecnico);
            ResultSet rsTecnico = psTecnico.executeQuery();
            if (rsTecnico.next()) {
                idTecnico = rsTecnico.getInt("id");
            } else {
                JOptionPane.showMessageDialog(null,
                        "El tecnico no existe en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // ── Guardar la prenda en BD ──
            String sql = "INSERT INTO prendas (tipo, descripcion, fecha, id_cliente, id_tecnico) "
                       + "VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, tipo);
            ps.setString(2, descripcion);
            ps.setDate(3, java.sql.Date.valueOf(fechaSeleccionada));
            ps.setInt(4, idCliente);
            ps.setInt(5, idTecnico);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Prenda registrada exitosamente.",
                    "Exito", JOptionPane.INFORMATION_MESSAGE);

            // ── Limpiar formulario ──
            cmbTipo.setSelectedIndex(0);
            cmbCliente.setSelectedIndex(0);
            cmbTecnico.setSelectedIndex(0);
            cmbDia.setSelectedIndex(0);
            cmbMes.setSelectedIndex(0);
            cmbAnio.setSelectedIndex(0);
            txtDescripcion.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al guardar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}