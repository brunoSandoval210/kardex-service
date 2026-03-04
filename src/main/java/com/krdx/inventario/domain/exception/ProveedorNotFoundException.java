package com.krdx.inventario.domain.exception;

import java.util.UUID;

public class ProveedorNotFoundException extends RuntimeException {
    public ProveedorNotFoundException(UUID id) {
        super("Proveedor no encontrado con id: " + id);
    }
}
