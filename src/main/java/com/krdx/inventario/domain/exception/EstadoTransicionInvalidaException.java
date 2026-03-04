package com.krdx.inventario.domain.exception;

public class EstadoTransicionInvalidaException extends RuntimeException {
    public EstadoTransicionInvalidaException(String mensaje) {
        super(mensaje);
    }
}
