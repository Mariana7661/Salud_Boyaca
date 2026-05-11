package co.sena.cimm.adso.saludboyaca.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {

    // Intentamos leer las variables de entorno (útil para Back4app o servidores en la nube)
    // Si no existen, usamos los valores por defecto para Docker local
    private static final String HOST = System.getenv("DB_HOST") != null ? System.getenv("DB_HOST") : "host.docker.internal";
    private static final String PORT = System.getenv("DB_PORT") != null ? System.getenv("DB_PORT") : "3306";
    private static final String BD = System.getenv("DB_NAME") != null ? System.getenv("DB_NAME") : "saludboyaca";
    private static final String USER = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "root";
    private static final String PASS = System.getenv("DB_PASS") != null ? System.getenv("DB_PASS") : "";

    // Construcción de la URL dinámica
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + BD + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    public static Connection getConnection() throws SQLException {
        try {
            // Cargar el driver de MySQL (indispensable para entornos Tomcat antiguos/especificos)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Mensaje de depuracion para ver a donde se esta conectando (se vera en Docker logs)
            Logger.getLogger(Conexion.class.getName()).log(Level.INFO, "Intentando conectar a: {0}", URL);
            
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, "Error: Driver MySQL no encontrado en el classpath", ex);
            throw new SQLException("Driver no encontrado: " + ex.getMessage());
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, "Error de conexion: Revisa si el host {0} es accesible", HOST);
            throw ex;
        }
    }
}