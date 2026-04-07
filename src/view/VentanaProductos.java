package view;
 
import controller.ControladorProducto;
import dto.ProductoDTO;
 
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
 
public class VentanaProductos extends JFrame {
 
    private final ControladorProducto ctrl = new ControladorProducto();
 
    private JTextField txtId, txtNombre, txtDescripcion, txtPrecio, txtStock, txtCategoria;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblEstado;
 
    public VentanaProductos() {
        setTitle("DON APARATO - Catalogo de Productos");
        setSize(750, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
 
        add(panelFormulario(), BorderLayout.NORTH);
        add(panelTabla(), BorderLayout.CENTER);
        add(panelBotones(), BorderLayout.SOUTH);
 
        cargarTabla(ctrl.obtenerTodosLosProductos());
    }
 
    private JPanel panelFormulario() {
        JPanel p = new JPanel(new GridLayout(3, 4, 6, 6));
        p.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));
 
        txtId = new JTextField(); txtId.setEditable(false); txtId.setBackground(Color.LIGHT_GRAY);
        txtNombre = new JTextField();
        txtDescripcion = new JTextField();
        txtPrecio = new JTextField();
        txtStock = new JTextField();
        txtCategoria = new JTextField();
 
        p.add(new JLabel("ID:"));
        p.add(txtId);
        p.add(new JLabel("Nombre:"));      
        p.add(txtNombre);
        p.add(new JLabel("Descripcion:")); 
        p.add(txtDescripcion);
        p.add(new JLabel("Precio ($):"));  
        p.add(txtPrecio);
        p.add(new JLabel("Stock:"));       
        p.add(txtStock);
        p.add(new JLabel("Categoria:"));  
        p.add(txtCategoria);
        p.add(new JLabel()); p.add(new JLabel());
 
        return p;
    }
 
    private JScrollPane panelTabla() {
        modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Precio", "Stock", "Categoria", "Activo"}, 0) {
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
        JButton btnDesactivar = new JButton("Desactivar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnRecargar = new JButton("Recargar");
 
        btnGuardar.addActionListener   (e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnDesactivar.addActionListener(e -> desactivar());
        btnLimpiar.addActionListener   (e -> limpiarFormulario());
        btnRecargar.addActionListener  (e -> cargarTabla(ctrl.obtenerTodosLosProductos()));
 
        for (JButton b : new JButton[]{btnGuardar, btnActualizar, btnDesactivar, btnLimpiar, btnRecargar})
            p.add(b);
 
        JPanel pOut = new JPanel(new BorderLayout());
        pOut.add(p, BorderLayout.CENTER);
        pOut.add(lblEstado, BorderLayout.SOUTH);
        return pOut;
    }
 
    private void guardar() {
        if (txtNombre.getText().trim().isEmpty()) { estado("Nombre obligatorio."); return; }
        try {
            String msg = ctrl.agregarProducto(
                txtNombre.getText().trim(),
                txtDescripcion.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtStock.getText().trim()),
                txtCategoria.getText().trim());
            estado(msg);
            cargarTabla(ctrl.obtenerTodosLosProductos());
            limpiarFormulario();
        } catch (NumberFormatException ex) {
            estado("Precio debe ser decimal y Stock entero.");
        }
    }
 
    private void actualizar() {
        if (txtId.getText().isEmpty()) { estado("Selecciona un producto."); return; }
        try {
            String msg = ctrl.actualizarProducto(
                Integer.parseInt(txtId.getText()),
                txtNombre.getText().trim(),
                txtDescripcion.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtStock.getText().trim()),
                txtCategoria.getText().trim());
            estado(msg);
            cargarTabla(ctrl.obtenerTodosLosProductos());
        } catch (NumberFormatException ex) {
            estado("Verifica los campos numericos.");
        }
    }
 
    private void desactivar() {
        if (txtId.getText().isEmpty()) { estado("Selecciona un producto."); return; }
        int confirm = JOptionPane.showConfirmDialog(this,
            "Desactivar producto ID " + txtId.getText() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            estado(ctrl.desactivarProducto(Integer.parseInt(txtId.getText())));
            cargarTabla(ctrl.obtenerTodosLosProductos());
            limpiarFormulario();
        }
    }
 
    private void cargarTabla(List<ProductoDTO> lista) {
        modelo.setRowCount(0);
        for (ProductoDTO p : lista)
            modelo.addRow(new Object[]{
                p.getId(), p.getNombre(),
                String.format("$%.2f", p.getPrecio()),
                p.getStock(), p.getCategoria(),
                p.isActivo() ? "Si" : "No"});
    }
 
    private void cargarFila() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        txtId.setText         (modelo.getValueAt(fila, 0).toString());
        txtNombre.setText     (modelo.getValueAt(fila, 1).toString());
        txtPrecio.setText     (modelo.getValueAt(fila, 2).toString().replace("$", ""));
        txtStock.setText      (modelo.getValueAt(fila, 3).toString());
        txtCategoria.setText  (modelo.getValueAt(fila, 4).toString());
    }
 
    private void limpiarFormulario() {
        txtId.setText(""); txtNombre.setText(""); txtDescripcion.setText("");
        txtPrecio.setText(""); txtStock.setText(""); txtCategoria.setText("");
        tabla.clearSelection();
    }
 
    private void estado(String msg) { lblEstado.setText(msg); }
}