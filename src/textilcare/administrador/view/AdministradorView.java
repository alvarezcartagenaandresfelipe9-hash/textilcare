package textilcare.administrador.view;

import textilcare.administradorC.AdministradorC;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class AdministradorView extends JFrame {

    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JButton btnClientes;
    private JButton btnSupervisores;
    private JButton btnTecnicos;
    private JButton btnVendedores;
    private JButton btnRegistrar;
    private JTextField txtBuscar;
    private JLabel lblTitulo;

    public AdministradorView() {

        setTitle("SETALPRO - Administrador");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        Color cafe  = new Color(181, 137, 103);
        Color fondo = new Color(238, 232, 224);
        getContentPane().setBackground(fondo);

        // ── PANEL IZQUIERDO ───────────────────────────────────────────────
        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBounds(0, 0, 200, 650);
        menu.setBackground(cafe);
        add(menu);

        JLabel lblNombre = new JLabel("Administrador");
        lblNombre.setBounds(25, 30, 150, 30);
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
        menu.add(lblNombre);

        btnClientes     = crearBotonMenu("Clientes",     80,  cafe);
        btnSupervisores = crearBotonMenu("Supervisores", 125, cafe);
        btnTecnicos     = crearBotonMenu("Técnicos",     170, cafe);
        btnVendedores   = crearBotonMenu("Vendedores",   215, cafe);

        menu.add(btnClientes);
        menu.add(btnSupervisores);
        menu.add(btnTecnicos);
        menu.add(btnVendedores);

        ImageIcon img = new ImageIcon(
                "C:\\Users\\alvar\\OneDrive\\Documentos\\NetBeansProjects\\Clinicaderopa\\icono.jpeg");
        Image imgEscalada = img.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(imgEscalada));
        logo.setBounds(25, 290, 150, 150);
        menu.add(logo);

        // ── PANEL DERECHO ─────────────────────────────────────────────────
        lblTitulo = new JLabel("Clientes registrados");
        lblTitulo.setBounds(230, 20, 350, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        add(lblTitulo);

        btnRegistrar = new JButton("+ Registrar");
        btnRegistrar.setBounds(230, 70, 160, 35);
        btnRegistrar.setBackground(cafe);
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 13));
        btnRegistrar.setFocusPainted(false);
        add(btnRegistrar);

        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setBounds(700, 75, 60, 25);
        add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(760, 70, 250, 30);
        add(txtBuscar);

        // ── TABLA ─────────────────────────────────────────────────────────
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Rol");
        modeloTabla.addColumn("Correo");
        modeloTabla.addColumn("Teléfono");
        modeloTabla.addColumn("Estado");

        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(35);
        tabla.setFont(new Font("Arial", Font.PLAIN, 14));
        tabla.setBackground(Color.WHITE);
        tabla.setGridColor(new Color(220, 215, 210));

        tabla.getTableHeader().setBackground(cafe);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 35));

        tabla.getColumnModel().getColumn(4).setCellRenderer(
                new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(
                            JTable t, Object valor, boolean sel,
                            boolean foc, int fila, int col) {
                        JLabel lbl = new JLabel(valor != null ? valor.toString() : "");
                        lbl.setHorizontalAlignment(SwingConstants.CENTER);
                        lbl.setOpaque(true);
                        String v = valor != null ? valor.toString() : "";
                        switch (v) {
                            case "Activo":
                                lbl.setBackground(new Color(200, 240, 220));
                                lbl.setForeground(new Color(15, 110, 86));
                                break;
                            case "Inactivo":
                                lbl.setBackground(new Color(255, 220, 220));
                                lbl.setForeground(new Color(150, 30, 30));
                                break;
                            default:
                                lbl.setBackground(new Color(230, 228, 220));
                                lbl.setForeground(new Color(80, 78, 74));
                        }
                        return lbl;
                    }
                });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(230, 130, 820, 430);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 190, 180)));
        add(scroll);

        // ── CONECTAR CONTROLADOR ──────────────────────────────────────────
        new AdministradorC(this);

        setVisible(true);
    }

    private JButton crearBotonMenu(String texto, int y, Color cafe) {
        JButton btn = new JButton(texto);
        btn.setBounds(20, y, 160, 35);
        btn.setBackground(Color.WHITE);
        btn.setForeground(cafe);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        return btn;
    }

    // ── GETTERS ───────────────────────────────────────────────────────────
    public DefaultTableModel getModeloTabla()    { return modeloTabla; }
    public JTable            getTabla()          { return tabla; }
    public JButton           getBtnClientes()    { return btnClientes; }
    public JButton           getBtnSupervisores(){ return btnSupervisores; }
    public JButton           getBtnTecnicos()    { return btnTecnicos; }
    public JButton           getBtnVendedores()  { return btnVendedores; }
    public JButton           getBtnRegistrar()   { return btnRegistrar; }
    public JTextField        getTxtBuscar()      { return txtBuscar; }
    public JLabel            getLblTitulo()      { return lblTitulo; }

    public void configurarTabla(String titulo, String[] columnas) {
        lblTitulo.setText(titulo);
        modeloTabla.setRowCount(0);
        modeloTabla.setColumnCount(0);
        for (String col : columnas) {
            modeloTabla.addColumn(col);
        }
    }

    public static void main(String[] args) {
        new AdministradorView();
    }
}