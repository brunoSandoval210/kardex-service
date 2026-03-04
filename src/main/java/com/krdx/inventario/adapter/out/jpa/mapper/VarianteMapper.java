package com.krdx.inventario.adapter.out.jpa.mapper;

import com.krdx.inventario.adapter.out.jpa.entity.VarianteEntity;
import com.krdx.inventario.domain.model.Variante;
import org.springframework.stereotype.Component;

@Component
public class VarianteMapper {

    public Variante toDomain(VarianteEntity e) {
        Variante v = Variante.crear(
                e.getIdProducto(), e.getIdColor(), e.getIdTalla(), e.getIdProveedor(),
                e.getPrecioVentaEspecifico(), e.getStockMinimo(),
                "", "", "", "" // SKU already set
        );
        v.setId(e.getId());
        v.setSku(e.getSku());
        v.setCostoCpp(e.getCostoCpp());
        v.setStockDisponible(e.getStockDisponible());
        v.setStockCuarentena(e.getStockCuarentena());
        v.setStockReservado(e.getStockReservado());
        v.setActivo(e.isActivo());
        return v;
    }

    public VarianteEntity toEntity(Variante v) {
        VarianteEntity e = new VarianteEntity();
        e.setId(v.getId());
        e.setSku(v.getSku());
        e.setIdProducto(v.getIdProducto());
        e.setIdColor(v.getIdColor());
        e.setIdTalla(v.getIdTalla());
        e.setIdProveedor(v.getIdProveedor());
        e.setCostoCpp(v.getCostoCpp());
        e.setPrecioVentaEspecifico(v.getPrecioVentaEspecifico());
        e.setStockDisponible(v.getStockDisponible());
        e.setStockCuarentena(v.getStockCuarentena());
        e.setStockReservado(v.getStockReservado());
        e.setStockMinimo(v.getStockMinimo());
        e.setActivo(v.isActivo());
        return e;
    }
}
