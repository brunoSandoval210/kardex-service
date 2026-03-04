package com.krdx.inventario.domain.exception;

import java.util.UUID;

public class ProductoNotFoundException extends RuntimeException {
    public ProductoNotFoundException(UUID id) {
        super("Producto no encontrado con id: " + id);
    }
}
