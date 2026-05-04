package com.gestion.util;

import com.gestion.exception.ValidacionException;
import com.gestion.model.Funcionario;

/**
 * Clase utilitaria para validar los datos de un Funcionario
 * antes de persistirlos en la base de datos.
 */
public class Validador {

    /**
     * Valida todos los campos requeridos de un funcionario.
     * Lanza ValidacionException si algún campo no es válido.
     * @param f funcionario a validar
     */
    public static void validarFuncionario(Funcionario f) {
        if (f.getCedula() == null || f.getCedula().trim().isEmpty()) {
            throw new ValidacionException("cedula", "La cédula es obligatoria.");
        }
        if (!f.getCedula().trim().matches("\\d{6,12}")) {
            throw new ValidacionException("cedula", "La cédula debe tener entre 6 y 12 dígitos numéricos.");
        }
        if (f.getNombres() == null || f.getNombres().trim().isEmpty()) {
            throw new ValidacionException("nombres", "Los nombres son obligatorios.");
        }
        if (f.getNombres().trim().length() < 2) {
            throw new ValidacionException("nombres", "Los nombres deben tener al menos 2 caracteres.");
        }
        if (f.getApellidos() == null || f.getApellidos().trim().isEmpty()) {
            throw new ValidacionException("apellidos", "Los apellidos son obligatorios.");
        }
        if (f.getApellidos().trim().length() < 2) {
            throw new ValidacionException("apellidos", "Los apellidos deben tener al menos 2 caracteres.");
        }
        if (f.getCorreo() == null || f.getCorreo().trim().isEmpty()) {
            throw new ValidacionException("correo", "El correo electrónico es obligatorio.");
        }
        if (!f.getCorreo().trim().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new ValidacionException("correo", "El correo electrónico no tiene un formato válido.");
        }
        if (f.getFechaIngreso() == null || f.getFechaIngreso().trim().isEmpty()) {
            throw new ValidacionException("fechaIngreso", "La fecha de ingreso es obligatoria.");
        }
        if (!f.getFechaIngreso().trim().matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new ValidacionException("fechaIngreso", "La fecha debe tener el formato AAAA-MM-DD.");
        }
        if (f.getSalario() <= 0) {
            throw new ValidacionException("salario", "El salario debe ser un valor positivo.");
        }
        if (f.getIdDepartamento() <= 0) {
            throw new ValidacionException("departamento", "Debe seleccionar un departamento.");
        }
        if (f.getIdCargo() <= 0) {
            throw new ValidacionException("cargo", "Debe seleccionar un cargo.");
        }
    }
}
