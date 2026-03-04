package com.krdx.inventario.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Movimiento {

    private UUID id;
    private UUID idVariante;
    private LocalDateTime fechaHora;
    private TipoMovimiento tipo;
    private int cantidad;
    private BigDecimal costoUnitario;
    private BigDecimal cppResultante;
    private EstadoStock estadoOrigen;
    private EstadoStock estadoDestino;
    private String motivo;

    private Movimiento() {
    }

    public static Movimiento crear(UUID idVariante, TipoMovimiento tipo, int cantidad,
            BigDecimal costoUnitario, BigDecimal cppResultante,
            EstadoStock estadoOrigen, EstadoStock estadoDestino, String motivo) {
        Movimiento m = new Movimiento();
        m.id = UUID.randomUUID();
        m.idVariante = idVariante;
        m.fechaHora = LocalDateTime.now();
        m.tipo = tipo;
        m.cantidad = cantidad;
        m.costoUnitario = costoUnitario;
        m.cppResultante = cppResultante;
        m.estadoOrigen = estadoOrigen;
        m.estadoDestino = estadoDestino;
        m.motivo = motivo;
        return m;
    }

    public UUID getId() {
        return id;
    }

    public UUID getIdVariante() {
        return idVariante;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getCostoUnitario() {
        return costoUnitario;
    }

    public BigDecimal getCppResultante() {
        return cppResultante;
    }

    public EstadoStock getEstadoOrigen() {
        return estadoOrigen;
    }

    public EstadoStock getEstadoDestino() {
        return estadoDestino;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setIdVariante(UUID idVariante) {
        this.idVariante = idVariante;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setTipo(TipoMovimiento tipo) {
        this.tipo = tipo;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setCostoUnitario(BigDecimal costoUnitario) {
        this.costoUnitario = costoUnitario;
    }

    public void setCppResultante(BigDecimal cppResultante) {
        this.cppResultante = cppResultante;
    }

    public void setEstadoOrigen(EstadoStock estadoOrigen) {
        this.estadoOrigen = estadoOrigen;
    }

    public void setEstadoDestino(EstadoStock estadoDestino) {
        this.estadoDestino = estadoDestino;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}
