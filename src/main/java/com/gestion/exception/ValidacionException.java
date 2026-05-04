package com.gestion.exception;

/**
 * Excepción personalizada para errores de validación de datos
 * antes de persistir en la base de datos.
 */
public class ValidacionException extends RuntimeException {

    private final String campo;

    public ValidacionException(String mensaje) {
        super(mensaje);
        this.campo = null;
    }

    public ValidacionException(String campo, String mensaje) {
        super(mensaje);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
