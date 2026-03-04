package com.krdx.catalogo.domain.model;

import java.util.UUID;

public class Color {

    private UUID id;
    private String nombre;
    private String hexCode;
    private boolean activo;

    private Color() {
    }

    public static Color of(String nombre, String hexCode) {
        Color c = new Color();
        c.id = UUID.randomUUID();
        c.nombre = nombre;
        c.hexCode = hexCode;
        c.activo = true;
        return c;
    }

    public void actualizar(String nombre, String hexCode) {
        if (nombre != null && !nombre.isBlank())
            this.nombre = nombre;
        if (hexCode != null && !hexCode.isBlank())
            this.hexCode = hexCode;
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

    public String getHexCode() {
        return hexCode;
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

    public void setHexCode(String hexCode) {
        this.hexCode = hexCode;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
