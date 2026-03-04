package com.krdx.inventario.adapter.out.jpa.mapper;

import com.krdx.inventario.adapter.out.jpa.entity.MovimientoEntity;
import com.krdx.inventario.domain.model.Movimiento;
import org.springframework.stereotype.Component;

@Component
public class MovimientoMapper {

    public Movimiento toDomain(MovimientoEntity e) {
        Movimiento m = Movimiento.crear(
                e.getIdVariante(), e.getTipo(), e.getCantidad(),
                e.getCostoUnitario(), e.getCppResultante(),
                e.getEstadoOrigen(), e.getEstadoDestino(), e.getMotivo());
        m.setId(e.getId());
        m.setFechaHora(e.getFechaHora());
        return m;
    }

    public MovimientoEntity toEntity(Movimiento m) {
        MovimientoEntity e = new MovimientoEntity();
        e.setId(m.getId());
        e.setIdVariante(m.getIdVariante());
        e.setFechaHora(m.getFechaHora());
        e.setTipo(m.getTipo());
        e.setCantidad(m.getCantidad());
        e.setCostoUnitario(m.getCostoUnitario());
        e.setCppResultante(m.getCppResultante());
        e.setEstadoOrigen(m.getEstadoOrigen());
        e.setEstadoDestino(m.getEstadoDestino());
        e.setMotivo(m.getMotivo());
        return e;
    }
}
