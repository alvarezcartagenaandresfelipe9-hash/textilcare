package textilcare.view;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import textilcare.controlador.SupervisorEstadoprendaC;

public class SupervisorEstadoprenda extends JFrame {

    Color cafe = new Color(181, 137, 103);
    Color fondo = new Color(238, 232, 224);

    public SupervisorEstadoprenda(String tipo) {

        setTitle("Estado de prenda");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(fondo);

        // PANEL LATERAL
        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 190, 650);
        sidebar.setLayout(null);
        sidebar.setBackground(cafe);
        add(sidebar);

        // NOMBRE SUPERVISOR
        JLabel lblNombre = new JLabel("Supervisor Alejandro");
        lblNombre.setBounds(20, 30, 150, 30);
        lblNombre.setForeground(Color.WHITE);
        sidebar.add(lblNombre);

        // BOTON PRENDAS
        JButton btnPrendas = new JButton("Prendas");
        btnPrendas.setBounds(15, 80, 160, 35);
        btnPrendas.setBackground(Color.WHITE);
        btnPrendas.setForeground(cafe);
        btnPrendas.setFont(new Font("Arial", Font.BOLD, 13));
        btnPrendas.setFocusPainted(false);
        btnPrendas.addActionListener(e -> {
            dispose();
            new Supervisor();
        });
        sidebar.add(btnPrendas);

        // BOTON INVENTARIO
        JButton btnInventario = new JButton("Inventario");
        btnInventario.setBounds(15, 125, 160, 35);
        btnInventario.setBackground(Color.WHITE);
        btnInventario.setForeground(cafe);
        btnInventario.setFont(new Font("Arial", Font.BOLD, 13));
        btnInventario.setFocusPainted(false);
        btnInventario.addActionListener(e -> {
            dispose();
            new Supervisorinventario();
        });
        sidebar.add(btnInventario);

        // BOTON TECNICOS
        JButton btnTecnicos = new JButton("Tecnicos");
        btnTecnicos.setBounds(15, 170, 160, 35);
        btnTecnicos.setBackground(Color.WHITE);
        btnTecnicos.setForeground(cafe);
        btnTecnicos.setFont(new Font("Arial", Font.BOLD, 13));
        btnTecnicos.setFocusPainted(false);
        btnTecnicos.addActionListener(e -> {
            dispose();
            new Supervisor();
        });
        sidebar.add(btnTecnicos);

        // BOTON PROVEEDORES
        JButton btnProveedores = new JButton("Proveedores");
        btnProveedores.setBounds(15, 215, 160, 35);
        btnProveedores.setBackground(Color.WHITE);
        btnProveedores.setForeground(cafe);
        btnProveedores.setFont(new Font("Arial", Font.BOLD, 13));
        btnProveedores.setFocusPainted(false);
        btnProveedores.addActionListener(e -> {
            dispose();
            new Provedorsupervisor();
        });
        sidebar.add(btnProveedores);

        // LOGO
        ImageIcon img = new ImageIcon(
                "C:\\Users\\alvar\\OneDrive\\Documentos\\NetBeansProjects\\Clinicaderopa\\icono.jpeg");
        Image imagenEscalada = img.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imagenEscalada));
        lblLogo.setBounds(15, 270, 160, 160);
        sidebar.add(lblLogo);

        // TITULO
        JLabel titulo = new JLabel("Estado de prenda");
        titulo.setBounds(220, 20, 250, 40);
        titulo.setOpaque(true);
        titulo.setBackground(cafe);
        titulo.setForeground(Color.WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(titulo);

        // BUSCAR DATOS EN BD
        Object[] datos = SupervisorEstadoprendaC.buscarPrenda(tipo);

        if (datos == null) {
            JOptionPane.showMessageDialog(null,
                    "No se encontro informacion de la prenda.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            dispose();
            return;
        }

        // EXTRAER DATOS
        String tipoPrenda  = datos[0].toString();
        String fecha       = datos[1].toString();
        String descripcion = datos[2].toString();
        String estado      = datos[3].toString();
        String cliente     = datos[4].toString();
        String tecnico     = datos[5].toString();

        // NOMBRE DE LA PRENDA
        JLabel prenda = new JLabel(tipoPrenda);
        prenda.setBounds(220, 75, 300, 25);
        prenda.setFont(new Font("Arial", Font.BOLD, 16));
        add(prenda);

        // ESTADO ACTUAL
        JLabel lblEstadoActual = new JLabel("Estado actual: " + estado);
        lblEstadoActual.setBounds(220, 105, 300, 20);
        lblEstadoActual.setFont(new Font("Arial", Font.PLAIN, 13));
        lblEstadoActual.setForeground(Color.GRAY);
        add(lblEstadoActual);

        // ── MOSTRAR TARJETAS SEGUN ESTADO ──
        // Pendiente   → 1 tarjeta
        // En proceso  → 2 tarjetas
        // Reparada    → 3 tarjetas

        if (estado.equals("Pendiente")) {

            add(crearTarjeta(220, 135, fecha, cliente, tecnico, descripcion, "Pendiente"));

        } else if (estado.equals("En proceso")) {

            add(crearTarjeta(220, 135, fecha, cliente, tecnico, descripcion, "Pendiente"));
            add(crearTarjeta(460, 135, fecha, cliente, tecnico, descripcion, "En proceso"));

        } else if (estado.equals("Reparada")) {

            add(crearTarjeta(220, 135, fecha, cliente, tecnico, descripcion, "Pendiente"));
            add(crearTarjeta(460, 135, fecha, cliente, tecnico, descripcion, "En proceso"));
            add(crearTarjeta(700, 135, fecha, cliente, tecnico, descripcion, "Reparada"));
        }

        // BOTON VOLVER
        JButton btnVolver = new JButton("← Volver");
        btnVolver.setBounds(220, 550, 120, 35);
        btnVolver.setBackground(cafe);
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFocusPainted(false);
        btnVolver.addActionListener(e -> {
            dispose();
            new Supervisor();
        });
        add(btnVolver);

        setVisible(true);
    }

    // CONSTRUCTOR SIN PARAMETROS para el main
    public SupervisorEstadoprenda() {
        this("Camisa");
    }

    public JPanel crearTarjeta(int x, int y,
            String fecha,
            String cliente,
            String tecnico,
            String descripcion,
            String estado) {

        JPanel tarjeta = new JPanel();
        tarjeta.setBounds(x, y, 220, 400);
        tarjeta.setLayout(null);
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(new LineBorder(new Color(210, 200, 190)));

        // PANEL SUPERIOR COLOR segun estado
        JPanel panelColor = new JPanel();
        panelColor.setBounds(0, 0, 220, 100);
        panelColor.setLayout(null);

        if (estado.equals("Reparada")) {
            panelColor.setBackground(new Color(200, 240, 220));
        } else if (estado.equals("En proceso")) {
            panelColor.setBackground(new Color(255, 235, 190));
        } else {
            panelColor.setBackground(new Color(230, 228, 220));
        }

        // NOMBRE ESTADO en panel superior
        JLabel lblEstadoTop = new JLabel(estado);
        lblEstadoTop.setBounds(0, 35, 220, 30);
        lblEstadoTop.setHorizontalAlignment(SwingConstants.CENTER);
        lblEstadoTop.setFont(new Font("Arial", Font.BOLD, 15));

        if (estado.equals("Reparada")) {
            lblEstadoTop.setForeground(new Color(15, 110, 86));
        } else if (estado.equals("En proceso")) {
            lblEstadoTop.setForeground(new Color(133, 79, 11));
        } else {
            lblEstadoTop.setForeground(new Color(80, 78, 74));
        }

        panelColor.add(lblEstadoTop);
        tarjeta.add(panelColor);

        // FECHA
        JLabel lblFecha = new JLabel("Fecha: " + fecha);
        lblFecha.setBounds(10, 115, 200, 20);
        tarjeta.add(lblFecha);

        // CLIENTE
        JLabel lblCliente = new JLabel("Cliente: " + cliente);
        lblCliente.setBounds(10, 145, 200, 20);
        tarjeta.add(lblCliente);

        // TECNICO
        JLabel lblTecnico = new JLabel("Tecnico: " + tecnico);
        lblTecnico.setBounds(10, 175, 200, 20);
        tarjeta.add(lblTecnico);

        // DESCRIPCION
        JLabel lblDesc = new JLabel("<html>" + descripcion + "</html>");
        lblDesc.setBounds(10, 210, 200, 60);
        lblDesc.setForeground(Color.GRAY);
        tarjeta.add(lblDesc);

        return tarjeta;
    }

    public static void main(String[] args) {
        new SupervisorEstadoprenda();
    }
}