package com.gestion.dao;

import com.gestion.model.Cargo;
import java.util.List;

/**
 * Interfaz DAO para la entidad Cargo.
 */
public interface CargoDao {
    List<Cargo> listar();
    Cargo buscarPorId(int id);
}
