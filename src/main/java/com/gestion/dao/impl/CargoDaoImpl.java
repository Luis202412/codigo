package com.gestion.dao.impl;

import com.gestion.config.DatabaseConnection;
import com.gestion.dao.CargoDao;
import com.gestion.exception.DaoException;
import com.gestion.model.Cargo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación DAO para la entidad Cargo.
 */
public class CargoDaoImpl implements CargoDao {

    @Override
    public List<Cargo> listar() {
        List<Cargo> lista = new ArrayList<>();
        String sql = "SELECT * FROM cargos ORDER BY nombre";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cargo(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("nivel_salarial")
                ));
            }
        } catch (SQLException e) {
            throw new DaoException("Error al listar cargos: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Cargo buscarPorId(int id) {
        String sql = "SELECT * FROM cargos WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cargo(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("nivel_salarial")
                    );
                }
            }
        } catch (SQLException e) {
            throw new DaoException("Error al buscar cargo: " + e.getMessage(), e);
        }
        return null;
    }
}
