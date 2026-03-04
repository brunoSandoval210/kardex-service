package com.krdx.catalogo.adapter.out.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "colores")
@Getter
@Setter
@NoArgsConstructor
public class ColorEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "hex_code", nullable = false)
    private String hexCode;

    @Column(nullable = false)
    private boolean activo = true;
}
