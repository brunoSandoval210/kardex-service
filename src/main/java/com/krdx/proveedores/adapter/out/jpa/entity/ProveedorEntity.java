package com.krdx.proveedores.adapter.out.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "proveedores")
@Getter
@Setter
@NoArgsConstructor
public class ProveedorEntity {
    @Id
    private UUID id;

    @Column(name = "razon_social", nullable = false)
    private String razonSocial;

    @Column(name = "ruc_nif", nullable = false)
    private String rucNif;

    @Column(name = "contacto_nombre")
    private String contactoNombre;

    private String email;
    private String telefono;

    @Column(nullable = false)
    private boolean activo = true;
}
