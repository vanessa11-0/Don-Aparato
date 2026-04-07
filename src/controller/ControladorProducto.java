package controller;

import dao.ProductoDAO;
import dto.ProductoDTO;
 
import java.sql.SQLException;
import java.util.List;

public class ControladorProducto {
	
	private final ProductoDAO dao = new ProductoDAO();
	 
    public String agregarProducto(String nombre, String descripcion, double precio, int stock, String categoria) {
        ProductoDTO dto = new ProductoDTO(0, nombre, descripcion, precio, stock, categoria, true);
        try {
            boolean ok = dao.insertar(dto);
            return ok ? "Producto '" + nombre + "' agregado correctamente."
                      : "No se pudo agregar el producto.";
        } catch (SQLException e) {
            return "Error al guardar producto: " + e.getMessage();
        }
    }
    
    public List<ProductoDTO> obtenerProductosActivos() {
        try {
            return dao.listarActivos();
        } catch (SQLException e) {
            return List.of();
        }
    }
 
    public List<ProductoDTO> obtenerTodosLosProductos() {
        try {
            return dao.listarTodos();
        } catch (SQLException e) {
            return List.of();
        }
    }
    
    public ProductoDTO buscarProducto(int id) {
        try {
            return dao.buscarPorId(id);
        } catch (SQLException e) {
            return null;
        }
    }
 
    public String actualizarProducto(int id, String nombre, String descripcion,
                                      double precio, int stock, String categoria) {
        ProductoDTO dto = new ProductoDTO(id, nombre, descripcion, precio, stock, categoria, true);
        try {
            return dao.actualizar(dto) ? "Producto actualizado."
                                       : "No se encontro el producto con ID " + id;
        } catch (SQLException e) {
            return "Error al actualizar: " + e.getMessage();
        }
    }
    
    public String desactivarProducto(int id) {
        try {
            return dao.desactivar(id) ? "Producto desactivado."
                                      : "No se encontro el producto con ID " + id;
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }

}
