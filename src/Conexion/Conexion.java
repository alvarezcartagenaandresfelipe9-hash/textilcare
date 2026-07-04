package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL      = "jdbc:mysql://localhost:3306/pruebaregistroprenda";
    private static final String USUARIO  = "root";
    private static final String PASSWORD = ""; // si tienes contraseña en MySQL escríbela aquí

    public static Connection conectar() {
        try {
            Connection cn = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexion exitosa");
            return cn;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}