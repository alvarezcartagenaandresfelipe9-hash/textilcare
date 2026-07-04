/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package textilcare.tecnico.view;


import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import textilcare.tecnicoC.TecnicoC;

public class Tecnico extends JFrame {

    // id del tecnico logueado (por ahora Daniel = 1)
    private int idTecnico = 1;

    public Tecnico() {
        setTitle("Tecnico Daniel");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Color cafe = new Color(181, 137, 103);
        Color fondo = new Color(238, 232, 224);

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBackground(cafe);
        sidebar.setLayout(null);

        JLabel lblNombre = new JLabel("<html><center>Hola, Daniel<br>Tecnico</center></html>");
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setFont(new Font("Serif", Font.PLAIN, 15));
        lblNombre.setHorizontalAlignment(SwingConstants.CENTER);
        lblNombre.setBounds(10, 30, 180, 60);
        sidebar.add(lblNombre);

        JButton btnMisPrendas = new JButton("Mis Reparaciones");
        btnMisPrendas.setBounds(20, 120, 160, 40);
        btnMisPrendas.setBackground(Color.WHITE);
        btnMisPrendas.setForeground(cafe);
        btnMisPrendas.setFont(new Font("Serif", Font.BOLD, 13));
        btnMisPrendas.setFocusPainted(false);
        btnMisPrendas.setBorder(new LineBorder(Color.WHITE, 1, true));
        btnMisPrendas.addActionListener(e -> {
            dispose();
            new Tecnico();
        });
        sidebar.add(btnMisPrendas);

        // LOGO
        ImageIcon img = new ImageIcon(
                "C:\\Users\\alvar\\OneDrive\\Documentos\\NetBeansProjects\\Clinicaderopa\\icono.jpeg");
        Image imagenEscalada = img.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(imagenEscalada));
        logo.setBounds(25, 200, 150, 150);
        sidebar.add(logo);

        add(sidebar, BorderLayout.WEST);

        // PANEL DERECHO
        JPanel panelDerecho = new JPanel();
        panelDerecho.setBackground(fondo);
        panelDerecho.setLayout(null);

        // TITULO
        JLabel titulo = new JLabel("Mis prendas asignadas");
        titulo.setFont(new Font("Serif", Font.BOLD, 20));
        titulo.setForeground(new Color(100, 70, 40));
        titulo.setBounds(20, 20, 400, 35);
        panelDerecho.add(titulo);

        // AVISO
        JLabel aviso = new JLabel("  Solo ves las prendas asignadas a ti.");
        aviso.setFont(new Font("Serif", Font.PLAIN, 13));
        aviso.setForeground(new Color(24, 95, 165));
        aviso.setBackground(new Color(220, 235, 255));
        aviso.setOpaque(true);
        aviso.setBounds(20, 65, 840, 30);
        panelDerecho.add(aviso);

        // MODELO TABLA
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int f, int c) { return false; }
        };

        modelo.addColumn("ID");
        modelo.addColumn("Prenda");
        modelo.addColumn("Cliente");
        modelo.addColumn("Fecha");
        modelo.addColumn("Estado");

        // CARGAR PRENDAS DEL TECNICO DESDE BD
        TecnicoC.cargarTabla(modelo, idTecnico);

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(38);
        tabla.setFont(new Font("Serif", Font.PLAIN, 14));
        tabla.setBackground(Color.WHITE);
        tabla.setGridColor(new Color(220, 215, 210));
        tabla.setSelectionBackground(new Color(245, 238, 230));

        // Ocultar columna ID
        tabla.getColumnModel().getColumn(0).setMinWidth(0);
        tabla.getColumnModel().getColumn(0).setMaxWidth(0);
        tabla.getColumnModel().getColumn(0).setWidth(0);

        // ENCABEZADO
        tabla.getTableHeader().setBackground(cafe);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Serif", Font.BOLD, 14));
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 38));

        // COLORES ESTADO
        tabla.getColumnModel().getColumn(4).setCellRenderer(
            new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable t, Object val,
                        boolean sel, boolean foc, int fila, int col) {
                    JLabel lbl = new JLabel(val.toString(), SwingConstants.CENTER);
                    lbl.setOpaque(true);
                    lbl.setFont(new Font("Serif", Font.BOLD, 13));
                    if (val.toString().equals("Reparada")) {
                        lbl.setBackground(new Color(200, 240, 220));
                        lbl.setForeground(new Color(15, 110, 86));
                    } else if (val.toString().equals("En proceso")) {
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

        // CLICK EN FILA ABRE FORMULARIO
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    int idPrenda = (int) modelo.getValueAt(fila, 0);
                    String tipoPrenda = modelo.getValueAt(fila, 1).toString();
                    new TecnicoFormulario(idPrenda, tipoPrenda, idTecnico, modelo);
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 105, 840, 480);
        scroll.setBorder(new LineBorder(new Color(200, 190, 180), 1));
        panelDerecho.add(scroll);

        add(panelDerecho, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Tecnico();
    }
}