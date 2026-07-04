package textilcare.administrador.view;

import textilcare.administradorC.AdministradorC;
import textilcare.administradorC.RegistroUsuarioC;
import javax.swing.*;
import java.awt.*;

public class RegistroUsuarioView extends JFrame {

    private JTextField txtNombre;
    private JTextField txtCorreo;
    private JTextField txtTelefono;
    private JTextField txtExtra;
    private JButton    btnGuardar;
    private JButton    btnCancelar;

    public RegistroUsuarioView(String rol, AdministradorC adminControlador) {

        setTitle("Registrar " + rol);
        setSize(500, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(238, 232, 224));

        Color cafe = new Color(181, 137, 103);

        // ── TÍTULO ────────────────────────────────────────────────────────
        JLabel titulo = new JLabel("Registrar " + rol, SwingConstants.CENTER);
        titulo.setBounds(0, 0, 500, 50);
        titulo.setFont(new Font("Serif", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setBackground(cafe);
        titulo.setOpaque(true);
        add(titulo);

        // ── IMAGEN ────────────────────────────────────────────────────────
        ImageIcon img = new ImageIcon(
                "C:\\Users\\alvar\\OneDrive\\Documentos\\NetBeansProjects\\Clinicaderopa\\icono.jpeg");
        Image imgEscalada = img.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(imgEscalada), SwingConstants.CENTER);
        imgLabel.setBounds(205, 55, 90, 90);
        add(imgLabel);

        // ── NOMBRE ────────────────────────────────────────────────────────
        JLabel lblNombre = new JLabel("Nombre completo:");
        lblNombre.setBounds(40, 160, 200, 25);
        lblNombre.setFont(new Font("Serif", Font.PLAIN, 15));
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(40, 188, 400, 35);
        add(txtNombre);

        // ── CORREO ───────────────────────────────────────────────────────
        JLabel lblCorreo = new JLabel("Correo electrónico:");
        lblCorreo.setBounds(40, 235, 200, 25);
        lblCorreo.setFont(new Font("Serif", Font.PLAIN, 15));
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(40, 263, 400, 35);
        add(txtCorreo);

        // ── TELÉFONO ─────────────────────────────────────────────────────
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(40, 310, 200, 25);
        lblTelefono.setFont(new Font("Serif", Font.PLAIN, 15));
        add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(40, 338, 400, 35);
        add(txtTelefono);

        // ── CAMPO EXTRA según rol ─────────────────────────────────────────
        String labelExtra = switch (rol) {
            case "Técnico"    -> "Especialidad:";
            case "Vendedor"   -> "Zona de trabajo:";
            case "Supervisor" -> "Área a supervisar:";
            default           -> "Observaciones:";
        };

        JLabel lblExtra = new JLabel(labelExtra);
        lblExtra.setBounds(40, 385, 200, 25);
        lblExtra.setFont(new Font("Serif", Font.PLAIN, 15));
        add(lblExtra);

        txtExtra = new JTextField();
        txtExtra.setBounds(40, 413, 400, 35);
        add(txtExtra);

        // ── BOTÓN GUARDAR ─────────────────────────────────────────────────
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(90, 475, 130, 40);
        btnGuardar.setBackground(cafe);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Serif", Font.BOLD, 15));
        btnGuardar.setFocusPainted(false);
        add(btnGuardar);

        // ── BOTÓN CANCELAR ────────────────────────────────────────────────
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(260, 475, 130, 40);
        btnCancelar.setBackground(Color.WHITE);
        btnCancelar.setForeground(cafe);
        btnCancelar.setFont(new Font("Serif", Font.BOLD, 15));
        btnCancelar.setFocusPainted(false);
        add(btnCancelar);

        // ── CONECTAR CONTROLADOR ──────────────────────────────────────────
        new RegistroUsuarioC(this, adminControlador, rol);

        setVisible(true);
    }

    // ── GETTERS ───────────────────────────────────────────────────────────
    public JTextField getTxtNombre()   { return txtNombre; }
    public JTextField getTxtCorreo()   { return txtCorreo; }
    public JTextField getTxtTelefono() { return txtTelefono; }
    public JTextField getTxtExtra()    { return txtExtra; }
    public JButton    getBtnGuardar()  { return btnGuardar; }
    public JButton    getBtnCancelar() { return btnCancelar; }

    // ── LIMPIAR ───────────────────────────────────────────────────────────
    public void limpiarFormulario() {
        txtNombre.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtExtra.setText("");
    }

    // ── MAIN (para probar el formulario solo) ─────────────────────────────
    public static void main(String[] args) {
        new RegistroUsuarioView("Cliente", null);
    }
}