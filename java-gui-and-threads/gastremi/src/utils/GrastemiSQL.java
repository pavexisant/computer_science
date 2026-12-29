/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author pavex
 */
public class GrastemiSQL {
    private static Connection connection = null;

    // Ruta al archivo .db (ajústala si lo tienes en otra carpeta)
    private static final String URL = "jdbc:sqlite:gastremi.db";
    
    // Método que devuelve siempre la misma conexión
    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(URL);
                System.out.println("Conexión a SQLite establecida.");
            } catch (SQLException e) {
                System.out.println("Error al conectar: " + e.getMessage());
            }
        }
        return connection;
    }
}
