package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexcion {
    private Connection con;

    public conexcion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cruddapp",
                "root",
                "Admin$1234"
            );
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }

    public Connection getConexion() {
        return con;
    }
}