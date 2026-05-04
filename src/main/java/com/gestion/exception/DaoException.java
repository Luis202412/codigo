package com.gestion.exception;

/**
 * Excepción personalizada para errores de acceso a datos (capa DAO).
 * Extiende RuntimeException para ser una excepción no verificada.
 */
public class DaoException extends RuntimeException {

    private final int codigoError;

    public DaoException(String mensaje) {
        super(mensaje);
        this.codigoError = 0;
    }

    public DaoException(String mensaje, int codigoError) {
        super(mensaje);
        this.codigoError = codigoError;
    }

    public DaoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
        this.codigoError = 0;
    }

    public DaoException(String mensaje, int codigoError, Throwable causa) {
        super(mensaje, causa);
        this.codigoError = codigoError;
    }

    public int getCodigoError() {
        return codigoError;
    }
}
