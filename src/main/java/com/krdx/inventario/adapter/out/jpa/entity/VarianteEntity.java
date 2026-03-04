package com.krdx.inventario.adapter.out.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "variantes")
@Getter
@Setter
@NoArgsConstructor
public class VarianteEntity {

    @Id
    private UUID id;

    @Column(unique = true, nullable = false)
    private String sku;

    @Column(name = "id_producto", nullable = false)
    private UUID idProducto;

    @Column(name = "id_color", nullable = false)
    private UUID idColor;

    @Column(name = "id_talla", nullable = false)
    private UUID idTalla;

    @Column(name = "id_proveedor", nullable = false)
    private UUID idProveedor;

    @Column(name = "costo_cpp", precision = 12, scale = 4)
    private BigDecimal costoCpp;

    @Column(name = "precio_venta_especifico", precision = 12, scale = 2)
    private BigDecimal precioVentaEspecifico;

    @Column(name = "stock_disponible", nullable = false)
    private int stockDisponible;

    @Column(name = "stock_cuarentena", nullable = false)
    private int stockCuarentena;

    @Column(name = "stock_reservado", nullable = false)
    private int stockReservado;

    @Column(name = "stock_minimo", nullable = false)
    private int stockMinimo;

    @Column(nullable = false)
    private boolean activo = true;
}
