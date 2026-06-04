package com.challenge.cuentas.domain.exception;

public class ServicioException extends RuntimeException {
    public ServicioException(String mensaje){
        super(mensaje);
    }
    public ServicioException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
