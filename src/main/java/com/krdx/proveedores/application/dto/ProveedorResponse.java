package com.krdx.proveedores.application.dto;

import com.krdx.proveedores.domain.model.Proveedor;

import java.util.UUID;

public record ProveedorResponse(
        UUID id,
        String razonSocial,
        String rucNif,
        String contactoNombre,
        String email,
        String telefono,
        boolean activo) {
    public static ProveedorResponse from(Proveedor p) {
        return new ProveedorResponse(p.getId(), p.getRazonSocial(), p.getRucNif(),
                p.getContactoNombre(), p.getEmail(), p.getTelefono(), p.isActivo());
    }
}
