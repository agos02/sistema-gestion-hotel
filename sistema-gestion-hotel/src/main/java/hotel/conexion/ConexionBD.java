package hotel.conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {

    public static Connection obtenerConexion() throws SQLException {
        Properties datos = new Properties();

        try (InputStream archivo = ConexionBD.class.getResourceAsStream("/configuracion/db.properties")) {
            if (archivo == null) {
                throw new SQLException("No se encontró el archivo db.properties");
            }
            datos.load(archivo);
        } catch (IOException e) {
            throw new SQLException("No se pudo leer db.properties", e);
        }

        return DriverManager.getConnection(
                datos.getProperty("db.url"),
                datos.getProperty("db.usuario"),
                datos.getProperty("db.password"));
    }
}