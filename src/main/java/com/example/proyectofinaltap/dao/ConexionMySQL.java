package com.example.proyectofinaltap.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de conexión a MySQL implementada bajo el patrón de diseño Singleton
 * para reutilizar una única instancia activa en toda la aplicación.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class ConexionMySQL {
    private static Connection con = null;
    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String USER = "root";
    private static final String PASSWORD = "0101";

    private ConexionMySQL() {
    }

    /**
     * Obtiene la instancia activa de conexión JDBC hacia {@code hotel_db}.
     * Si la conexión es nula o está cerrada, crea una nueva.
     *
     * @return Objeto {@link Connection} listo para ejecutar consultas, o {@code null} si falla.
     */
    public static Connection getInstancia() {
        try {
            if (con == null || con.isClosed()) {
                con = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (SQLException e) {
            System.err.println("ERROR al conectar con la base de datos: " + e.getMessage());
        }
        return con;
    }
}