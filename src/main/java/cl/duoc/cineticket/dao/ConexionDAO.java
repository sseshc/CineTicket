package cl.duoc.cineticket.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/cineticket";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }

    public static void main(String[] args) {
        try {
            Connection conexion = conectar();
            System.out.println("Conexión a CineTicket exitosa.");
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos.");
            e.printStackTrace();
        }
    }

}
