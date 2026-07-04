package textilcare.tecnico.view;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import textilcare.tecnicoC.TecnicoFormularioC;

public class TecnicoFormulario extends JFrame {

    // Variables para guardar las fotos seleccionadas
    private byte[] foto1 = null;
    private byte[] foto2 = null;
    private byte[] foto3 = null;

    public TecnicoFormulario(int idPrenda, String tipoPrenda,
            int idTecnico, DefaultTableModel modeloPrendas) {

        setTitle("Actualizar prenda - " + tipoPrenda);
        setSize(620, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        Color cafe = new Color(181, 137, 103);
        Color fondo = new Color(238, 232, 224);
        getContentPane().setBackground(fondo);

        // TITULO
        JLabel titulo = new JLabel("Actualizar: " + tipoPrenda);
        titulo.setFont(new Font("Serif", Font.BOLD, 18));
        titulo.setForeground(new Color(100, 70, 40));
        titulo.setBounds(20, 15, 400, 30);
        add(titulo);

        // ESTADO
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(20, 55, 150, 25);
        add(lblEstado);
        JComboBox<String> cmbEstado = new JComboBox<>();
        cmbEstado.addItem("-- Seleccione --");
        cmbEstado.addItem("Pendiente");
        cmbEstado.addItem("En proceso");
        cmbEstado.addItem("Reparada");
        cmbEstado.setBounds(20, 80, 560, 30);
        add(cmbEstado);

        // FECHA INICIO
        JLabel lblFechaInicio = new JLabel("Fecha de inicio:");
        lblFechaInicio.setBounds(20, 120, 150, 25);
        add(lblFechaInicio);

        JComboBox<String> cmbDiaInicio = new JComboBox<>();
        cmbDiaInicio.addItem("Dia");
        for (int i = 1; i <= 31; i++) cmbDiaInicio.addItem(String.valueOf(i));
        cmbDiaInicio.setBounds(20, 145, 80, 30);
        add(cmbDiaInicio);

        JComboBox<String> cmbMesInicio = new JComboBox<>();
        cmbMesInicio.addItem("Mes");
        String[] mesesNombres = {"Enero","Febrero","Marzo","Abril","Mayo","Junio",
                                 "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};
        for (String m : mesesNombres) cmbMesInicio.addItem(m);
        cmbMesInicio.setBounds(110, 145, 130, 30);
        add(cmbMesInicio);

        JComboBox<String> cmbAnioInicio = new JComboBox<>();
        cmbAnioInicio.addItem("Año");
        for (int i = 2024; i <= 2030; i++) cmbAnioInicio.addItem(String.valueOf(i));
        cmbAnioInicio.setBounds(250, 145, 100, 30);
        add(cmbAnioInicio);

        // FECHA FIN
        JLabel lblFechaFin = new JLabel("Fecha de fin:");
        lblFechaFin.setBounds(20, 185, 150, 25);
        add(lblFechaFin);

        JComboBox<String> cmbDiaFin = new JComboBox<>();
        cmbDiaFin.addItem("Dia");
        for (int i = 1; i <= 31; i++) cmbDiaFin.addItem(String.valueOf(i));
        cmbDiaFin.setBounds(20, 210, 80, 30);
        add(cmbDiaFin);

        JComboBox<String> cmbMesFin = new JComboBox<>();
        cmbMesFin.addItem("Mes");
        for (String m : mesesNombres) cmbMesFin.addItem(m);
        cmbMesFin.setBounds(110, 210, 130, 30);
        add(cmbMesFin);

        JComboBox<String> cmbAnioFin = new JComboBox<>();
        cmbAnioFin.addItem("Año");
        for (int i = 2024; i <= 2030; i++) cmbAnioFin.addItem(String.valueOf(i));
        cmbAnioFin.setBounds(250, 210, 100, 30);
        add(cmbAnioFin);

        // ── PANEL DE FOTOS ──
        JLabel lblFotos = new JLabel("Fotos:");
        lblFotos.setFont(new Font("Serif", Font.BOLD, 14));
        lblFotos.setBounds(20, 255, 100, 25);
        add(lblFotos);

        // FOTO 1
        JLabel lblPreview1 = new JLabel("Sin foto");
        lblPreview1.setBounds(20, 285, 110, 110);
        lblPreview1.setBorder(new LineBorder(new Color(200, 190, 180)));
        lblPreview1.setHorizontalAlignment(SwingConstants.CENTER);
        lblPreview1.setBackground(Color.WHITE);
        lblPreview1.setOpaque(true);
        add(lblPreview1);

        JButton btnFoto1 = new JButton("Foto 1");
        btnFoto1.setBounds(20, 400, 110, 28);
        btnFoto1.setBackground(cafe);
        btnFoto1.setForeground(Color.WHITE);
        btnFoto1.setFocusPainted(false);
        btnFoto1.addActionListener(e -> {
            foto1 = TecnicoFormularioC.seleccionarFoto(lblPreview1);
        });
        add(btnFoto1);

        // FOTO 2
        JLabel lblPreview2 = new JLabel("Sin foto");
        lblPreview2.setBounds(145, 285, 110, 110);
        lblPreview2.setBorder(new LineBorder(new Color(200, 190, 180)));
        lblPreview2.setHorizontalAlignment(SwingConstants.CENTER);
        lblPreview2.setBackground(Color.WHITE);
        lblPreview2.setOpaque(true);
        add(lblPreview2);

        JButton btnFoto2 = new JButton("Foto 2");
        btnFoto2.setBounds(145, 400, 110, 28);
        btnFoto2.setBackground(cafe);
        btnFoto2.setForeground(Color.WHITE);
        btnFoto2.setFocusPainted(false);
        btnFoto2.addActionListener(e -> {
            foto2 = TecnicoFormularioC.seleccionarFoto(lblPreview2);
        });
        add(btnFoto2);

        // FOTO 3
        JLabel lblPreview3 = new JLabel("Sin foto");
        lblPreview3.setBounds(270, 285, 110, 110);
        lblPreview3.setBorder(new LineBorder(new Color(200, 190, 180)));
        lblPreview3.setHorizontalAlignment(SwingConstants.CENTER);
        lblPreview3.setBackground(Color.WHITE);
        lblPreview3.setOpaque(true);
        add(lblPreview3);

        JButton btnFoto3 = new JButton("Foto 3");
        btnFoto3.setBounds(270, 400, 110, 28);
        btnFoto3.setBackground(cafe);
        btnFoto3.setForeground(Color.WHITE);
        btnFoto3.setFocusPainted(false);
        btnFoto3.addActionListener(e -> {
            foto3 = TecnicoFormularioC.seleccionarFoto(lblPreview3);
        });
        add(btnFoto3);

        // Nota de fotos requeridas
        JLabel lblNotaFotos = new JLabel(
                "<html><i>Pendiente=1 foto, En proceso=2 fotos, Reparada=3 fotos</i></html>");
        lblNotaFotos.setBounds(20, 435, 560, 20);
        lblNotaFotos.setForeground(Color.GRAY);
        add(lblNotaFotos);

        // ── MATERIALES (solo para Reparada) ──
        JLabel lblMateriales = new JLabel("Materiales usados (solo si esta Reparada):");
        lblMateriales.setFont(new Font("Serif", Font.BOLD, 13));
        lblMateriales.setBounds(20, 460, 400, 25);
        add(lblMateriales);

        JComboBox<String> cmbProducto = new JComboBox<>();
        TecnicoFormularioC.cargarProductosCombo(cmbProducto);
        cmbProducto.setBounds(20, 490, 270, 30);
        add(cmbProducto);

        JTextField txtCantidad = new JTextField();
        txtCantidad.setBounds(300, 490, 90, 30);
        add(txtCantidad);

        JButton btnAgregar = new JButton("+ Agregar");
        btnAgregar.setBounds(400, 490, 130, 30);
        btnAgregar.setBackground(cafe);
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFocusPainted(false);
        add(btnAgregar);

        DefaultTableModel modeloMateriales = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int f, int c) { return false; }
        };
        modeloMateriales.addColumn("Producto");
        modeloMateriales.addColumn("Cantidad");

        JTable tablaMateriales = new JTable(modeloMateriales);
        tablaMateriales.setRowHeight(28);
        tablaMateriales.setFont(new Font("Serif", Font.PLAIN, 12));
        tablaMateriales.getTableHeader().setBackground(cafe);
        tablaMateriales.getTableHeader().setForeground(Color.WHITE);
        tablaMateriales.getTableHeader().setFont(new Font("Serif", Font.BOLD, 12));

        JScrollPane scrollMateriales = new JScrollPane(tablaMateriales);
        scrollMateriales.setBounds(20, 530, 560, 100);
        scrollMateriales.setBorder(new LineBorder(new Color(200, 190, 180), 1));
        add(scrollMateriales);

        JButton btnEliminar = new JButton("Eliminar seleccionado");
        btnEliminar.setBounds(20, 638, 190, 28);
        btnEliminar.setBackground(new Color(200, 80, 80));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);
        btnEliminar.addActionListener(e -> {
            int fila = tablaMateriales.getSelectedRow();
            if (fila >= 0) {
                modeloMateriales.removeRow(fila);
            } else {
                JOptionPane.showMessageDialog(null,
                        "Selecciona un material para eliminar.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
        add(btnEliminar);

        // ACCION AGREGAR MATERIAL
        btnAgregar.addActionListener(e -> {
            String producto = (String) cmbProducto.getSelectedItem();
            String cantidadStr = txtCantidad.getText().trim();

            if (producto == null || producto.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Selecciona un producto.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (cantidadStr.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Ingresa una cantidad.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!cantidadStr.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(null,
                        "La cantidad solo puede contener numeros.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (Integer.parseInt(cantidadStr) == 0) {
                JOptionPane.showMessageDialog(null,
                        "La cantidad debe ser mayor a 0.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            modeloMateriales.addRow(new Object[]{producto, cantidadStr});
            txtCantidad.setText("");
        });

        // BOTON GUARDAR
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(330, 675, 120, 35);
        btnGuardar.setBackground(cafe);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> {
            TecnicoFormularioC.guardar(
                idPrenda, cmbEstado,
                cmbDiaInicio, cmbMesInicio, cmbAnioInicio,
                cmbDiaFin, cmbMesFin, cmbAnioFin,
                modeloMateriales, idTecnico, modeloPrendas,
                foto1, foto2, foto3
            );
            dispose();
        });
        add(btnGuardar);

        // BOTON CANCELAR
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(460, 675, 110, 35);
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(e -> dispose());
        add(btnCancelar);

        setVisible(true);
    }

    public static void main(String[] args) {
        DefaultTableModel modeloPrueba = new DefaultTableModel();
        modeloPrueba.addColumn("Prenda");
        modeloPrueba.addColumn("Estado");
        new TecnicoFormulario(1, "Camisa", 1, modeloPrueba);
    }
}