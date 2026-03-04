package com.krdx.catalogo.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public class Producto {

    private UUID id;
    private UUID idCategoria;
    private String nombre;
    private String descripcion;
    private String emojiIcono;
    // Es el precio base del producto, cualquier variante que crees de este valdra
    // su valor
    private BigDecimal precioVentaEstandar;
    private boolean activo;

    private Producto() {
    }

    public static Producto of(UUID idCategoria, String nombre, String descripcion,
            String emojiIcono, BigDecimal precioVentaEstandar) {
        Producto p = new Producto();
        p.id = UUID.randomUUID();
        p.idCategoria = idCategoria;
        p.nombre = nombre;
        p.descripcion = descripcion;
        p.emojiIcono = emojiIcono;
        p.precioVentaEstandar = precioVentaEstandar;
        p.activo = true;
        return p;
    }

    public void actualizar(String nombre, String descripcion, String emojiIcono,
            BigDecimal precioVentaEstandar, UUID idCategoria) {
        if (nombre != null && !nombre.isBlank())
            this.nombre = nombre;
        if (descripcion != null)
            this.descripcion = descripcion;
        if (emojiIcono != null)
            this.emojiIcono = emojiIcono;
        if (precioVentaEstandar != null)
            this.precioVentaEstandar = precioVentaEstandar;
        if (idCategoria != null)
            this.idCategoria = idCategoria;
    }

    public void cambiarStatus() {
        this.activo = !this.activo;
    }

    public UUID getId() {
        return id;
    }

    public UUID getIdCategoria() {
        return idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEmojiIcono() {
        return emojiIcono;
    }

    public BigDecimal getPrecioVentaEstandar() {
        return precioVentaEstandar;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setIdCategoria(UUID idCategoria) {
        this.idCategoria = idCategoria;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setEmojiIcono(String emojiIcono) {
        this.emojiIcono = emojiIcono;
    }

    public void setPrecioVentaEstandar(BigDecimal precioVentaEstandar) {
        this.precioVentaEstandar = precioVentaEstandar;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
