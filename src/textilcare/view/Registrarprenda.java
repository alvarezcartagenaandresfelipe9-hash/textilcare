package textilcare.view;
import javax.swing.*;
import java.awt.*;
import textilcare.controlador.RegistrarprendaC;

public class Registrarprenda extends JFrame {

    public Registrarprenda() {
        setTitle("Registrar Prenda");
        setSize(500, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        Color cafe = new Color(181, 137, 103);

        // TITULO
        JLabel titulo = new JLabel("Registrar Prenda");
        titulo.setBounds(150, 20, 200, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(titulo);

        // LOGO
        ImageIcon img = new ImageIcon(
                "C:\\Users\\alvar\\OneDrive\\Documentos\\NetBeansProjects\\Clinicaderopa\\icono.jpeg");
        Image imagenEscalada = img.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imagenEscalada));
        lblLogo.setBounds(190, 60, 100, 100);
        add(lblLogo);

        // TIPO DE PRENDA
        JLabel lblTipo = new JLabel("Tipo de prenda:");
        lblTipo.setBounds(40, 180, 150, 25);
        add(lblTipo);
        JComboBox<String> cmbTipo = new JComboBox<>();
        cmbTipo.addItem("-- Seleccione --");
        cmbTipo.addItem("Camisa");
        cmbTipo.addItem("Pantalon");
        cmbTipo.addItem("Vestido");
        cmbTipo.addItem("Chaqueta");
        cmbTipo.addItem("Abrigo");
        cmbTipo.addItem("Falda");
        cmbTipo.addItem("Blusa");
        cmbTipo.addItem("Traje");
        cmbTipo.addItem("Otro");
        cmbTipo.setBounds(40, 210, 400, 30);
        add(cmbTipo);

        // CLIENTE
        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(40, 255, 150, 25);
        add(lblCliente);
        JComboBox<String> cmbCliente = new JComboBox<>();
        cmbCliente.addItem("-- Seleccione --");
        cmbCliente.addItem("Carlos Perez");
        cmbCliente.addItem("Maria Lopez");
        cmbCliente.addItem("Juan Garcia");
        cmbCliente.addItem("Ana Martinez");
        cmbCliente.addItem("Luis Rodriguez");
        cmbCliente.setBounds(40, 285, 400, 30);
        add(cmbCliente);

        // TECNICO
        JLabel lblTecnico = new JLabel("Tecnico:");
        lblTecnico.setBounds(40, 330, 150, 25);
        add(lblTecnico);
        JComboBox<String> cmbTecnico = new JComboBox<>();
        cmbTecnico.addItem("-- Seleccione --");
        cmbTecnico.addItem("Daniel");
        cmbTecnico.addItem("Jose");
        cmbTecnico.addItem("Adriana");
        cmbTecnico.addItem("Alejandra");
        cmbTecnico.addItem("Salome");
        cmbTecnico.addItem("Dana");
        cmbTecnico.setBounds(40, 360, 400, 30);
        add(cmbTecnico);

        // FECHA
        JLabel lblFecha = new JLabel("Fecha de ingreso:");
        lblFecha.setBounds(40, 405, 150, 25);
        add(lblFecha);

        JComboBox<String> cmbDia = new JComboBox<>();
        cmbDia.addItem("Dia");
        for (int i = 1; i <= 31; i++) {
            cmbDia.addItem(String.valueOf(i));
        }
        cmbDia.setBounds(40, 435, 80, 30);
        add(cmbDia);

        JComboBox<String> cmbMes = new JComboBox<>();
        cmbMes.addItem("Mes");
        cmbMes.addItem("Enero");
        cmbMes.addItem("Febrero");
        cmbMes.addItem("Marzo");
        cmbMes.addItem("Abril");
        cmbMes.addItem("Mayo");
        cmbMes.addItem("Junio");
        cmbMes.addItem("Julio");
        cmbMes.addItem("Agosto");
        cmbMes.addItem("Septiembre");
        cmbMes.addItem("Octubre");
        cmbMes.addItem("Noviembre");
        cmbMes.addItem("Diciembre");
        cmbMes.setBounds(130, 435, 130, 30);
        add(cmbMes);

        JComboBox<String> cmbAnio = new JComboBox<>();
        cmbAnio.addItem("Año");
        for (int i = 2026; i <= 2030; i++) {
            cmbAnio.addItem(String.valueOf(i));
        }
        cmbAnio.setBounds(270, 435, 170, 30);
        add(cmbAnio);

        // DESCRIPCION
        JLabel lblDescripcion = new JLabel("Descripcion:");
        lblDescripcion.setBounds(40, 480, 150, 25);
        add(lblDescripcion);
        JTextArea txtDescripcion = new JTextArea();
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
        scrollDescripcion.setBounds(40, 510, 400, 80);
        add(scrollDescripcion);

        // BOTON GUARDAR
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(80, 615, 120, 35);
        btnGuardar.setBackground(cafe);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.addActionListener(e ->
            RegistrarprendaC.guardar(
                cmbTipo, cmbCliente, cmbTecnico,
                cmbDia, cmbMes, cmbAnio,
                txtDescripcion
            )
        );
        add(btnGuardar);

        // BOTON CANCELAR
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(260, 615, 120, 35);
        btnCancelar.addActionListener(e -> dispose());
        add(btnCancelar);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Registrarprenda();
    }
}