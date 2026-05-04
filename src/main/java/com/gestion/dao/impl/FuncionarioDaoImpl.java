package com.gestion.dao.impl;

import com.gestion.config.DatabaseConnection;
import com.gestion.dao.FuncionarioDao;
import com.gestion.exception.DaoException;
import com.gestion.model.Cargo;
import com.gestion.model.Departamento;
import com.gestion.model.Funcionario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación concreta del DAO para Funcionario usando SQLite.
 * Implementa el patrón DAO separando la lógica de acceso a datos
 * de la lógica de la interfaz de usuario.
 */
public class FuncionarioDaoImpl implements FuncionarioDao {

    private static final String SQL_LISTAR =
        "SELECT f.*, d.nombre AS dep_nombre, d.descripcion AS dep_desc,"
            + " c.nombre AS cargo_nombre, c.nivel_salarial"
            + " FROM funcionarios f"
            + " JOIN departamentos d ON f.id_departamento = d.id"
            + " JOIN cargos c ON f.id_cargo = c.id"
            + " ORDER BY f.apellidos, f.nombres";

    private static final String SQL_BUSCAR_ID =
        "SELECT f.*, d.nombre AS dep_nombre, d.descripcion AS dep_desc,"
            + " c.nombre AS cargo_nombre, c.nivel_salarial"
            + " FROM funcionarios f"
            + " JOIN departamentos d ON f.id_departamento = d.id"
            + " JOIN cargos c ON f.id_cargo = c.id"
            + " WHERE f.id = ?";

    private static final String SQL_BUSCAR =
        "SELECT f.*, d.nombre AS dep_nombre, d.descripcion AS dep_desc,"
            + " c.nombre AS cargo_nombre, c.nivel_salarial"
            + " FROM funcionarios f"
            + " JOIN departamentos d ON f.id_departamento = d.id"
            + " JOIN cargos c ON f.id_cargo = c.id"
            + " WHERE f.nombres LIKE ? OR f.apellidos LIKE ? OR f.cedula LIKE ?"
            + " ORDER BY f.apellidos, f.nombres";

    private static final String SQL_CREAR =
        "INSERT INTO funcionarios"
            + " (cedula, nombres, apellidos, correo, telefono, fecha_ingreso, salario, activo, id_departamento, id_cargo)"
            + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
        "UPDATE funcionarios SET"
            + " cedula = ?, nombres = ?, apellidos = ?, correo = ?, telefono = ?,"
            + " fecha_ingreso = ?, salario = ?, activo = ?, id_departamento = ?, id_cargo = ?"
            + " WHERE id = ?";

    private static final String SQL_ELIMINAR = "DELETE FROM funcionarios WHERE id = ?";

    @Override
    public List<Funcionario> listar() {
        List<Funcionario> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SQL_LISTAR)) {

            while (rs.next()) {
                lista.add(mapearFuncionario(rs));
            }
        } catch (SQLException e) {
            throw new DaoException("Error al listar funcionarios: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Funcionario buscarPorId(int id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_BUSCAR_ID)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearFuncionario(rs);
                }
            }
        } catch (SQLException e) {
            throw new DaoException("Error al buscar funcionario por ID: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public List<Funcionario> buscar(String texto) {
        List<Funcionario> lista = new ArrayList<>();
        String patron = "%" + texto + "%";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_BUSCAR)) {

            ps.setString(1, patron);
            ps.setString(2, patron);
            ps.setString(3, patron);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearFuncionario(rs));
                }
            }
        } catch (SQLException e) {
            throw new DaoException("Error al buscar funcionarios: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public boolean crear(Funcionario f) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_CREAR)) {

            ps.setString(1, f.getCedula());
            ps.setString(2, f.getNombres());
            ps.setString(3, f.getApellidos());
            ps.setString(4, f.getCorreo());
            ps.setString(5, f.getTelefono());
            ps.setString(6, f.getFechaIngreso());
            ps.setDouble(7, f.getSalario());
            ps.setInt(8, f.isActivo() ? 1 : 0);
            ps.setInt(9, f.getIdDepartamento());
            ps.setInt(10, f.getIdCargo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            if (e.getMessage().contains("UNIQUE constraint failed")) {
                throw new DaoException("La cédula '" + f.getCedula() + "' ya está registrada.", 1001, e);
            }
            throw new DaoException("Error al crear funcionario: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean actualizar(Funcionario f) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_ACTUALIZAR)) {

            ps.setString(1, f.getCedula());
            ps.setString(2, f.getNombres());
            ps.setString(3, f.getApellidos());
            ps.setString(4, f.getCorreo());
            ps.setString(5, f.getTelefono());
            ps.setString(6, f.getFechaIngreso());
            ps.setDouble(7, f.getSalario());
            ps.setInt(8, f.isActivo() ? 1 : 0);
            ps.setInt(9, f.getIdDepartamento());
            ps.setInt(10, f.getIdCargo());
            ps.setInt(11, f.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            if (e.getMessage().contains("UNIQUE constraint failed")) {
                throw new DaoException("La cédula '" + f.getCedula() + "' ya está registrada por otro funcionario.", 1001, e);
            }
            throw new DaoException("Error al actualizar funcionario: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean eliminar(int id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_ELIMINAR)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DaoException("Error al eliminar funcionario: " + e.getMessage(), e);
        }
    }

    /**
     * Mapea un ResultSet a un objeto Funcionario con sus relaciones.
     */
    private Funcionario mapearFuncionario(ResultSet rs) throws SQLException {
        Funcionario f = new Funcionario();
        f.setId(rs.getInt("id"));
        f.setCedula(rs.getString("cedula"));
        f.setNombres(rs.getString("nombres"));
        f.setApellidos(rs.getString("apellidos"));
        f.setCorreo(rs.getString("correo"));
        f.setTelefono(rs.getString("telefono"));
        f.setFechaIngreso(rs.getString("fecha_ingreso"));
        f.setSalario(rs.getDouble("salario"));
        f.setActivo(rs.getInt("activo") == 1);
        f.setIdDepartamento(rs.getInt("id_departamento"));
        f.setIdCargo(rs.getInt("id_cargo"));

        // Cargar relaciones
        Departamento dep = new Departamento();
        dep.setId(rs.getInt("id_departamento"));
        dep.setNombre(rs.getString("dep_nombre"));
        dep.setDescripcion(rs.getString("dep_desc"));
        f.setDepartamento(dep);

        Cargo cargo = new Cargo();
        cargo.setId(rs.getInt("id_cargo"));
        cargo.setNombre(rs.getString("cargo_nombre"));
        cargo.setNivelSalarial(rs.getString("nivel_salarial"));
        f.setCargo(cargo);

        return f;
    }
}
