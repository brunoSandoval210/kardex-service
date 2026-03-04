package com.krdx.proveedores.application.dto;

public record ActualizarProveedorCommand(
        String razonSocial,
        String rucNif,
        String contactoNombre,
        String email,
        String telefono) {
}
