package inventario.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {
    private static final String FICHERO_PROPIEDADES = "configuracion/PropiedadesInventario.txt";
    private static Properties propiedades;
    private ConexionBD() {
    }
    private static void cargarPropiedades() throws IOException {
        if (propiedades == null) {
            propiedades = new Properties();
            try (FileInputStream fis = new FileInputStream(FICHERO_PROPIEDADES)) {
                propiedades.load(fis);
            }
        }
    }

    public static Connection getConexion() throws SQLException {
        try {
            cargarPropiedades();
            String driver = propiedades.getProperty("driverClassName");
            if (driver != null && !driver.trim().isEmpty()) {
                Class.forName(driver);
            }
            return DriverManager.getConnection(
                    propiedades.getProperty("url"),
                    propiedades.getProperty("username"),
                    propiedades.getProperty("password"));
        } catch (IOException e) {
            throw new SQLException("No se ha podido leer " + FICHERO_PROPIEDADES + ": " + e.getMessage(), e);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encuentra el driver JDBC. ¿Has añadido el .jar al proyecto?", e);
        }
    }
}
