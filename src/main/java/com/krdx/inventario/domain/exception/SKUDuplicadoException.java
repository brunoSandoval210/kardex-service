package com.krdx.inventario.domain.exception;

public class SKUDuplicadoException extends RuntimeException {
    public SKUDuplicadoException(String sku) {
        super("El SKU ya existe: " + sku);
    }
}
