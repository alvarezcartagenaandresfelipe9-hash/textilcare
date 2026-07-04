package textilcare.tecnicoC;

import Conexion.Conexion;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TecnicoFormularioC {

    // ── Cargar productos del inventario en combo ──
    public static void cargarProductosCombo(JComboBox<String> combo) {
        combo.removeAllItems();
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT nombre FROM productos WHERE stock > 0");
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

    // ── Seleccionar foto desde el computador ──
    public static byte[] seleccionarFoto(JLabel lblPreview) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar foto");
        fileChooser.setFileFilter(
            new javax.swing.filechooser.FileNameExtensionFilter(
                "Imagenes (jpg, png)", "jpg", "jpeg", "png"));

        int resultado = fileChooser.showOpenDialog(null);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            try {
                BufferedImage imagen = ImageIO.read(archivo);

                // Mostrar preview
                if (lblPreview != null) {
                    ImageIcon icon = new ImageIcon(
                        imagen.getScaledInstance(100, 100, java.awt.Image.SCALE_SMOOTH));
                    lblPreview.setIcon(icon);
                    lblPreview.setText("");
                }

                // Convertir a bytes para guardar en BD
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(imagen, "jpg", baos);
                return baos.toByteArray();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null,
                        "Error al cargar imagen: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        return null;
    }

    // ── Cargar foto desde BD para mostrar ──
    public static ImageIcon cargarFoto(int idPrenda, String estado, int numeroFoto) {
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT foto FROM prenda_fotos "
                    + "WHERE id_prenda = ? AND estado = ? "
                    + "LIMIT 1 OFFSET ?");
            ps.setInt(1, idPrenda);
            ps.setString(2, estado);
            ps.setInt(3, numeroFoto - 1);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                byte[] bytes = rs.getBytes("foto");
                BufferedImage imagen = ImageIO.read(new ByteArrayInputStream(bytes));
                return new ImageIcon(
                    imagen.getScaledInstance(150, 150, java.awt.Image.SCALE_SMOOTH));
            }
        } catch (Exception ex) {
            System.out.println("Error al cargar foto: " + ex.getMessage());
        }
        return null;
    }

    // ── Guardar todo en BD ──
    public static void guardar(
            int idPrenda,
            JComboBox<String> cmbEstado,
            JComboBox<String> cmbDiaInicio,
            JComboBox<String> cmbMesInicio,
            JComboBox<String> cmbAnioInicio,
            JComboBox<String> cmbDiaFin,
            JComboBox<String> cmbMesFin,
            JComboBox<String> cmbAnioFin,
            DefaultTableModel modeloMateriales,
            int idTecnico,
            DefaultTableModel modeloPrendas,
            byte[] foto1,
            byte[] foto2,
            byte[] foto3) {

        // ── 1. Estado ──
        String estado = (String) cmbEstado.getSelectedItem();
        if (estado == null || estado.equals("-- Seleccione --")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar un estado.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── 2. Fecha inicio ──
        String diaI  = (String) cmbDiaInicio.getSelectedItem();
        String mesI  = (String) cmbMesInicio.getSelectedItem();
        String anioI = (String) cmbAnioInicio.getSelectedItem();

        if (diaI.equals("Dia") || mesI.equals("Mes") || anioI.equals("Año")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar la fecha de inicio completa.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── 3. Fecha fin ──
        String diaF  = (String) cmbDiaFin.getSelectedItem();
        String mesF  = (String) cmbMesFin.getSelectedItem();
        String anioF = (String) cmbAnioFin.getSelectedItem();

        if (diaF.equals("Dia") || mesF.equals("Mes") || anioF.equals("Año")) {
            JOptionPane.showMessageDialog(null,
                    "Debes seleccionar la fecha de fin completa.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── 4. Validar fotos segun estado ──
        if (estado.equals("Pendiente") && foto1 == null) {
            JOptionPane.showMessageDialog(null,
                    "Debes subir 1 foto para el estado Pendiente.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (estado.equals("En proceso") && (foto1 == null || foto2 == null)) {
            JOptionPane.showMessageDialog(null,
                    "Debes subir 2 fotos para el estado En proceso.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (estado.equals("Reparada") && (foto1 == null || foto2 == null || foto3 == null)) {
            JOptionPane.showMessageDialog(null,
                    "Debes subir 3 fotos para el estado Reparada.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── 5. Materiales solo si es Reparada ──
        if (estado.equals("Reparada") && modeloMateriales.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null,
                    "Debes agregar al menos un material usado.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── Convertir meses ──
        String[] meses = {"Enero","Febrero","Marzo","Abril","Mayo","Junio",
                          "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};
        int numMesI = 0, numMesF = 0;
        for (int i = 0; i < meses.length; i++) {
            if (meses[i].equals(mesI)) numMesI = i + 1;
            if (meses[i].equals(mesF)) numMesF = i + 1;
        }

        LocalDate fechaInicio, fechaFin;
        try {
            fechaInicio = LocalDate.of(Integer.parseInt(anioI), numMesI, Integer.parseInt(diaI));
            fechaFin    = LocalDate.of(Integer.parseInt(anioF), numMesF, Integer.parseInt(diaF));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Una de las fechas no existe.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (fechaFin.isBefore(fechaInicio)) {
            JOptionPane.showMessageDialog(null,
                    "La fecha de fin no puede ser anterior a la de inicio.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── Guardar en BD ──
        try {
            Connection cn = Conexion.conectar();

            // Guardar reparacion
            PreparedStatement psRep = cn.prepareStatement(
                    "INSERT INTO reparaciones (id_prenda, fecha_inicio, fecha_fin, estado) "
                  + "VALUES (?, ?, ?, ?)",
                    PreparedStatement.RETURN_GENERATED_KEYS);
            psRep.setInt(1, idPrenda);
            psRep.setDate(2, java.sql.Date.valueOf(fechaInicio));
            psRep.setDate(3, java.sql.Date.valueOf(fechaFin));
            psRep.setString(4, estado);
            psRep.executeUpdate();

            ResultSet rsKeys = psRep.getGeneratedKeys();
            int idReparacion = 0;
            if (rsKeys.next()) {
                idReparacion = rsKeys.getInt(1);
            }

            // Guardar foto 1 siempre
            guardarFoto(cn, idPrenda, estado, foto1);

            // Guardar foto 2 si aplica
            if (foto2 != null) {
                guardarFoto(cn, idPrenda, estado, foto2);
            }

            // Guardar foto 3 si aplica
            if (foto3 != null) {
                guardarFoto(cn, idPrenda, estado, foto3);
            }

            // Si es Reparada guardar materiales y descontar stock
            if (estado.equals("Reparada")) {
                for (int i = 0; i < modeloMateriales.getRowCount(); i++) {
                    String nombreProducto = modeloMateriales.getValueAt(i, 0).toString();
                    int cantidad = Integer.parseInt(
                            modeloMateriales.getValueAt(i, 1).toString());

                    PreparedStatement psProd = cn.prepareStatement(
                            "SELECT id, stock FROM productos WHERE nombre = ?");
                    psProd.setString(1, nombreProducto);
                    ResultSet rsProd = psProd.executeQuery();

                    if (rsProd.next()) {
                        int idProducto  = rsProd.getInt("id");
                        int stockActual = rsProd.getInt("stock");

                        if (cantidad > stockActual) {
                            JOptionPane.showMessageDialog(null,
                                    "No hay suficiente stock de: " + nombreProducto
                                    + "\nStock disponible: " + stockActual,
                                    "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        // Guardar material usado
                        PreparedStatement psMat = cn.prepareStatement(
                                "INSERT INTO materiales_usados "
                              + "(id_reparacion, id_producto, cantidad) "
                              + "VALUES (?, ?, ?)");
                        psMat.setInt(1, idReparacion);
                        psMat.setInt(2, idProducto);
                        psMat.setInt(3, cantidad);
                        psMat.executeUpdate();

                        // Descontar stock
                        int nuevoStock = stockActual - cantidad;
                        String nuevoEstado;
                        if (nuevoStock == 0) {
                            nuevoEstado = "Agotado";
                        } else if (nuevoStock <= 10) {
                            nuevoEstado = "Stock bajo";
                        } else {
                            nuevoEstado = "Disponible";
                        }

                        PreparedStatement psStock = cn.prepareStatement(
                                "UPDATE productos SET stock = ?, estado = ? WHERE id = ?");
                        psStock.setInt(1, nuevoStock);
                        psStock.setString(2, nuevoEstado);
                        psStock.setInt(3, idProducto);
                        psStock.executeUpdate();
                    }
                }
            }

            // Actualizar estado de la prenda
            PreparedStatement psPrenda = cn.prepareStatement(
                    "UPDATE prendas SET estado = ? WHERE id = ?");
            psPrenda.setString(1, estado);
            psPrenda.setInt(2, idPrenda);
            psPrenda.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Reparacion guardada exitosamente.",
                    "Exito", JOptionPane.INFORMATION_MESSAGE);

            TecnicoC.cargarTabla(modeloPrendas, idTecnico);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al guardar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Metodo auxiliar para guardar foto ──
    private static void guardarFoto(Connection cn, int idPrenda,
            String estado, byte[] foto) throws Exception {
        PreparedStatement ps = cn.prepareStatement(
                "INSERT INTO prenda_fotos (id_prenda, estado, foto) VALUES (?, ?, ?)");
        ps.setInt(1, idPrenda);
        ps.setString(2, estado);
        ps.setBytes(3, foto);
        ps.executeUpdate();
    }
}