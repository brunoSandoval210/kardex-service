package com.krdx.inventario.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

import com.krdx.inventario.domain.exception.EstadoTransicionInvalidaException;
import com.krdx.inventario.domain.exception.StockInsuficienteException;

public class Variante {

    private UUID id;
    private String sku;
    private UUID idProducto;
    private UUID idColor;
    private UUID idTalla;
    private UUID idProveedor;
    private BigDecimal costoCpp;
    // Si es null, se toma el precio estandar del producto
    private BigDecimal precioVentaEspecifico;
    private int stockDisponible;
    private int stockCuarentena;
    private int stockReservado;
    private int stockMinimo;
    private boolean activo;

    private Variante() {
    }

    // ─── Factory method ───────────────────────────────────────────────────────

    public static Variante crear(UUID idProducto, UUID idColor, UUID idTalla, UUID idProveedor,
            BigDecimal precioVentaEspecifico,
            int stockMinimo,
            String prodPrefix, String colPrefix, String talValue, String provPrefix) {
        Variante v = new Variante();
        v.id = UUID.randomUUID();
        v.idProducto = idProducto;
        v.idColor = idColor;
        v.idTalla = idTalla;
        v.idProveedor = idProveedor;
        v.costoCpp = BigDecimal.ZERO;
        v.precioVentaEspecifico = precioVentaEspecifico;
        v.stockDisponible = 0;
        v.stockCuarentena = 0;
        v.stockReservado = 0;
        v.stockMinimo = stockMinimo;
        v.activo = true;
        v.sku = v.generarSku(prodPrefix, colPrefix, talValue, provPrefix);
        return v;
    }

    // ─── Lifecycle ───────────────────────────────────────────────────────────

    public void actualizar(BigDecimal precioVentaEspecifico, int stockMinimo) {
        if (precioVentaEspecifico != null)
            this.precioVentaEspecifico = precioVentaEspecifico;
        if (stockMinimo >= 0)
            this.stockMinimo = stockMinimo;
    }

    public void desactivar() {
        this.activo = false;
    }

    // ─── Business methods ─────────────────────────────────────────────────────

    public String generarSku(String prodPrefix, String colPrefix, String talValue, String provPrefix) {
        return (prodPrefix + "-" + colPrefix + "-" + talValue + "-" + provPrefix).toUpperCase();
    }

    public BigDecimal obtenerPrecioEfectivo(BigDecimal precioEstandarProducto) {
        return this.precioVentaEspecifico != null ? this.precioVentaEspecifico : precioEstandarProducto;
    }

    public BigDecimal recalcularCpp(int cantidadNueva, BigDecimal costoNuevo) {
        int stockAntes = this.stockDisponible + this.stockCuarentena + this.stockReservado;
        if (stockAntes == 0) {
            this.costoCpp = costoNuevo;
            return costoNuevo;
        }
        BigDecimal cppNuevo = (BigDecimal.valueOf(stockAntes).multiply(this.costoCpp)
                .add(BigDecimal.valueOf(cantidadNueva).multiply(costoNuevo)))
                .divide(BigDecimal.valueOf(stockAntes + cantidadNueva), 4, RoundingMode.HALF_UP);
        this.costoCpp = cppNuevo;
        return cppNuevo;
    }

    public void aplicarEntrada(int cantidad, EstadoStock estadoDestino) {
        switch(estadoDestino) {
            case DISPONIBLE:
                this.stockDisponible += cantidad;
                break;
            case CUARENTENA:
                this.stockCuarentena += cantidad;
                break;
            default:
                throw new EstadoTransicionInvalidaException("ENTRADA solo puede destinar a DISPONIBLE o CUARENTENA");
        }
    }

    public void aplicarSalida(int cantidad, EstadoStock estadoOrigen) {
        if (estadoOrigen == EstadoStock.RESERVADO) {
            if (this.stockReservado < cantidad) {
                throw new StockInsuficienteException("Stock reservado insuficiente para SALIDA: reservado="
                        + this.stockReservado + ", solicitado=" + cantidad);
            }
            this.stockReservado -= cantidad;
        } else {
            if (this.stockDisponible < cantidad) {
                throw new StockInsuficienteException("Stock disponible insuficiente para SALIDA: disponible="
                        + this.stockDisponible + ", solicitado=" + cantidad);
            }
            this.stockDisponible -= cantidad;
        }
    }

    public void aplicarReserva(int cantidad) {
        if (this.stockDisponible < cantidad) {
            throw new StockInsuficienteException("Stock disponible insuficiente para RESERVA: disponible="
                    + this.stockDisponible + ", solicitado=" + cantidad);
        }
        this.stockDisponible -= cantidad;
        this.stockReservado += cantidad;
    }

    public void liberarReserva(int cantidad) {
        if (this.stockReservado < cantidad) {
            throw new StockInsuficienteException("Stock reservado insuficiente para LIBERAR: reservado="
                    + this.stockReservado + ", solicitado=" + cantidad);
        }
        this.stockReservado -= cantidad;
        this.stockDisponible += cantidad;
    }

    public void aprobarCuarentena(int cantidad) {
        if (this.stockCuarentena < cantidad) {
            throw new StockInsuficienteException("Stock en cuarentena insuficiente para APROBAR: cuarentena="
                    + this.stockCuarentena + ", solicitado=" + cantidad);
        }
        this.stockCuarentena -= cantidad;
        this.stockDisponible += cantidad;
    }

    public void aplicarMerma(int cantidad) {
        if (this.stockDisponible < cantidad) {
            throw new StockInsuficienteException("Stock disponible insuficiente para MERMA: disponible="
                    + this.stockDisponible + ", solicitado=" + cantidad);
        }
        this.stockDisponible -= cantidad;
    }

    public void aplicarAjuste(int cantidad) {
        int resultado = this.stockDisponible + cantidad;
        if (resultado < 0) {
            throw new StockInsuficienteException("AJUSTE dejaría stock disponible negativo: actual="
                    + this.stockDisponible + ", ajuste=" + cantidad);
        }
        this.stockDisponible = resultado;
    }

    // ─── Getters & Setters ────────────────────────────────────────────────────

    public UUID getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public UUID getIdProducto() {
        return idProducto;
    }

    public UUID getIdColor() {
        return idColor;
    }

    public UUID getIdTalla() {
        return idTalla;
    }

    public UUID getIdProveedor() {
        return idProveedor;
    }

    public BigDecimal getCostoCpp() {
        return costoCpp;
    }

    public BigDecimal getPrecioVentaEspecifico() {
        return precioVentaEspecifico;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public int getStockCuarentena() {
        return stockCuarentena;
    }

    public int getStockReservado() {
        return stockReservado;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public void setIdProducto(UUID idProducto) {
        this.idProducto = idProducto;
    }

    public void setIdColor(UUID idColor) {
        this.idColor = idColor;
    }

    public void setIdTalla(UUID idTalla) {
        this.idTalla = idTalla;
    }

    public void setIdProveedor(UUID idProveedor) {
        this.idProveedor = idProveedor;
    }

    public void setCostoCpp(BigDecimal costoCpp) {
        this.costoCpp = costoCpp;
    }

    public void setPrecioVentaEspecifico(BigDecimal precioVentaEspecifico) {
        this.precioVentaEspecifico = precioVentaEspecifico;
    }

    public void setStockDisponible(int stockDisponible) {
        this.stockDisponible = stockDisponible;
    }

    public void setStockCuarentena(int stockCuarentena) {
        this.stockCuarentena = stockCuarentena;
    }

    public void setStockReservado(int stockReservado) {
        this.stockReservado = stockReservado;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
