package controller;
 
import dao.ClienteDAO;
import dao.CompraDAO;
import dao.ProductoDAO;
import dto.ClienteDTO;
import dto.CompraDTO;
import dto.ProductoDTO;
import model.Cliente;
import model.Compra;
 
import java.sql.SQLException;
import java.util.List;
 
public class ControladorVenta {
 
    private final ClienteDAO  clienteDAO  = new ClienteDAO();
    private final ProductoDAO productoDAO = new ProductoDAO();
    private final CompraDAO   compraDAO   = new CompraDAO();
 
    private ClienteDTO ultimoCliente;
 
    public String realizarCompra(String nombre, String apellido, int edad,
                                 String telefono, String tipo,
                                 String producto, double valor, int cantidad,
                                 int idProducto, int idEmpleado) {
        try {
          
            ClienteDTO clienteDTO = new ClienteDTO(0, nombre, apellido, edad, telefono, tipo);
            int idCliente = clienteDAO.insertar(clienteDTO);
 
            ultimoCliente = new ClienteDTO(idCliente, nombre, apellido, edad, telefono, tipo);
 
            Cliente cliente = new Cliente(nombre, apellido, edad, telefono, tipo);
            Compra  compra  = new Compra(producto, valor, cantidad, cliente);
 
            if (idProducto > 0) {
                boolean stockOk = productoDAO.descontarStock(idProducto, cantidad);
                if (!stockOk) return "Stock insuficiente para el producto seleccionado.";
            }
 
            CompraDTO dto = new CompraDTO();
            dto.setIdCliente    (idCliente);  
            dto.setIdProducto   (idProducto);
            dto.setIdEmpleado   (idEmpleado);
            dto.setCantidad     (cantidad);
            dto.setValorUnitario(valor);
            dto.setDescuento    (compra.calcularDescuento());
            dto.setTotalPagar   (compra.calcularTotalPagar());

            if (dto.getIdCliente() > 0 && dto.getIdProducto() > 0) {
                compraDAO.insertar(dto);
            }
 
            return compra.obtenerMensaje();
 
        } catch (SQLException e) {
            Cliente cliente = new Cliente(nombre, apellido, edad, telefono, tipo);
            Compra  compra  = new Compra(producto, valor, cantidad, cliente);
            return compra.obtenerMensaje() + "\n\n[ADVERTENCIA: No se pudo guardar en BD: " + e.getMessage() + "]";
        }
    }
 
    public String realizarCompra(String nombre, String apellido, int edad,
                                 String telefono, String tipo,
                                 String producto, double valor, int cantidad) {
        int idEncontrado = 0;
        try {
            List<ProductoDTO> productos = productoDAO.listarTodos();
            for (ProductoDTO p : productos) {
                if (p.getNombre().equalsIgnoreCase(producto)) {
                    idEncontrado = p.getId();
                    break;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
 
        return realizarCompra(nombre, apellido, edad, telefono, tipo,
                producto, valor, cantidad, idEncontrado, 0);
    }
 
    public String mostrarCliente() {
        if (ultimoCliente == null) return "Primero realiza una compra.";
        return "Nombre: "   + ultimoCliente.getNombreCompleto() +
               "\nEdad: "   + ultimoCliente.getEdad() +
               "\nTelefono: "+ ultimoCliente.getTelefono() +
               "\nTipo: "   + (ultimoCliente.getTipo().isEmpty() ? "Sin tipo" : ultimoCliente.getTipo());
    }
 
    public List<CompraDTO> obtenerHistorialCompras() {
        try {
            return compraDAO.listarTodas();
        } catch (SQLException e) {
            return List.of();
        }
    }
 
    public List<CompraDTO> obtenerComprasCliente(int idCliente) {
        try {
            return compraDAO.listarPorCliente(idCliente);
        } catch (SQLException e) {
            return List.of();
        }
    }
 
    public double obtenerTotalVentas() {
        try {
            return compraDAO.totalVentas();
        } catch (SQLException e) {
            return 0;
        }
    }
 
    public void limpiar() {
        ultimoCliente = null;
    }
}