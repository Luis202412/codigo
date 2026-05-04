package com.gestion.dao.impl;

import com.gestion.config.DatabaseConnection;
import com.gestion.dao.DepartamentoDao;
import com.gestion.exception.DaoException;
import com.gestion.model.Departamento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación DAO para la entidad Departamento.
 */
public class DepartamentoDaoImpl implements DepartamentoDao {

    @Override
    public List<Departamento> listar() {
        List<Departamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM departamentos ORDER BY nombre";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Departamento(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) {
            throw new DaoException("Error al listar departamentos: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Departamento buscarPorId(int id) {
        String sql = "SELECT * FROM departamentos WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Departamento(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                    );
                }
            }
        } catch (SQLException e) {
            throw new DaoException("Error al buscar departamento: " + e.getMessage(), e);
        }
        return null;
    }
}
