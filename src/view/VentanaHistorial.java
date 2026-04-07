package view;
 
import controller.ControladorVenta;
import dto.CompraDTO;
 
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
 
public class VentanaHistorial extends JFrame {
 
    private final ControladorVenta ctrl = new ControladorVenta();
 
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblTotal;
 
    public VentanaHistorial() {
        setTitle("DON APARATO - Historial de Compras");
        setSize(820, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
 
        add(panelTabla(),   BorderLayout.CENTER);
        add(panelInferior(), BorderLayout.SOUTH);
 
        cargar();
    }
 
    private JScrollPane panelTabla() {
        modelo = new DefaultTableModel(
            new String[]{"ID", "Cliente", "Producto", "Empleado",
                         "Cantidad", "Precio Unit.", "Descuento", "Total", "Fecha"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        return new JScrollPane(tabla);
    }
 
    private JPanel panelInferior() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        lblTotal = new JLabel("Total ventas: $0.00");
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 14f));
 
        JButton btnRecargar = new JButton("Recargar");
        btnRecargar.addActionListener(e -> cargar());
 
        p.add(btnRecargar);
        p.add(lblTotal);
        return p;
    }
 
    private void cargar() {
        List<CompraDTO> lista = ctrl.obtenerHistorialCompras();
        modelo.setRowCount(0);
        for (CompraDTO c : lista)
            modelo.addRow(new Object[]{
                c.getId(),
                c.getNombreCliente(),
                c.getNombreProducto(),
                c.getNombreEmpleado() != null ? c.getNombreEmpleado() : "-",
                c.getCantidad(),
                String.format("$%.2f", c.getValorUnitario()),
                String.format("$%.2f", c.getDescuento()),
                String.format("$%.2f", c.getTotalPagar()),
                c.getFechaCompra()
            });
        lblTotal.setText("Total ventas: $" + String.format("%.2f", ctrl.obtenerTotalVentas()));
    }
}
 