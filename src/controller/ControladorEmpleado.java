package controller;
 
import dao.EmpleadoDAO;
import dto.EmpleadoDTO;
 
import java.sql.SQLException;
import java.util.List;

public class ControladorEmpleado {
 
    private final EmpleadoDAO dao = new EmpleadoDAO();
 
    public String agregarEmpleado(String nombre, String apellido, String cargo,
                                   double salario, String telefono, String email,
                                   String fechaIngreso) {
        EmpleadoDTO dto = new EmpleadoDTO(0, nombre, apellido, cargo, salario,
                                          telefono, email, fechaIngreso);
        try {
            return dao.insertar(dto) ? "Empleado '" + nombre + " " + apellido + "' registrado."
                                     : "No se pudo registrar el empleado.";
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }
 
    public List<EmpleadoDTO> obtenerEmpleados() {
        try {
            return dao.listarTodos();
        } catch (SQLException e) {
            return List.of();
        }
    }
 
    public EmpleadoDTO buscarEmpleado(int id) {
        try {
            return dao.buscarPorId(id);
        } catch (SQLException e) {
            return null;
        }
    }
 
    public String actualizarEmpleado(int id, String nombre, String apellido, String cargo,
                                      double salario, String telefono, String email,
                                      String fechaIngreso) {
        EmpleadoDTO dto = new EmpleadoDTO(id, nombre, apellido, cargo, salario,
                                          telefono, email, fechaIngreso);
        try {
            return dao.actualizar(dto) ? "Empleado actualizado."
                                       : "No se encontro el empleado con ID " + id;
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }
 
    public String eliminarEmpleado(int id) {
        try {
            return dao.eliminar(id) ? "Empleado eliminado."
                                    : "No se encontro el empleado con ID " + id;
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }
}