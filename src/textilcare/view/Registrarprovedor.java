package textilcare.view;

import javax.swing.*;
import java.awt.*;
import textilcare.controlador.RegistrarprovedorC;

public class Registrarprovedor extends JFrame {

    public Registrarprovedor() {
        setTitle("Registrar Proveedor");
        setSize(500, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        Color cafe = new Color(190, 150, 110);

        // TITULO
        JLabel titulo = new JLabel("Registrar Proveedor");
        titulo.setBounds(140, 20, 220, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(titulo);

        // NOMBRE EMPRESA
        JLabel lblEmpresa = new JLabel("Nombre de la empresa:");
        lblEmpresa.setBounds(40, 70, 200, 25);
        add(lblEmpresa);
        JTextField txtEmpresa = new JTextField();
        txtEmpresa.setBounds(40, 100, 400, 30);
        add(txtEmpresa);

        // NIT
        JLabel lblNit = new JLabel("NIT:");
        lblNit.setBounds(40, 140, 200, 25);
        add(lblNit);
        JTextField txtNit = new JTextField();
        txtNit.setBounds(40, 170, 400, 30);
        add(txtNit);

        // SUPERVISOR
        JLabel lblSupervisor = new JLabel("Supervisor:");
        lblSupervisor.setBounds(40, 210, 200, 25);
        add(lblSupervisor);
        JComboBox<String> cmbSupervisor = new JComboBox<>();
        cmbSupervisor.addItem("-- Seleccione --");
        cmbSupervisor.addItem("Maicol Chaparro");
        cmbSupervisor.addItem("Laura Torres");
        cmbSupervisor.addItem("Pedro Gomez");
        cmbSupervisor.setBounds(40, 240, 400, 30);
        add(cmbSupervisor);

        // CORREO
        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(40, 280, 200, 25);
        add(lblCorreo);
        JTextField txtCorreo = new JTextField();
        txtCorreo.setBounds(40, 310, 400, 30);
        add(txtCorreo);

        // TELEFONO
        JLabel lblTelefono = new JLabel("Telefono:");
        lblTelefono.setBounds(40, 350, 200, 25);
        add(lblTelefono);
        JTextField txtTelefono = new JTextField();
        txtTelefono.setBounds(40, 380, 400, 30);
        add(txtTelefono);

        // PRODUCTOS
        JLabel lblProductos = new JLabel("Productos:");
        lblProductos.setBounds(40, 420, 200, 25);
        add(lblProductos);
        JTextField txtProductos = new JTextField();
        txtProductos.setBounds(40, 450, 400, 30);
        add(txtProductos);

        // ESTADO
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(40, 490, 200, 25);
        add(lblEstado);
        JComboBox<String> cmbEstado = new JComboBox<>();
        cmbEstado.addItem("-- Seleccione --");
        cmbEstado.addItem("Activo");
        cmbEstado.addItem("Inactivo");
        cmbEstado.setBounds(40, 520, 400, 30);
        add(cmbEstado);

        // BOTON GUARDAR
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(80, 570, 120, 35);
        btnGuardar.setBackground(cafe);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.addActionListener(e ->
            RegistrarprovedorC.guardar(
                txtEmpresa, txtNit, cmbSupervisor,
                txtCorreo, txtTelefono, txtProductos,
                cmbEstado
            )
        );
        add(btnGuardar);

        // BOTON CANCELAR
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(260, 570, 120, 35);
        btnCancelar.addActionListener(e -> dispose());
        add(btnCancelar);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Registrarprovedor();
    }
}