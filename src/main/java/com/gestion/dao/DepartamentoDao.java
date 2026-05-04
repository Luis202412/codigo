package com.gestion.dao;

import com.gestion.model.Departamento;
import java.util.List;

/**
 * Interfaz DAO para la entidad Departamento.
 */
public interface DepartamentoDao {
    List<Departamento> listar();
    Departamento buscarPorId(int id);
}
