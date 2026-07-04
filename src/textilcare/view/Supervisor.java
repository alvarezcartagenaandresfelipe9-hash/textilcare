package textilcare.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import textilcare.controlador.SupervisorC;

public class Supervisor extends JFrame {

    public Supervisor() {

        setTitle("SETALPRO - Supervisor");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        Color cafe = new Color(181, 137, 103);
        Color fondo = new Color(238, 232, 224);

        getContentPane().setBackground(fondo);

        // PANEL IZQUIERDO
        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBounds(0, 0, 200, 650);
        menu.setBackground(cafe);
        add(menu);

        // NOMBRE
        JLabel lblNombre = new JLabel("Supervisor Alejandro");
        lblNombre.setBounds(25, 30, 150, 30);
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
        menu.add(lblNombre);

        // BOTON PRENDAS
        JButton btnPrendas = new JButton("Prendas");
        btnPrendas.setBounds(20, 80, 160, 35);
        btnPrendas.setBackground(Color.WHITE);
        btnPrendas.setForeground(cafe);
        btnPrendas.setFont(new Font("Arial", Font.BOLD, 13));
        btnPrendas.setFocusPainted(false);
        btnPrendas.addActionListener(e -> {
            dispose();
            new Supervisor();
        });
        menu.add(btnPrendas);

        // BOTON INVENTARIO
        JButton btnInventario = new JButton("Inventario");
        btnInventario.setBounds(20, 125, 160, 35);
        btnInventario.setBackground(Color.WHITE);
        btnInventario.setForeground(cafe);
        btnInventario.setFont(new Font("Arial", Font.BOLD, 13));
        btnInventario.setFocusPainted(false);
        btnInventario.addActionListener(e -> {
            dispose();
            new Supervisorinventario();
        });
        menu.add(btnInventario);

        // BOTON TECNICOS
        JButton btnTecnicos = new JButton("Tecnicos");
        btnTecnicos.setBounds(20, 170, 160, 35);
        btnTecnicos.setBackground(Color.WHITE);
        btnTecnicos.setForeground(cafe);
        btnTecnicos.setFont(new Font("Arial", Font.BOLD, 13));
        btnTecnicos.setFocusPainted(false);
        btnTecnicos.addActionListener(e -> {
            dispose();
            new Supervisor();
        });
        menu.add(btnTecnicos);

        // BOTON PROVEEDORES
        JButton btnProveedores = new JButton("Proveedores");
        btnProveedores.setBounds(20, 215, 160, 35);
        btnProveedores.setBackground(Color.WHITE);
        btnProveedores.setForeground(cafe);
        btnProveedores.setFont(new Font("Arial", Font.BOLD, 13));
        btnProveedores.setFocusPainted(false);
        btnProveedores.addActionListener(e -> {
            dispose();
            new Provedorsupervisor();
        });
        menu.add(btnProveedores);

        // LOGO
        ImageIcon img = new ImageIcon(
                "C:\\Users\\alvar\\OneDrive\\Documentos\\NetBeansProjects\\Clinicaderopa\\icono.jpeg");
        Image imagenEscalada = img.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(imagenEscalada));
        logo.setBounds(20, 270, 150, 150);
        menu.add(logo);

        // TITULO
        JLabel titulo = new JLabel("Prendas registradas");
        titulo.setBounds(230, 20, 250, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        add(titulo);

        // BOTON REGISTRAR
        JButton btnRegistrar = new JButton("Registrar prenda");
        btnRegistrar.setBounds(230, 70, 180, 35);
        btnRegistrar.setBackground(cafe);
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.addActionListener(e -> {
            new Registrarprenda();
        });
        add(btnRegistrar);

        // BUSCADOR
        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setBounds(700, 75, 60, 25);
        add(lblBuscar);

        JTextField txtBuscar = new JTextField();
        txtBuscar.setBounds(760, 70, 250, 30);
        add(txtBuscar);

        // MODELO DE TABLA
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        modelo.addColumn("Prenda");
        modelo.addColumn("Tecnico");
        modelo.addColumn("Cliente");
        modelo.addColumn("Fecha");
        modelo.addColumn("Estado");

        // CARGAR DATOS DESDE BD
        SupervisorC.cargarTabla(modelo);

        // TABLA
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(35);
        tabla.setFont(new Font("Arial", Font.PLAIN, 14));
        tabla.setBackground(Color.WHITE);
        tabla.setGridColor(new Color(220, 215, 210));
        tabla.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // ENCABEZADO
        tabla.getTableHeader().setBackground(cafe);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 35));

        // COLORES DEL ESTADO
        tabla.getColumnModel().getColumn(4).setCellRenderer(
            new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(
                        JTable tabla, Object valor, boolean seleccionado,
                        boolean enfocado, int fila, int columna) {

                    JLabel lbl = new JLabel(valor.toString());
                    lbl.setHorizontalAlignment(SwingConstants.CENTER);
                    lbl.setOpaque(true);

                    if (valor.toString().equals("Reparada")) {
                        lbl.setBackground(new Color(200, 240, 220));
                        lbl.setForeground(new Color(15, 110, 86));
                    } else if (valor.toString().equals("En proceso")) {
                        lbl.setBackground(new Color(255, 235, 190));
                        lbl.setForeground(new Color(133, 79, 11));
                    } else {
                        lbl.setBackground(new Color(230, 228, 220));
                        lbl.setForeground(new Color(80, 78, 74));
                    }
                    return lbl;
                }
            }
        );

        // ABRIR ESTADO DE PRENDA AL HACER CLIC
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    String tipo = modelo.getValueAt(fila, 0).toString();
                    dispose();
                    new SupervisorEstadoprenda(tipo);
                }
            }
        });

        // BUSCADOR FILTRA LA TABLA
        txtBuscar.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {

            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }

            private void filtrar() {
                String texto = txtBuscar.getText().toLowerCase();
                DefaultTableModel modeloFiltrado = new DefaultTableModel() {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };
                modeloFiltrado.addColumn("Prenda");
                modeloFiltrado.addColumn("Tecnico");
                modeloFiltrado.addColumn("Cliente");
                modeloFiltrado.addColumn("Fecha");
                modeloFiltrado.addColumn("Estado");

                SupervisorC.cargarTabla(modelo);

                for (int i = 0; i < modelo.getRowCount(); i++) {
                    String prenda  = modelo.getValueAt(i, 0).toString().toLowerCase();
                    String tecnico = modelo.getValueAt(i, 1).toString().toLowerCase();
                    String cliente = modelo.getValueAt(i, 2).toString().toLowerCase();

                    if (prenda.contains(texto) ||
                        tecnico.contains(texto) ||
                        cliente.contains(texto)) {

                        modeloFiltrado.addRow(new Object[]{
                            modelo.getValueAt(i, 0),
                            modelo.getValueAt(i, 1),
                            modelo.getValueAt(i, 2),
                            modelo.getValueAt(i, 3),
                            modelo.getValueAt(i, 4)
                        });
                    }
                }
                tabla.setModel(modeloFiltrado);

                // Volver a poner el renderer al filtrar
                tabla.getColumnModel().getColumn(4).setCellRenderer(
                    new DefaultTableCellRenderer() {
                        @Override
                        public Component getTableCellRendererComponent(
                                JTable tabla, Object valor, boolean seleccionado,
                                boolean enfocado, int fila, int columna) {

                            JLabel lbl = new JLabel(valor.toString());
                            lbl.setHorizontalAlignment(SwingConstants.CENTER);
                            lbl.setOpaque(true);

                            if (valor.toString().equals("Reparada")) {
                                lbl.setBackground(new Color(200, 240, 220));
                                lbl.setForeground(new Color(15, 110, 86));
                            } else if (valor.toString().equals("En proceso")) {
                                lbl.setBackground(new Color(255, 235, 190));
                                lbl.setForeground(new Color(133, 79, 11));
                            } else {
                                lbl.setBackground(new Color(230, 228, 220));
                                lbl.setForeground(new Color(80, 78, 74));
                            }
                            return lbl;
                        }
                    }
                );
            }
        });

        // SCROLL
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(230, 130, 820, 430);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 190, 180)));
        add(scroll);

        setVisible(true);

    } // FIN DEL CONSTRUCTOR

    public static void main(String[] args) {
        new Supervisor();
    }

} // FIN DE LA CLASE