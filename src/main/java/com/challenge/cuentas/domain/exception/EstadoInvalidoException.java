package com.challenge.cuentas.domain.exception;

public class EstadoInvalidoException extends RuntimeException{
    public EstadoInvalidoException( String estado){
        super("Estado invalido: " + estado);
    }

}