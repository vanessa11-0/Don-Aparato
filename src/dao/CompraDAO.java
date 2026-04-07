package dao;

import db.Conexion;
import dto.CompraDTO;
 
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {
	
	public boolean insertar(CompraDTO dto) throws SQLException {
        String sql = "INSERT INTO compras (id_cliente, id_producto, id_empleado, cantidad, "
                   + "valor_unitario, descuento, total_pagar) VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setInt   (1, dto.getIdCliente());
            ps.setInt   (2, dto.getIdProducto());
            if (dto.getIdEmpleado() > 0) ps.setInt(3, dto.getIdEmpleado());
            else                         ps.setNull(3, Types.INTEGER);
            ps.setInt   (4, dto.getCantidad());
            ps.setDouble(5, dto.getValorUnitario());
            ps.setDouble(6, dto.getDescuento());
            ps.setDouble(7, dto.getTotalPagar());
            return ps.executeUpdate() > 0;
        }
    }
	
	public List<CompraDTO> listarTodas() throws SQLException {
        List<CompraDTO> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.id_cliente, c.id_producto, c.id_empleado, "
                   + "c.cantidad, c.valor_unitario, c.descuento, c.total_pagar, c.fecha_compra, "
                   + "CONCAT(cl.nombre,' ',cl.apellido) AS nombre_cliente, "
                   + "p.nombre AS nombre_producto, "
                   + "CONCAT(e.nombre,' ',e.apellido) AS nombre_empleado "
                   + "FROM compras c "
                   + "JOIN clientes cl ON cl.id = c.id_cliente "
                   + "JOIN productos p  ON p.id  = c.id_producto "
                   + "LEFT JOIN empleados e ON e.id = c.id_empleado "
                   + "ORDER BY c.fecha_compra DESC";
        try (Statement st = Conexion.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }
	public List<CompraDTO> listarPorCliente(int idCliente) throws SQLException {
        List<CompraDTO> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.id_cliente, c.id_producto, c.id_empleado, "
                   + "c.cantidad, c.valor_unitario, c.descuento, c.total_pagar, c.fecha_compra, "
                   + "CONCAT(cl.nombre,' ',cl.apellido) AS nombre_cliente, "
                   + "p.nombre AS nombre_producto, "
                   + "CONCAT(e.nombre,' ',e.apellido) AS nombre_empleado "
                   + "FROM compras c "
                   + "JOIN clientes cl ON cl.id = c.id_cliente "
                   + "JOIN productos p  ON p.id  = c.id_producto "
                   + "LEFT JOIN empleados e ON e.id = c.id_empleado "
                   + "WHERE c.id_cliente = ? ORDER BY c.fecha_compra DESC";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        }
        return lista;
    }
	public double totalVentas() throws SQLException {
        String sql = "SELECT COALESCE(SUM(total_pagar), 0) FROM compras";
        try (Statement st = Conexion.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        }
        return 0;
    }
	private CompraDTO mapear(ResultSet rs) throws SQLException {
        CompraDTO dto = new CompraDTO();
        dto.setId(rs.getInt   ("id"));
        dto.setIdCliente(rs.getInt   ("id_cliente"));
        dto.setIdProducto(rs.getInt   ("id_producto"));
        dto.setIdEmpleado(rs.getInt   ("id_empleado"));
        dto.setCantidad(rs.getInt   ("cantidad"));
        dto.setValorUnitario(rs.getDouble("valor_unitario"));
        dto.setDescuento(rs.getDouble("descuento"));
        dto.setTotalPagar(rs.getDouble("total_pagar"));
        dto.setFechaCompra(rs.getString("fecha_compra"));
        dto.setNombreCliente(rs.getString("nombre_cliente"));
        dto.setNombreProducto(rs.getString("nombre_producto"));
        dto.setNombreEmpleado(rs.getString("nombre_empleado"));
        return dto;
    }

}
