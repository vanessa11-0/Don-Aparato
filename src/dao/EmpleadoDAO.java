package dao;

import db.Conexion;
import dto.EmpleadoDTO;
 
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
	
	public boolean insertar(EmpleadoDTO dto) throws SQLException {
        String sql = "INSERT INTO empleados (nombre, apellido, cargo, salario, telefono, email, fecha_ing) " + "VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setString(1, dto.getNombre());
            ps.setString(2, dto.getApellido());
            ps.setString(3, dto.getCargo());
            ps.setDouble(4, dto.getSalario());
            ps.setString(5, dto.getTelefono());
            ps.setString(6, dto.getEmail());
            ps.setString(7, dto.getFechaIngreso());
            return ps.executeUpdate() > 0;
        }
    }
	public List<EmpleadoDTO> listarTodos() throws SQLException {
        List<EmpleadoDTO> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, cargo, salario, telefono, email, fecha_ing " + "FROM empleados ORDER BY nombre";
        try (Statement st = Conexion.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }
	public EmpleadoDTO buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, apellido, cargo, salario, telefono, email, fecha_ing " + "FROM empleados WHERE id = ?";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        }
        return null;
    }
	 public boolean actualizar(EmpleadoDTO dto) throws SQLException {
	        String sql = "UPDATE empleados SET nombre=?, apellido=?, cargo=?, salario=?, " + "telefono=?, email=?, fecha_ing=? WHERE id=?";
	        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
	            ps.setString(1, dto.getNombre());
	            ps.setString(2, dto.getApellido());
	            ps.setString(3, dto.getCargo());
	            ps.setDouble(4, dto.getSalario());
	            ps.setString(5, dto.getTelefono());
	            ps.setString(6, dto.getEmail());
	            ps.setString(7, dto.getFechaIngreso());
	            ps.setInt   (8, dto.getId());
	            return ps.executeUpdate() > 0;
	        }
	    }
	 public boolean eliminar(int id) throws SQLException {
	        String sql = "DELETE FROM empleados WHERE id = ?";
	        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
	            ps.setInt(1, id);
	            return ps.executeUpdate() > 0;
	        }
	    }
	 
	    private EmpleadoDTO mapear(ResultSet rs) throws SQLException {
	        return new EmpleadoDTO(
	            rs.getInt("id"),
	            rs.getString("nombre"),
	            rs.getString("apellido"),
	            rs.getString("cargo"),
	            rs.getDouble("salario"),
	            rs.getString("telefono"),
	            rs.getString("email"),
	            rs.getString("fecha_ing")
	        );
	    }
}
