package com.krdx.catalogo.domain.model;

import java.util.UUID;

public class Talla {

    private UUID id;
    private String valor;
    private TipoTalla tipo;
    private int ordenVisual;
    private boolean activo;

    private Talla() {
    }

    public static Talla of(String valor, TipoTalla tipo, int ordenVisual) {
        Talla t = new Talla();
        t.id = UUID.randomUUID();
        t.valor = valor;
        t.tipo = tipo;
        t.ordenVisual = ordenVisual;
        t.activo = true;
        return t;
    }

    public void actualizar(String valor, TipoTalla tipo, int ordenVisual) {
        if (valor != null && !valor.isBlank())
            this.valor = valor;
        if (tipo != null)
            this.tipo = tipo;
        if (ordenVisual > 0)
            this.ordenVisual = ordenVisual;
    }

    public void cambiarStatus() {
        this.activo = !this.activo;
    }

    public UUID getId() {
        return id;
    }

    public String getValor() {
        return valor;
    }

    public TipoTalla getTipo() {
        return tipo;
    }

    public int getOrdenVisual() {
        return ordenVisual;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public void setTipo(TipoTalla tipo) {
        this.tipo = tipo;
    }

    public void setOrdenVisual(int ordenVisual) {
        this.ordenVisual = ordenVisual;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
