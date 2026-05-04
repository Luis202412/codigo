package com.gestion.config;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase responsable de inicializar la base de datos:
 * crear tablas y poblar datos iniciales.
 */
public class DatabaseInitializer {

    /**
     * Inicializa la base de datos creando todas las tablas
     * y poblándolas con datos de ejemplo si están vacías.
     */
    public static void initialize() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // Habilitar claves foráneas en SQLite
            stmt.execute("PRAGMA foreign_keys = ON;");

            // ============================================================
            // SCRIPT DE CREACIÓN DE BASE DE DATOS
            // ============================================================

            // Tabla: departamentos
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS departamentos ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " nombre TEXT NOT NULL UNIQUE,"
                    + " descripcion TEXT"
                    + ");");

            // Tabla: cargos
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS cargos ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " nombre TEXT NOT NULL UNIQUE,"
                    + " nivel_salarial TEXT"
                    + ");");

            // Tabla: funcionarios (tabla principal del CRUD)
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS funcionarios ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " cedula TEXT NOT NULL UNIQUE,"
                    + " nombres TEXT NOT NULL,"
                    + " apellidos TEXT NOT NULL,"
                    + " correo TEXT NOT NULL,"
                    + " telefono TEXT,"
                    + " fecha_ingreso TEXT NOT NULL,"
                    + " salario REAL NOT NULL,"
                    + " activo INTEGER NOT NULL DEFAULT 1,"
                    + " id_departamento INTEGER NOT NULL,"
                    + " id_cargo INTEGER NOT NULL,"
                    + " FOREIGN KEY (id_departamento) REFERENCES departamentos(id),"
                    + " FOREIGN KEY (id_cargo) REFERENCES cargos(id)"
                    + ");");

            // ============================================================
            // SCRIPT DE POBLADO DE DATOS INICIALES
            // ============================================================
            poblarDatosIniciales(stmt);

            System.out.println("Base de datos inicializada correctamente.");

        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }

    private static void poblarDatosIniciales(Statement stmt) throws SQLException {

        // Insertar departamentos si no existen
        stmt.execute(
            "INSERT OR IGNORE INTO departamentos (nombre, descripcion) VALUES"
                + " ('Recursos Humanos', 'Gestión del talento humano'),"
                + " ('Tecnología', 'Desarrollo y soporte de sistemas'),"
                + " ('Contabilidad', 'Gestión financiera y contable'),"
                + " ('Operaciones', 'Gestión de procesos operativos'),"
                + " ('Dirección General', 'Dirección y toma de decisiones');");

        // Insertar cargos si no existen
        stmt.execute(
            "INSERT OR IGNORE INTO cargos (nombre, nivel_salarial) VALUES"
                + " ('Analista', 'Junior'),"
                + " ('Desarrollador', 'Semi-Senior'),"
                + " ('Coordinador', 'Senior'),"
                + " ('Jefe de Área', 'Gerencial'),"
                + " ('Director', 'Ejecutivo');");

        // Insertar funcionarios de ejemplo si la tabla está vacía
        stmt.execute(
            "INSERT OR IGNORE INTO funcionarios"
                + " (cedula, nombres, apellidos, correo, telefono, fecha_ingreso, salario, activo, id_departamento, id_cargo)"
                + " VALUES"
                + " ('1001234567','Carlos','García López','carlos.garcia@entidad.gov.co','3001234567','2020-03-15',3500000.00,1,2,2),"
                + " ('1009876543','María','Rodríguez Pérez','maria.rodriguez@entidad.gov.co','3109876543','2019-07-01',4200000.00,1,1,3),"
                + " ('1005678901','Juan','Martínez Gómez','juan.martinez@entidad.gov.co','3205678901','2021-01-10',2800000.00,1,3,1),"
                + " ('1002345678','Ana','López Hernández','ana.lopez@entidad.gov.co','3002345678','2018-11-20',5500000.00,1,5,4),"
                + " ('1008765432','Pedro','Sánchez Díaz','pedro.sanchez@entidad.gov.co','3108765432','2022-06-05',3100000.00,1,4,2);");
    }
}
