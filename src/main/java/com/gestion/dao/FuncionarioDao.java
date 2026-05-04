package com.gestion.dao;

import com.gestion.model.Funcionario;
import java.util.List;

/**
 * Interfaz DAO (Data Access Object) para la entidad Funcionario.
 * Define el contrato de operaciones CRUD.
 * 
 * El patrón DAO separa la lógica de acceso a datos
 * de la lógica de negocio de la aplicación.
 */
public interface FuncionarioDao {

    /**
     * Lista todos los funcionarios registrados en la base de datos.
     * @return Lista de funcionarios con sus relaciones cargadas
     */
    List<Funcionario> listar();

    /**
     * Busca un funcionario por su ID.
     * @param id identificador único del funcionario
     * @return Funcionario encontrado o null si no existe
     */
    Funcionario buscarPorId(int id);

    /**
     * Busca funcionarios cuyo nombre o cédula contengan el texto dado.
     * @param texto texto a buscar
     * @return Lista de funcionarios que coinciden
     */
    List<Funcionario> buscar(String texto);

    /**
     * Registra un nuevo funcionario en la base de datos.
     * @param funcionario objeto con los datos del funcionario
     * @return true si se registró correctamente, false en caso contrario
     */
    boolean crear(Funcionario funcionario);

    /**
     * Actualiza los datos de un funcionario existente.
     * @param funcionario objeto con los datos actualizados
     * @return true si se actualizó correctamente, false en caso contrario
     */
    boolean actualizar(Funcionario funcionario);

    /**
     * Elimina un funcionario por su ID.
     * @param id identificador único del funcionario
     * @return true si se eliminó correctamente, false en caso contrario
     */
    boolean eliminar(int id);
}
