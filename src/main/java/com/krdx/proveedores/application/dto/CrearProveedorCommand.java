package com.krdx.proveedores.application.dto;

import jakarta.validation.constraints.NotBlank;

public record CrearProveedorCommand(
        @NotBlank String razonSocial,
        @NotBlank String rucNif,
        String contactoNombre,
        String email,
        String telefono) {
}
