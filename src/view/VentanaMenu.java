package view;
 
import javax.swing.*;
import java.awt.*;
 
public class VentanaMenu extends JFrame {
 
    public VentanaMenu() {
        setTitle("DON APARATO - Sistema de Gestion");
        setSize(420, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        JLabel titulo = new JLabel("TIENDA DON APARATO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(18, 10, 5, 10));
        add(titulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(5, 1, 10, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));
 
        JButton btnCompras   = boton(" Realizar Compra",    Color.decode("#2196F3"));
        JButton btnClientes  = boton(" Gestionar Clientes", Color.decode("#4CAF50"));
        JButton btnProductos = boton(" Catalogo Productos", Color.decode("#FF9800"));
        JButton btnEmpleados = boton(" Empleados",          Color.decode("#9C27B0"));
        JButton btnHistorial = boton(" Historial Compras",  Color.decode("#607D8B"));
 
        btnCompras.addActionListener   (e -> new Ventana().setVisible(true));
        btnClientes.addActionListener  (e -> new VentanaClientes().setVisible(true));
        btnProductos.addActionListener (e -> new VentanaProductos().setVisible(true));
        btnEmpleados.addActionListener (e -> new VentanaEmpleados().setVisible(true));
        btnHistorial.addActionListener (e -> new VentanaHistorial().setVisible(true));
 
        panelBotones.add(btnCompras);
        panelBotones.add(btnClientes);
        panelBotones.add(btnProductos);
        panelBotones.add(btnEmpleados);
        panelBotones.add(btnHistorial);
 
        add(panelBotones, BorderLayout.CENTER);

        JLabel pie = new JLabel("v2.0 - Con base de datos MySQL", SwingConstants.CENTER);
        pie.setForeground(Color.GRAY);
        pie.setFont(pie.getFont().deriveFont(10f));
        pie.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        add(pie, BorderLayout.SOUTH);
    }
 
    private JButton boton(String texto, Color fondo) {
        JButton b = new JButton(texto);
        b.setBackground(fondo);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaMenu().setVisible(true));
    }
}