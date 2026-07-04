package textilcare.controlador;

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SupervisorinventarioC {

    // ── Cargar productos en la tabla ──
    public static void cargarTabla(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        try {
            Connection cn = Conexion.conectar();
            String sql = "SELECT p.nombre, p.categoria, p.stock, p.unidad, "
                       + "pr.nombre_empresa AS proveedor, p.precio, p.estado "
                       + "FROM productos p "
                       + "JOIN proveedores pr ON p.id_proveedor = pr.id";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("nombre"),
                    rs.getString("categoria"),
                    rs.getString("stock"),
                    rs.getString("unidad"),
                    rs.getString("proveedor"),
                    "$" + rs.getString("precio"),
                    rs.getString("estado")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al cargar inventario: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Guardar nuevo producto ──
    public static void guardarProducto(
            JTextField txtNombre,
            JComboBox<String> cmbCat,
            JTextField txtCantidad,
            JComboBox<String> cmbUnidad,
            JComboBox<String> cmbProv,
            JTextField txtPrecio,
            DefaultTableModel modelo) {

        // ── 1. Nombre ──
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nombre del producto es obligatorio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return;
        }

        // ── 2. Cantidad ──
        String cantidadStr = txtCantidad.getText().trim();
        if (cantidadStr.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La cantidad es obligatoria.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtCantidad.requestFocus();
            return;
        }
        if (!cantidadStr.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(null,
                    "La cantidad solo puede contener numeros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtCantidad.requestFocus();
            return;
        }

        // ── 3. Precio ──
        String precioStr = txtPrecio.getText().trim();
        if (precioStr.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El precio es obligatorio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtPrecio.requestFocus();
            return;
        }
        if (!precioStr.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(null,
                    "El precio solo puede contener numeros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtPrecio.requestFocus();
            return;
        }

        try {
            Connection cn = Conexion.conectar();

            // Buscar id del proveedor
            String nombreProv = (String) cmbProv.getSelectedItem();
            PreparedStatement psProv = cn.prepareStatement(
                    "SELECT id FROM proveedores WHERE nombre_empresa = ?");
            psProv.setString(1, nombreProv);
            ResultSet rs = psProv.executeQuery();

            int idProveedor = 0;
            if (rs.next()) {
                idProveedor = rs.getInt("id");
            } else {
                JOptionPane.showMessageDialog(null,
                        "El proveedor no existe en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Estado segun stock
            int cantidad = Integer.parseInt(cantidadStr);
            String estado;
            if (cantidad == 0) {
                estado = "Agotado";
            } else if (cantidad <= 10) {
                estado = "Stock bajo";
            } else {
                estado = "Disponible";
            }

            String sql = "INSERT INTO productos "
                       + "(nombre, categoria, stock, unidad, precio, estado, id_proveedor) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, (String) cmbCat.getSelectedItem());
            ps.setInt(3, cantidad);
            ps.setString(4, (String) cmbUnidad.getSelectedItem());
            ps.setInt(5, Integer.parseInt(precioStr));
            ps.setString(6, estado);
            ps.setInt(7, idProveedor);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Producto guardado exitosamente.",
                    "Exito", JOptionPane.INFORMATION_MESSAGE);

            txtNombre.setText("");
            txtCantidad.setText("");
            txtPrecio.setText("");
            cmbCat.setSelectedIndex(0);
            cmbUnidad.setSelectedIndex(0);
            cmbProv.setSelectedIndex(0);

            cargarTabla(modelo);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al guardar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Ingresar cantidad a producto existente ──
    public static void ingresarCantidad(
            JComboBox<String> cmbProducto,
            JTextField txtCantidad,
            DefaultTableModel modelo) {

        String cantidadStr = txtCantidad.getText().trim();
        if (cantidadStr.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La cantidad a ingresar es obligatoria.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtCantidad.requestFocus();
            return;
        }
        if (!cantidadStr.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(null,
                    "La cantidad solo puede contener numeros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtCantidad.requestFocus();
            return;
        }

        try {
            Connection cn = Conexion.conectar();
            String nombreProducto = (String) cmbProducto.getSelectedItem();
            int cantidad = Integer.parseInt(cantidadStr);

            PreparedStatement psStock = cn.prepareStatement(
                    "SELECT stock FROM productos WHERE nombre = ?");
            psStock.setString(1, nombreProducto);
            ResultSet rs = psStock.executeQuery();

            int stockActual = 0;
            if (rs.next()) {
                stockActual = rs.getInt("stock");
            }

            int nuevoStock = stockActual + cantidad;

            String nuevoEstado;
            if (nuevoStock == 0) {
                nuevoEstado = "Agotado";
            } else if (nuevoStock <= 10) {
                nuevoEstado = "Stock bajo";
            } else {
                nuevoEstado = "Disponible";
            }

            PreparedStatement ps = cn.prepareStatement(
                    "UPDATE productos SET stock = ?, estado = ? WHERE nombre = ?");
            ps.setInt(1, nuevoStock);
            ps.setString(2, nuevoEstado);
            ps.setString(3, nombreProducto);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Stock actualizado. Nuevo stock: " + nuevoStock,
                    "Exito", JOptionPane.INFORMATION_MESSAGE);

            txtCantidad.setText("");
            cargarTabla(modelo);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al ingresar cantidad: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Cargar nombres de productos en combo ──
    public static void cargarProductosCombo(JComboBox<String> combo) {
        combo.removeAllItems();
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT nombre FROM productos");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                combo.addItem(rs.getString("nombre"));
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al cargar productos: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Cargar proveedores en combo ──
    public static void cargarProveedoresCombo(JComboBox<String> combo) {
        combo.removeAllItems();
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT nombre_empresa FROM proveedores");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                combo.addItem(rs.getString("nombre_empresa"));
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al cargar proveedores: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}