package com.gestion.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria para gestionar la conexión a la base de datos SQLite.
 * Implementa el patrón Singleton para garantizar una única instancia de conexión.
 */
public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:funcionarios.db";
    private static Connection connection = null;

    // Constructor privado - patrón Singleton
    private DatabaseConnection() {}

    /**
     * Obtiene la conexión a la base de datos. Si no existe o está cerrada, la crea.
     * @return Connection objeto de conexión a SQLite
     * @throws SQLException si ocurre un error al conectar
     */
    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(URL);
                connection.setAutoCommit(true);
                System.out.println("Conexión a SQLite establecida.");
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver SQLite no encontrado: " + e.getMessage());
        }
        return connection;
    }

    /**
     * Cierra la conexión a la base de datos si está abierta.
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión a SQLite cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
