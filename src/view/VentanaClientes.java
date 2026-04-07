package view;
 
import controller.ControladorCliente;
import dto.ClienteDTO;
 
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaClientes extends JFrame {
 
    private final ControladorCliente ctrl = new ControladorCliente();
 
    private JTextField txtId, txtNombre, txtApellido, txtEdad, txtTelefono;
    private JComboBox<String> cmbTipo;
    private JTextField txtBuscar;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblEstado;
 
    public VentanaClientes() {
        setTitle("DON APARATO - Gestion de Clientes");
        setSize(700, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
 
        add(panelFormulario(), BorderLayout.NORTH);
        add(panelTabla(), BorderLayout.CENTER);
        add(panelBotones(), BorderLayout.SOUTH);
 
        cargarTabla(ctrl.obtenerClientes());
    }
 
    private JPanel panelFormulario() {
        JPanel p = new JPanel(new GridLayout(3, 4, 6, 6));
        p.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));
 
        txtId = new JTextField(); txtId.setEditable(false); txtId.setBackground(Color.LIGHT_GRAY);
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtEdad = new JTextField();
        txtTelefono = new JTextField();
        cmbTipo = new JComboBox<>(new String[]{"Sin tipo", "A", "B", "C"});
 
        txtBuscar = new JTextField();
 
        p.add(new JLabel("ID:")); p.add(txtId);
        p.add(new JLabel("Nombre:")); p.add(txtNombre);
        p.add(new JLabel("Apellido:")); p.add(txtApellido);
        p.add(new JLabel("Edad:")); p.add(txtEdad);
        p.add(new JLabel("Telefono:")); p.add(txtTelefono);
        p.add(new JLabel("Tipo:")); p.add(cmbTipo);
        p.add(new JLabel("Buscar:")); p.add(txtBuscar);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscar());
        p.add(btnBuscar);
        p.add(new JLabel()); 
 
        return p;
    }

    private JScrollPane panelTabla() {
        modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Apellido", "Edad", "Telefono", "Tipo"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) cargarFila();
        });
        return new JScrollPane(tabla);
    }
 
    private JPanel panelBotones() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        lblEstado = new JLabel(" ");
 
        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnRecargar = new JButton("Recargar");
 
        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnRecargar.addActionListener(e -> cargarTabla(ctrl.obtenerClientes()));
 
        for (JButton b : new JButton[]{btnGuardar, btnActualizar, btnEliminar, btnLimpiar, btnRecargar})
            p.add(b);
 
        JPanel pOut = new JPanel(new BorderLayout());
        pOut.add(p, BorderLayout.CENTER);
        pOut.add(lblEstado, BorderLayout.SOUTH);
        return pOut;
    }
 
    private void guardar() {
        if (txtNombre.getText().trim().isEmpty()) { estado("Nombre obligatorio."); return; }
        try {
            String tipo = cmbTipo.getSelectedItem().toString().equals("Sin tipo") ? "" :
                          cmbTipo.getSelectedItem().toString();
            String msg = ctrl.agregarCliente(
                txtNombre.getText().trim(), txtApellido.getText().trim(),
                Integer.parseInt(txtEdad.getText().trim()),
                txtTelefono.getText().trim(), tipo);
            estado(msg);
            cargarTabla(ctrl.obtenerClientes());
            limpiarFormulario();
        } catch (NumberFormatException ex) {
            estado("Edad debe ser un numero entero.");
        }
    }
 
    private void actualizar() {
        if (txtId.getText().isEmpty()) { estado("Selecciona un cliente de la tabla."); return; }
        try {
            String tipo = cmbTipo.getSelectedItem().toString().equals("Sin tipo") ? "" :
                          cmbTipo.getSelectedItem().toString();
            String msg = ctrl.actualizarCliente(
                Integer.parseInt(txtId.getText()),
                txtNombre.getText().trim(), txtApellido.getText().trim(),
                Integer.parseInt(txtEdad.getText().trim()),
                txtTelefono.getText().trim(), tipo);
            estado(msg);
            cargarTabla(ctrl.obtenerClientes());
        } catch (NumberFormatException ex) {
            estado("Verifica que ID y Edad sean numeros.");
        }
    }
 
    private void eliminar() {
        if (txtId.getText().isEmpty()) { estado("Selecciona un cliente."); return; }
        int confirm = JOptionPane.showConfirmDialog(this,
            "Eliminar cliente ID " + txtId.getText() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            estado(ctrl.eliminarCliente(Integer.parseInt(txtId.getText())));
            cargarTabla(ctrl.obtenerClientes());
            limpiarFormulario();
        }
    }
 
    private void buscar() {
        List<ClienteDTO> resultado = ctrl.buscarClientes(txtBuscar.getText().trim());
        cargarTabla(resultado);
        estado(resultado.size() + " resultado(s) encontrado(s).");
    }
 
    private void cargarTabla(List<ClienteDTO> lista) {
        modelo.setRowCount(0);
        for (ClienteDTO c : lista)
            modelo.addRow(new Object[]{c.getId(), c.getNombre(), c.getApellido(),
                                       c.getEdad(), c.getTelefono(),
                                       c.getTipo().isEmpty() ? "Sin tipo" : c.getTipo()});
    }
 
    private void cargarFila() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        txtId.setText      (modelo.getValueAt(fila, 0).toString());
        txtNombre.setText  (modelo.getValueAt(fila, 1).toString());
        txtApellido.setText(modelo.getValueAt(fila, 2).toString());
        txtEdad.setText    (modelo.getValueAt(fila, 3).toString());
        txtTelefono.setText(modelo.getValueAt(fila, 4).toString());
        String tipo = modelo.getValueAt(fila, 5).toString();
        cmbTipo.setSelectedItem(tipo.equals("") ? "Sin tipo" : tipo);
    }
 
    private void limpiarFormulario() {
        txtId.setText(""); txtNombre.setText(""); txtApellido.setText("");
        txtEdad.setText(""); txtTelefono.setText("");
        cmbTipo.setSelectedIndex(0);
        tabla.clearSelection();
    }
 
    private void estado(String msg) { lblEstado.setText(msg); }
}