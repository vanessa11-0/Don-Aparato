package dao;

import db.Conexion;
import dto.ProductoDTO;
 
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

	 public boolean insertar(ProductoDTO dto) throws SQLException {
	        String sql = "INSERT INTO productos (nombre, descripcion, precio, stock, categoria, activo) VALUES (?,?,?,?,?,?)";
	        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
	            ps.setString(1, dto.getNombre());
	            ps.setString(2, dto.getDescripcion());
	            ps.setDouble(3, dto.getPrecio());
	            ps.setInt(4, dto.getStock());
	            ps.setString(5, dto.getCategoria());
	            ps.setInt(6, dto.isActivo() ? 1 : 0);
	            return ps.executeUpdate() > 0;
	        }
	    }
	 public List<ProductoDTO> listarActivos() throws SQLException {
	        List<ProductoDTO> lista = new ArrayList<>();
	        String sql = "SELECT id, nombre, descripcion, precio, stock, categoria, activo " + "FROM productos WHERE activo = 1 ORDER BY nombre";
	        try (Statement st = Conexion.getConexion().createStatement();
	             ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) lista.add(mapear(rs));
	        }
	        return lista;
	    }
	 public List<ProductoDTO> listarTodos() throws SQLException {
	        List<ProductoDTO> lista = new ArrayList<>();
	        String sql = "SELECT id, nombre, descripcion, precio, stock, categoria, activo FROM productos ORDER BY id";
	        try (Statement st = Conexion.getConexion().createStatement();
	             ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) lista.add(mapear(rs));
	        }
	        return lista;
	    }
	 public ProductoDTO buscarPorId(int id) throws SQLException {
	        String sql = "SELECT id, nombre, descripcion, precio, stock, categoria, activo FROM productos WHERE id = ?";
	        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
	            ps.setInt(1, id);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) return mapear(rs);
	            }
	        }
	        return null;
	    }
	 public boolean actualizar(ProductoDTO dto) throws SQLException {
	        String sql = "UPDATE productos SET nombre=?, descripcion=?, precio=?, stock=?, categoria=?, activo=? WHERE id=?";
	        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
	            ps.setString(1, dto.getNombre());
	            ps.setString(2, dto.getDescripcion());
	            ps.setDouble(3, dto.getPrecio());
	            ps.setInt(4, dto.getStock());
	            ps.setString(5, dto.getCategoria());
	            ps.setInt(6, dto.isActivo() ? 1 : 0);
	            ps.setInt(7, dto.getId());
	            return ps.executeUpdate() > 0;
	        }
	    }
	 public boolean descontarStock(int idProducto, int cantidad) throws SQLException {
	        String sql = "UPDATE productos SET stock = stock - ? WHERE id = ? AND stock >= ?";
	        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
	            ps.setInt(1, cantidad);
	            ps.setInt(2, idProducto);
	            ps.setInt(3, cantidad);
	            return ps.executeUpdate() > 0;
	        }
	    }
	 public boolean desactivar(int id) throws SQLException {
	        String sql = "UPDATE productos SET activo = 0 WHERE id = ?";
	        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
	            ps.setInt(1, id);
	            return ps.executeUpdate() > 0;
	        }
	    }
	 private ProductoDTO mapear(ResultSet rs) throws SQLException {
	        return new ProductoDTO(
	            rs.getInt("id"),
	            rs.getString("nombre"),
	            rs.getString("descripcion"),
	            rs.getDouble("precio"),
	            rs.getInt("stock"),
	            rs.getString("categoria"),
	            rs.getInt("activo") == 1
	        );
	    }
	}
