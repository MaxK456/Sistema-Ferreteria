package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=ferreteria;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "usuarioSQL";      // Reemplaza con tu usuario
    private static final String PASSWORD = "root"; // Reemplaza con tu contraseña

    // Instancia única de conexión
    private static Connection conexion;

    // Constructor privado para evitar instancias externas
    private ConexionBD() {}

    public static Connection getConexion() {
        try {
            // Si la conexión es nula o está cerrada, crea una nueva
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Conexión establecida.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar con la base de datos: " + e.getMessage());
        }
        return conexion;
    }
}
