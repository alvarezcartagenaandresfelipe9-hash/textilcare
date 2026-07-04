package textilcare.view;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import textilcare.controlador.SupervisorinventarioC;

public class Supervisorinventario extends JFrame {

    public Supervisorinventario() {
        setTitle("Inventario - Supervisor");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBackground(new Color(181, 137, 103));
        sidebar.setLayout(null);

        JLabel lblNombre = new JLabel("<html><center>Bienvenid@ Alejandro<br>Supervisor</center></html>");
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setFont(new Font("Serif", Font.PLAIN, 14));
        lblNombre.setHorizontalAlignment(SwingConstants.CENTER);
        lblNombre.setBounds(10, 20, 180, 50);
        sidebar.add(lblNombre);

        JButton btnPrendas     = crearBotonSide("Prendas");
        JButton btnInventario  = crearBotonSide("Inventario");
        JButton btnTecnicos    = crearBotonSide("Tecnicos");
        JButton btnProveedores = crearBotonSide("Proveedores");

        btnPrendas.setBounds(20, 90, 160, 36);
        btnInventario.setBounds(20, 134, 160, 36);
        btnTecnicos.setBounds(20, 178, 160, 36);
        btnProveedores.setBounds(20, 222, 160, 36);

        btnPrendas.addActionListener(e -> { dispose(); new Supervisor(); });
        btnInventario.addActionListener(e -> { dispose(); new Supervisorinventario(); });
        btnTecnicos.addActionListener(e -> { dispose(); new Supervisor(); });
        btnProveedores.addActionListener(e -> { dispose(); new Provedorsupervisor(); });

        sidebar.add(btnPrendas);
        sidebar.add(btnInventario);
        sidebar.add(btnTecnicos);
        sidebar.add(btnProveedores);

        ImageIcon img = new ImageIcon("C:\\Users\\alvar\\OneDrive\\Documentos\\NetBeansProjects\\Clinicaderopa\\icono.jpeg");
        Image imgE = img.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(imgE), SwingConstants.CENTER);
        imgLabel.setBounds(25, 270, 150, 150);
        sidebar.add(imgLabel);

        add(sidebar, BorderLayout.WEST);

        // PANEL PRINCIPAL
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(238, 232, 224));

        // TOPBAR
        JPanel topbar = new JPanel(null);
        topbar.setPreferredSize(new Dimension(0, 55));
        topbar.setBackground(new Color(181, 137, 103));
        panelPrincipal.add(topbar, BorderLayout.NORTH);

        // CONTENIDO
        JPanel contenido = new JPanel(null);
        contenido.setBackground(new Color(238, 232, 224));

        // FORMULARIO NUEVO PRODUCTO
        JPanel cardNuevo = new JPanel(null);
        cardNuevo.setBackground(Color.WHITE);
        cardNuevo.setBorder(new LineBorder(new Color(220, 210, 200), 1));
        cardNuevo.setBounds(10, 10, 400, 340);

        JLabel tituloNuevo = new JLabel("Registrar nuevo producto");
        tituloNuevo.setFont(new Font("Serif", Font.BOLD, 13));
        tituloNuevo.setBounds(12, 10, 350, 22);
        cardNuevo.add(tituloNuevo);

        cardNuevo.add(crearLabel("Nombre del producto:", 12, 38));
        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(12, 56, 370, 30);
        cardNuevo.add(txtNombre);

        cardNuevo.add(crearLabel("Categoria:", 12, 100));
        JComboBox<String> cmbCat = new JComboBox<>();
        cmbCat.addItem("Hilos");
        cmbCat.addItem("Telas");
        cmbCat.addItem("Botones");
        cmbCat.addItem("Cierres");
        cmbCat.addItem("Agujas");
        cmbCat.setBounds(12, 118, 370, 30);
        cardNuevo.add(cmbCat);

        cardNuevo.add(crearLabel("Cantidad inicial:", 12, 156));
        JTextField txtCantidad = new JTextField();
        txtCantidad.setBounds(12, 174, 175, 30);
        cardNuevo.add(txtCantidad);

        cardNuevo.add(crearLabel("Unidad:", 196, 156));
        JComboBox<String> cmbUnidad = new JComboBox<>();
        cmbUnidad.addItem("Unidades");
        cmbUnidad.addItem("Metros");
        cmbUnidad.addItem("Rollos");
        cmbUnidad.setBounds(196, 174, 186, 30);
        cardNuevo.add(cmbUnidad);

        cardNuevo.add(crearLabel("Proveedor:", 12, 212));
        JComboBox<String> cmbProv = new JComboBox<>();
        SupervisorinventarioC.cargarProveedoresCombo(cmbProv);
        cmbProv.setBounds(12, 230, 370, 30);
        cardNuevo.add(cmbProv);

        cardNuevo.add(crearLabel("Precio unitario:", 12, 268));
        JTextField txtPrecio = new JTextField();
        txtPrecio.setBounds(12, 286, 370, 30);
        cardNuevo.add(txtPrecio);

        // MODELO TABLA para pasarlo al boton guardar
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int f, int c) { return false; }
        };
        modelo.addColumn("Producto");
        modelo.addColumn("Categoria");
        modelo.addColumn("Stock");
        modelo.addColumn("Unidad");
        modelo.addColumn("Proveedor");
        modelo.addColumn("Precio unit.");
        modelo.addColumn("Estado");

        JButton btnGuardar = new JButton("Guardar producto");
        btnGuardar.setBounds(12, 308, 370, 26);
        btnGuardar.setBackground(new Color(181, 137, 103));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Serif", Font.BOLD, 12));
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e ->
            SupervisorinventarioC.guardarProducto(
                txtNombre, cmbCat, txtCantidad,
                cmbUnidad, cmbProv, txtPrecio, modelo)
        );
        cardNuevo.add(btnGuardar);
        contenido.add(cardNuevo);

        // FORMULARIO INGRESAR CANTIDAD
        JPanel cardIngreso = new JPanel(null);
        cardIngreso.setBackground(Color.WHITE);
        cardIngreso.setBorder(new LineBorder(new Color(220, 210, 200), 1));
        cardIngreso.setBounds(420, 10, 420, 340);

        JLabel tituloIngreso = new JLabel("Ingresar cantidad a producto existente");
        tituloIngreso.setFont(new Font("Serif", Font.BOLD, 13));
        tituloIngreso.setBounds(12, 10, 390, 22);
        cardIngreso.add(tituloIngreso);

        cardIngreso.add(crearLabel("Seleccionar producto:", 12, 38));
        JComboBox<String> cmbProducto = new JComboBox<>();
        SupervisorinventarioC.cargarProductosCombo(cmbProducto);
        cmbProducto.setBounds(12, 56, 390, 30);
        cardIngreso.add(cmbProducto);

        cardIngreso.add(crearLabel("Cantidad a ingresar:", 12, 100));
        JTextField txtCantidadIngreso = new JTextField();
        txtCantidadIngreso.setBounds(12, 118, 390, 30);
        cardIngreso.add(txtCantidadIngreso);

        JButton btnIngresar = new JButton("Ingresar al inventario");
        btnIngresar.setBounds(12, 170, 390, 26);
        btnIngresar.setBackground(Color.WHITE);
        btnIngresar.setForeground(new Color(181, 137, 103));
        btnIngresar.setFont(new Font("Serif", Font.BOLD, 12));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setBorder(new LineBorder(new Color(181, 137, 103), 1));
        btnIngresar.addActionListener(e ->
            SupervisorinventarioC.ingresarCantidad(
                cmbProducto, txtCantidadIngreso, modelo)
        );
        cardIngreso.add(btnIngresar);
        contenido.add(cardIngreso);

        // TABLA INVENTARIO
        JLabel tituloTabla = new JLabel("Inventario general");
        tituloTabla.setFont(new Font("Serif", Font.BOLD, 15));
        tituloTabla.setForeground(new Color(100, 70, 40));
        tituloTabla.setBounds(10, 360, 300, 25);
        contenido.add(tituloTabla);

        // CARGAR DATOS DESDE BD
        SupervisorinventarioC.cargarTabla(modelo);

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(34);
        tabla.setFont(new Font("Serif", Font.PLAIN, 12));
        tabla.setBackground(Color.WHITE);
        tabla.setGridColor(new Color(220, 215, 210));
        tabla.setSelectionBackground(new Color(245, 238, 230));

        tabla.getTableHeader().setBackground(new Color(181, 137, 103));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Serif", Font.BOLD, 12));
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 34));

        // COLORES ESTADO
        tabla.getColumnModel().getColumn(6).setCellRenderer(
            new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable t, Object val,
                        boolean sel, boolean foc, int fila, int col) {
                    JLabel lbl = new JLabel(val.toString(), SwingConstants.CENTER);
                    lbl.setOpaque(true);
                    lbl.setFont(new Font("Serif", Font.BOLD, 12));
                    if (val.toString().equals("Disponible")) {
                        lbl.setBackground(new Color(200, 240, 220));
                        lbl.setForeground(new Color(15, 110, 86));
                    } else if (val.toString().equals("Stock bajo")) {
                        lbl.setBackground(new Color(255, 235, 190));
                        lbl.setForeground(new Color(133, 79, 11));
                    } else {
                        lbl.setBackground(new Color(250, 220, 220));
                        lbl.setForeground(new Color(160, 40, 40));
                    }
                    return lbl;
                }
            }
        );

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(10, 390, 830, 200);
        scroll.setBorder(new LineBorder(new Color(200, 190, 180), 1));
        contenido.add(scroll);

        panelPrincipal.add(contenido, BorderLayout.CENTER);
        add(panelPrincipal, BorderLayout.CENTER);

        setVisible(true);
    }

    private JLabel crearLabel(String texto, int x, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Serif", Font.PLAIN, 12));
        lbl.setBounds(x, y, 250, 18);
        return lbl;
    }

    private JButton crearBotonSide(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(181, 137, 103));
        btn.setFont(new Font("Serif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(Color.WHITE, 1, true));
        return btn;
    }

    public static void main(String[] args) {
        new Supervisorinventario();
    }
}