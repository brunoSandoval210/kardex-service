package com.krdx.catalogo.adapter.out.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
public class ProductoEntity {

    @Id
    private UUID id;

    @Column(name = "id_categoria", nullable = false)
    private UUID idCategoria;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "emoji_icono")
    private String emojiIcono;

    @Column(name = "precio_venta_estandar", nullable = false, precision = 12, scale = 2)
    private BigDecimal precioVentaEstandar;

    @Column(nullable = false)
    private boolean activo = true;
}
