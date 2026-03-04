package com.krdx.catalogo.domain.model;

import java.util.UUID;

public class Categoria {

    private UUID id;
    private String nombre;
    private String descripcion;
    private boolean activo;

    private Categoria() {
    }

    public static Categoria of(String nombre, String descripcion) {
        Categoria c = new Categoria();
        c.id = UUID.randomUUID();
        c.nombre = nombre;
        c.descripcion = descripcion;
        c.activo = true;
        return c;
    }

    public void actualizar(String nombre, String descripcion) {
        if (nombre != null && !nombre.isBlank())
            this.nombre = nombre;
        if (descripcion != null)
            this.descripcion = descripcion;
    }

    public void cambiarStatus() {
        this.activo = !this.activo;
    }

    public UUID getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
