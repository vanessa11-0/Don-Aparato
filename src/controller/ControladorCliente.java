package controller;
 
import dao.ClienteDAO;
import dto.ClienteDTO;
 
import java.sql.SQLException;
import java.util.List;

public class ControladorCliente {
 
    private final ClienteDAO dao = new ClienteDAO();
 
    public String agregarCliente(String nombre, String apellido, int edad,
                                  String telefono, String tipo) {
        ClienteDTO dto = new ClienteDTO(0, nombre, apellido, edad, telefono, tipo);
        try {
            return dao.insertar(dto) ? "Cliente '" + nombre + " " + apellido + "' registrado."
                                     : "No se pudo registrar el cliente.";
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }
 
    public List<ClienteDTO> obtenerClientes() {
        try {
            return dao.listarTodos();
        } catch (SQLException e) {
            return List.of();
        }
    }
 
    public List<ClienteDTO> buscarClientes(String nombre) {
        try {
            return dao.buscarPorNombre(nombre);
        } catch (SQLException e) {
            return List.of();
        }
    }
 
    public ClienteDTO buscarClientePorId(int id) {
        try {
            return dao.buscarPorId(id);
        } catch (SQLException e) {
            return null;
        }
    }
 
    public String actualizarCliente(int id, String nombre, String apellido,
                                     int edad, String telefono, String tipo) {
        ClienteDTO dto = new ClienteDTO (id, nombre, apellido, edad, telefono, tipo);
        try {
            return dao.actualizar(dto) ? "Cliente actualizado."
                                       : "No se encontro el cliente con ID " + id;
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }
 
    public String eliminarCliente(int id) {
        try {
            return dao.eliminar(id) ? "Cliente eliminado."
                                    : "No se encontro el cliente con ID " + id;
        } catch (SQLException e) {
            return "Error al eliminar: " + e.getMessage();
        }
    }
}