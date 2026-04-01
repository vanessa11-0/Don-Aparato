package view;

import controller.Controlador;

import javax.swing.*;

public class Ventana extends JFrame {

	private JTextField txtNombre, txtApellido, txtEdad, txtTelefono;
	private JComboBox<String> cmbTipo;

	private JTextField txtProducto, txtValor, txtCantidad;
	private JTextArea areaResultado;

	private Controlador controlador = new Controlador();

	public Ventana() {

		setTitle("Tienda DON APARATO");
		setSize(420, 560);
		setLayout(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		agregarLabel("Nombre:", 20, 0);
		agregarLabel("Apellido:", 220, 0);
		agregarLabel("Edad:", 20, 50);
		agregarLabel("Teléfono:", 220, 50);
		agregarLabel("Tipo:", 20, 100);
		agregarLabel("Producto:", 20, 150);
		agregarLabel("Valor:", 220, 150);
		agregarLabel("Cantidad:", 20, 200);

		txtNombre = new JTextField();
		txtNombre.setBounds(20, 20, 150, 25);
		add(txtNombre);
		txtApellido = new JTextField();
		txtApellido.setBounds(220, 20, 150, 25);
		add(txtApellido);
		txtEdad = new JTextField();
		txtEdad.setBounds(20, 70, 150, 25);
		add(txtEdad);
		txtTelefono = new JTextField();
		txtTelefono.setBounds(220, 70, 150, 25);
		add(txtTelefono);

		cmbTipo = new JComboBox<>(new String[] { "Sin tipo", "A", "B", "C" });
		cmbTipo.setBounds(20, 120, 150, 25);
		add(cmbTipo);

		txtProducto = new JTextField();
		txtProducto.setBounds(20, 170, 150, 25);
		add(txtProducto);
		txtValor = new JTextField();
		txtValor.setBounds(220, 170, 150, 25);
		add(txtValor);
		txtCantidad = new JTextField();
		txtCantidad.setBounds(20, 220, 150, 25);
		add(txtCantidad);

		areaResultado = new JTextArea();
		areaResultado.setEditable(false);
		JScrollPane scroll = new JScrollPane(areaResultado);
		scroll.setBounds(20, 330, 360, 130);
		add(scroll);

		JButton btnCompra = new JButton("Realizar Compra");
		btnCompra.setBounds(20, 260, 150, 30);
		add(btnCompra);

		JButton btnMostrar = new JButton("Mostrar Usuario");
		btnMostrar.setBounds(200, 260, 150, 30);
		add(btnMostrar);

		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(130, 295, 130, 30);
		add(btnLimpiar);

		btnCompra.addActionListener(e -> realizarCompra());
		btnMostrar.addActionListener(e -> mostrarUsuario());
		btnLimpiar.addActionListener(e -> limpiarCampos());
	}

	private void agregarLabel(String texto, int x, int y) {
		JLabel lbl = new JLabel(texto);
		lbl.setBounds(x, y, 150, 18);
		add(lbl);
	}

	private void realizarCompra() {
		try {

			if (txtNombre.getText().trim().isEmpty() || txtApellido.getText().trim().isEmpty()) {

				JOptionPane.showMessageDialog(this, "Nombre y apellido son obligatorios.");
				return;
			}

			String tipoSeleccionado = cmbTipo.getSelectedItem().toString();
			String tipo = tipoSeleccionado.equals("Sin tipo") ? "" : tipoSeleccionado;

			String resultado = controlador.realizarCompra(txtNombre.getText().trim(), txtApellido.getText().trim(),
					Integer.parseInt(txtEdad.getText().trim()), txtTelefono.getText().trim(), tipo,
					txtProducto.getText().trim(), Double.parseDouble(txtValor.getText().trim()),
					Integer.parseInt(txtCantidad.getText().trim()));

			areaResultado.setText(resultado);

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Edad, valor y cantidad deben ser números válidos.");
		}
	}

	private void mostrarUsuario() {
		areaResultado.setText(controlador.mostrarCliente());
	}

	private void limpiarCampos() {

		txtNombre.setText("");
		txtApellido.setText("");
		txtEdad.setText("");
		txtTelefono.setText("");
		cmbTipo.setSelectedIndex(0);

		txtProducto.setText("");
		txtValor.setText("");
		txtCantidad.setText("");
		areaResultado.setText("");

		controlador.limpiar();
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new Ventana().setVisible(true));
	}
}
