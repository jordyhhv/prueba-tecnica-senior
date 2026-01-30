package com.api.cuentas.exception;

public class CuentaNoDisponibleException extends RuntimeException {
    public CuentaNoDisponibleException(String message) {
        super(message);
    }
}
