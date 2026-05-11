package co.sena.cimm.adso.saludboyaca.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
    // Se usa host.docker.internal para conectar con el MySQL de XAMPP desde Docker
    private static final String BD = "saludboyaca";
    private static final String URL = "jdbc:mysql://host.docker.internal:3306/" + BD + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = ""; 

    public static Connection getConnection() throws SQLException {
        try {
            // Cargar el driver explicitamente
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, "Error con el Driver de MySQL", ex);
            throw new SQLException("Driver no encontrado: " + ex.getMessage());
        }
    }
}