package com.krdx.inventario.domain.exception;

import java.util.UUID;

public class VarianteNotFoundException extends RuntimeException {
    public VarianteNotFoundException(UUID id) {
        super("Variante no encontrada con id: " + id);
    }
}
