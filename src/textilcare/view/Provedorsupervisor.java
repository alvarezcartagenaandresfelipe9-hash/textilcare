package textilcare.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import textilcare.controlador.ProvedorsupervisorC;

public class Provedorsupervisor extends JFrame {

    public Provedorsupervisor() {

        setTitle("Sistema de Proveedores");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        Color cafe = new Color(190, 150, 110);

        // PANEL IZQUIERDO
        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBounds(0, 0, 180, 600);
        menu.setBackground(cafe);
        add(menu);

        JLabel lblBienvenido = new JLabel("Bienvenido");
        lblBienvenido.setBounds(45, 20, 100, 20);
        lblBienvenido.setForeground(Color.WHITE);
        menu.add(lblBienvenido);

        JLabel lblNombre = new JLabel("Maicol Chaparro");
        lblNombre.setBounds(35, 50, 120, 20);
        lblNombre.setForeground(Color.WHITE);
        menu.add(lblNombre);

        // BOTON PRENDAS
        JButton btnPrendas = new JButton("Prendas");
        btnPrendas.setBounds(10, 90, 160, 35);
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
        btnInventario.setBounds(10, 135, 160, 35);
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
        btnTecnicos.setBounds(10, 180, 160, 35);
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
        btnProveedores.setBounds(10, 225, 160, 35);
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
        logo.setBounds(15, 275, 150, 150);
        menu.add(logo);

        // TITULO
        JLabel titulo = new JLabel("Proveedores");
        titulo.setBounds(380, 20, 150, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(titulo);

        // TARJETA 1 - TOTAL REGISTRADOS
        JPanel tarjeta1 = new JPanel();
        tarjeta1.setBounds(220, 80, 180, 80);
        tarjeta1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        final JLabel n1 = new JLabel(String.valueOf(ProvedorsupervisorC.contarTotal()));
        n1.setFont(new Font("Arial", Font.BOLD, 24));
        JLabel t1 = new JLabel("Registrados");
        tarjeta1.add(n1);
        tarjeta1.add(t1);
        add(tarjeta1);

        // TARJETA 2 - ACTIVOS
        JPanel tarjeta2 = new JPanel();
        tarjeta2.setBounds(430, 80, 180, 80);
        tarjeta2.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        final JLabel n2 = new JLabel(String.valueOf(ProvedorsupervisorC.contarActivos()));
        n2.setFont(new Font("Arial", Font.BOLD, 24));
        JLabel t2 = new JLabel("Activos");
        tarjeta2.add(n2);
        tarjeta2.add(t2);
        add(tarjeta2);

        // TARJETA 3 - NUEVOS HOY
        JPanel tarjeta3 = new JPanel();
        tarjeta3.setBounds(640, 80, 180, 80);
        tarjeta3.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        final JLabel n3 = new JLabel(String.valueOf(ProvedorsupervisorC.contarNuevos()));
        n3.setFont(new Font("Arial", Font.BOLD, 24));
        JLabel t3 = new JLabel("Nuevos hoy");
        tarjeta3.add(n3);
        tarjeta3.add(t3);
        add(tarjeta3);

        // BOTON NUEVO PROVEEDOR
        JButton btnNuevo = new JButton("Nuevo proveedor");
        btnNuevo.setBounds(340, 180, 180, 35);
        btnNuevo.addActionListener(e -> {
            new Registrarprovedor();
        });
        add(btnNuevo);

        // TABLA
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        modelo.addColumn("Nombre empresa");
        modelo.addColumn("NIT");
        modelo.addColumn("Telefono");
        modelo.addColumn("Correo");
        modelo.addColumn("Productos");
        modelo.addColumn("Estado");
        modelo.addColumn("Supervisor");

        ProvedorsupervisorC.cargarTabla(modelo);

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(30);
        tabla.setFont(new Font("Arial", Font.PLAIN, 13));
        tabla.getTableHeader().setBackground(cafe);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(220, 240, 620, 230);
        add(scroll);

        // BOTON CAMBIAR ESTADO
        JButton btnEditar = new JButton("Cambiar estado");
        btnEditar.setBounds(340, 480, 180, 35);
        btnEditar.setBackground(cafe);
        btnEditar.setForeground(Color.WHITE);
        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(null,
                        "Selecciona un proveedor de la tabla primero.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String empresa = (String) modelo.getValueAt(fila, 0);
            String estadoActual = (String) modelo.getValueAt(fila, 5);
            String nuevoEstado = estadoActual.equals("Activo") ? "Inactivo" : "Activo";

            int opcion = JOptionPane.showConfirmDialog(null,
                    "Proveedor: " + empresa + "\n"
                    + "Estado actual: " + estadoActual + "\n"
                    + "¿Deseas cambiarlo a: " + nuevoEstado + "?",
                    "Cambiar estado",
                    JOptionPane.YES_NO_OPTION);

            if (opcion == JOptionPane.YES_OPTION) {
                ProvedorsupervisorC.cambiarEstado(empresa, nuevoEstado);

                // Recargar tabla y tarjetas
                ProvedorsupervisorC.cargarTabla(modelo);
                n1.setText(String.valueOf(ProvedorsupervisorC.contarTotal()));
                n2.setText(String.valueOf(ProvedorsupervisorC.contarActivos()));
                n3.setText(String.valueOf(ProvedorsupervisorC.contarNuevos()));
            }
        });
        add(btnEditar);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Provedorsupervisor();
    }
}
