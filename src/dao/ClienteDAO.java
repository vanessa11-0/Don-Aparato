package dao;
import db.Conexion;
import dto.ClienteDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
 
public class ClienteDAO {

    public int insertar(ClienteDTO dto) throws SQLException {
        String sql = "INSERT INTO clientes (nombre, apellido, edad, telefono, tipo) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, dto.getNombre());
            ps.setString(2, dto.getApellido());
            ps.setInt   (3, dto.getEdad());
            ps.setString(4, dto.getTelefono());
            ps.setString(5, dto.getTipo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1); 
            }
        }
        return 0;
    }
 
    public List<ClienteDTO> listarTodos() throws SQLException {
        List<ClienteDTO> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, edad, telefono, tipo FROM clientes ORDER BY id";
        try (Statement st = Conexion.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }
 
    public ClienteDTO buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, apellido, edad, telefono, tipo FROM clientes WHERE id = ?";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        }
        return null;
    }
 
    public List<ClienteDTO> buscarPorNombre(String nombre) throws SQLException {
        List<ClienteDTO> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, edad, telefono, tipo FROM clientes "
                   + "WHERE CONCAT(nombre,' ',apellido) LIKE ? ORDER BY nombre";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        }
        return lista;
    }
 
    public boolean actualizar(ClienteDTO dto) throws SQLException {
        String sql = "UPDATE clientes SET nombre=?, apellido=?, edad=?, telefono=?, tipo=? WHERE id=?";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setString(1, dto.getNombre());
            ps.setString(2, dto.getApellido());
            ps.setInt   (3, dto.getEdad());
            ps.setString(4, dto.getTelefono());
            ps.setString(5, dto.getTipo());
            ps.setInt   (6, dto.getId());
            return ps.executeUpdate() > 0;
        }
    }
 
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id = ?";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
 
    private ClienteDTO mapear(ResultSet rs) throws SQLException {
        return new ClienteDTO(
            rs.getInt   ("id"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getInt   ("edad"),
            rs.getString("telefono"),
            rs.getString("tipo")
        );
    }
}
