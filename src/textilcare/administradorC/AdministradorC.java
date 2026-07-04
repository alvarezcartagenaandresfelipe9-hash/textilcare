  package textilcare.administradorC;

import textilcare.administrador.view.AdministradorView;
import textilcare.administrador.view.RegistroUsuarioView;
import javax.swing.table.DefaultTableModel;

public class AdministradorC {

    private AdministradorView vista;
    private String seccionActual = "Cliente";

    private static final String[] COL_CLIENTES     = {"Nombre", "Correo", "Teléfono", "Fecha registro", "Estado"};
    private static final String[] COL_SUPERVISORES = {"Nombre", "Correo", "Teléfono", "Área",           "Estado"};
    private static final String[] COL_TECNICOS     = {"Nombre", "Correo", "Teléfono", "Especialidad",   "Estado"};
    private static final String[] COL_VENDEDORES   = {"Nombre", "Correo", "Teléfono", "Zona",           "Estado"};

    public AdministradorC(AdministradorView vista) {
        this.vista = vista;
        inicializarEventos();
        mostrarClientes();
    }

    // ── EVENTOS ───────────────────────────────────────────────────────────
    private void inicializarEventos() {
        vista.getBtnClientes().addActionListener(e     -> mostrarClientes());
        vista.getBtnSupervisores().addActionListener(e -> mostrarSupervisores());
        vista.getBtnTecnicos().addActionListener(e     -> mostrarTecnicos());
        vista.getBtnVendedores().addActionListener(e   -> mostrarVendedores());
        vista.getBtnRegistrar().addActionListener(e    -> abrirFormulario());

        vista.getTxtBuscar().addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                filtrarTabla(vista.getTxtBuscar().getText().trim());
            }
        });
    }

    // ── SECCIONES ─────────────────────────────────────────────────────────
    private void mostrarClientes() {
        seccionActual = "Cliente";
        vista.configurarTabla("Clientes registrados", COL_CLIENTES);
        DefaultTableModel m = vista.getModeloTabla();
        m.addRow(new Object[]{"Carlos Perez",   "carlos@gmail.com",  "3001234567", "2026-01-10", "Activo"});
        m.addRow(new Object[]{"Maria Lopez",    "maria@gmail.com",   "3109876543", "2026-02-15", "Activo"});
        m.addRow(new Object[]{"Juan Garcia",    "juan@gmail.com",    "3205556677", "2026-03-20", "Activo"});
        m.addRow(new Object[]{"Ana Martinez",   "ana@gmail.com",     "3154443322", "2026-04-05", "Activo"});
        m.addRow(new Object[]{"Luis Rodriguez", "luis@gmail.com",    "3187778899", "2026-05-12", "Inactivo"});
    }

    private void mostrarSupervisores() {
        seccionActual = "Supervisor";
        vista.configurarTabla("Supervisores registrados", COL_SUPERVISORES);
        DefaultTableModel m = vista.getModeloTabla();
        m.addRow(new Object[]{"Maicol Chaparro", "maicol@gmail.com", "3201112233", "Producción", "Activo"});
        m.addRow(new Object[]{"Laura Torres",    "laura@gmail.com",  "3134445566", "Calidad",    "Activo"});
        m.addRow(new Object[]{"Pedro Gomez",     "pedro@gmail.com",  "3167778899", "Logística",  "Activo"});
    }

    private void mostrarTecnicos() {
        seccionActual = "Técnico";
        vista.configurarTabla("Técnicos registrados", COL_TECNICOS);
        DefaultTableModel m = vista.getModeloTabla();
        m.addRow(new Object[]{"Daniel",    "daniel@gmail.com",    "3201234567", "Costura",    "Activo"});
        m.addRow(new Object[]{"Jose",      "jose@gmail.com",      "3112345678", "Bordado",    "Activo"});
        m.addRow(new Object[]{"Adriana",   "adriana@gmail.com",   "3223456789", "Planchado",  "Activo"});
        m.addRow(new Object[]{"Alejandra", "alejandra@gmail.com", "3134567890", "Costura",    "Activo"});
        m.addRow(new Object[]{"Salome",    "salome@gmail.com",    "3145678901", "Tintorería", "Activo"});
        m.addRow(new Object[]{"Dana",      "dana@gmail.com",      "3156789012", "Bordado",    "Inactivo"});
    }

    private void mostrarVendedores() {
        seccionActual = "Vendedor";
        vista.configurarTabla("Vendedores registrados", COL_VENDEDORES);
        DefaultTableModel m = vista.getModeloTabla();
        m.addRow(new Object[]{"Pedro Vendedor", "pedro@gmail.com", "3154443322", "Norte", "Inactivo"});
    }

    // ── ABRIR FORMULARIO ──────────────────────────────────────────────────
    private void abrirFormulario() {
        new RegistroUsuarioView(seccionActual, this);
    }

    // ── GUARDAR (llamado desde RegistroUsuarioC) ──────────────────────────
    public void guardarUsuario(String nombre, String correo, String telefono, String extra, String rol) {
        DefaultTableModel m = vista.getModeloTabla();
        m.addRow(new Object[]{nombre, correo, telefono, extra, "Activo"});
    }

    // ── BUSCADOR ──────────────────────────────────────────────────────────
    private void filtrarTabla(String texto) {
        DefaultTableModel m = vista.getModeloTabla();
        if (texto.isEmpty()) return;
        for (int i = m.getRowCount() - 1; i >= 0; i--) {
            for (int j = 0; j < m.getColumnCount(); j++) {
                Object val = m.getValueAt(i, j);
                if (val != null && val.toString().toLowerCase().contains(texto.toLowerCase())) {
                    break;
                }
            }
        }
    }
}