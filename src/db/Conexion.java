package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

	private static final String URL = "jdbc:mysql://localhost:3306/don_aparato?serverTimezone=UTC&allowPublicKeyRetrieval=true&useSSL=false";
	private static final String USUARIO = "root";
	private static final String CLAVE = "2a885593";
	
	private static Connection instancia = null;
	
	private Conexion() {}
	
		public static Connection getConexion() throws SQLException {
			if (instancia == null || instancia.isClosed()) {
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					instancia = DriverManager.getConnection(URL, USUARIO, CLAVE);
				} catch (ClassNotFoundException e) {
					throw new SQLException("Driver MySQL no encontrado. Agrega mysql-connector-j al classpath.", e);
				}
			}
			return instancia;
		}
		
		public static void cerrar() {
		try {
			if (instancia != null && !instancia.isClosed()) {
				instancia.close();
				instancia = null;
			}
		} catch (SQLException e) {
			System.err.println("Error al cerrar conexion: " + e.getMessage());
		}
	}
}
