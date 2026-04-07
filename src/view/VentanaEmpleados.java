package view;
 
import controller.ControladorEmpleado;
import dto.EmpleadoDTO;
 
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaEmpleados extends JFrame {
 
    private final ControladorEmpleado ctrl = new ControladorEmpleado();
 
    private JTextField txtId, txtNombre, txtApellido, txtCargo;
    private JTextField txtSalario, txtTelefono, txtEmail, txtFecha;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblEstado;
 
    public VentanaEmpleados() {
        setTitle("DON APARATO - Gestion de Empleados");
        setSize(780, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
 
        add(panelFormulario(), BorderLayout.NORTH);
        add(panelTabla(),      BorderLayout.CENTER);
        add(panelBotones(),    BorderLayout.SOUTH);
 
        cargarTabla(ctrl.obtenerEmpleados());
    }
 
    private JPanel panelFormulario() {
        JPanel p = new JPanel(new GridLayout(4, 4, 6, 6));
        p.setBorder(BorderFactory.createTitledBorder("Datos del Empleado"));
 
        txtId = new JTextField(); txtId.setEditable(false); txtId.setBackground(Color.LIGHT_GRAY);
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtCargo = new JTextField();
        txtSalario = new JTextField();
        txtTelefono = new JTextField();
        txtEmail = new JTextField();
        txtFecha  = new JTextField("2024-01-01");
 
        p.add(new JLabel("ID:"));               
        p.add(txtId);
        p.add(new JLabel("Nombre:"));          
        p.add(txtNombre);
        p.add(new JLabel("Apellido:"));        
        p.add(txtApellido);
        p.add(new JLabel("Cargo:"));           
        p.add(txtCargo);
        p.add(new JLabel("Salario ($):"));     
        p.add(txtSalario);
        p.add(new JLabel("Telefono:"));        
        p.add(txtTelefono);
        p.add(new JLabel("Email:"));            
        p.add(txtEmail);
        p.add(new JLabel("Fecha Ingreso\n(YYYY-MM-DD):")); p.add(txtFecha);
 
        return p;
    }
 
    private JScrollPane panelTabla() {
        modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Apellido", "Cargo", "Salario", "Telefono", "Email"}, 0) {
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
 
        btnGuardar.addActionListener   (e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener  (e -> eliminar());
        btnLimpiar.addActionListener   (e -> limpiarFormulario());
        btnRecargar.addActionListener  (e -> cargarTabla(ctrl.obtenerEmpleados()));
 
        for (JButton b : new JButton[]{btnGuardar, btnActualizar, btnEliminar, btnLimpiar, btnRecargar})
            p.add(b);
 
        JPanel pOut = new JPanel(new BorderLayout());
        pOut.add(p, BorderLayout.CENTER);
        pOut.add(lblEstado, BorderLayout.SOUTH);
        return pOut;
    }
 
    private void guardar() {
        if (txtNombre.getText().trim().isEmpty() || txtCargo.getText().trim().isEmpty()) {
            estado("Nombre y cargo son obligatorios."); return;
        }
        try {
            String msg = ctrl.agregarEmpleado(
                txtNombre.getText().trim(), txtApellido.getText().trim(),
                txtCargo.getText().trim(),
                Double.parseDouble(txtSalario.getText().trim()),
                txtTelefono.getText().trim(), txtEmail.getText().trim(),
                txtFecha.getText().trim());
            estado(msg);
            cargarTabla(ctrl.obtenerEmpleados());
            limpiarFormulario();
        } catch (NumberFormatException ex) {
            estado("Salario debe ser un numero.");
        }
    }
 
    private void actualizar() {
        if (txtId.getText().isEmpty()) { estado("Selecciona un empleado."); return; }
        try {
            String msg = ctrl.actualizarEmpleado(
                Integer.parseInt(txtId.getText()),
                txtNombre.getText().trim(), txtApellido.getText().trim(),
                txtCargo.getText().trim(),
                Double.parseDouble(txtSalario.getText().trim()),
                txtTelefono.getText().trim(), txtEmail.getText().trim(),
                txtFecha.getText().trim());
            estado(msg);
            cargarTabla(ctrl.obtenerEmpleados());
        } catch (NumberFormatException ex) {
            estado("Verifica los campos numericos.");
        }
    }
 
    private void eliminar() {
        if (txtId.getText().isEmpty()) { estado("Selecciona un empleado."); return; }
        int confirm = JOptionPane.showConfirmDialog(this,
            "Eliminar empleado ID " + txtId.getText() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            estado(ctrl.eliminarEmpleado(Integer.parseInt(txtId.getText())));
            cargarTabla(ctrl.obtenerEmpleados());
            limpiarFormulario();
        }
    }
 
    private void cargarTabla(List<EmpleadoDTO> lista) {
        modelo.setRowCount(0);
        for (EmpleadoDTO e : lista)
            modelo.addRow(new Object[]{
                e.getId(), e.getNombre(), e.getApellido(), e.getCargo(),
                String.format("$%.2f", e.getSalario()),
                e.getTelefono(), e.getEmail()});
    }
 
    private void cargarFila() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        txtId.setText(modelo.getValueAt(fila, 0).toString());
        txtNombre.setText(modelo.getValueAt(fila, 1).toString());
        txtApellido.setText(modelo.getValueAt(fila, 2).toString());
        txtCargo.setText(modelo.getValueAt(fila, 3).toString());
        txtSalario.setText (modelo.getValueAt(fila, 4).toString().replace("$", ""));
        txtTelefono.setText(modelo.getValueAt(fila, 5).toString());
        txtEmail.setText   (modelo.getValueAt(fila, 6).toString());
    }
 
    private void limpiarFormulario() {
        txtId.setText(""); txtNombre.setText(""); txtApellido.setText("");
        txtCargo.setText(""); txtSalario.setText(""); txtTelefono.setText("");
        txtEmail.setText(""); txtFecha.setText("2024-01-01");
        tabla.clearSelection();
    }
 
    private void estado(String msg) { lblEstado.setText(msg); }
}