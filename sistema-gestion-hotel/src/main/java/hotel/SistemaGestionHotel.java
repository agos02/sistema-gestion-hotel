package hotel;

import hotel.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;

public class SistemaGestionHotel {

    public static void main(String[] args) {
        try (Connection conexion = ConexionBD.obtenerConexion()) {
            System.out.println("Conexión exitosa");
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}