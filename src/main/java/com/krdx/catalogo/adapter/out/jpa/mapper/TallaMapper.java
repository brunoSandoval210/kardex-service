package com.krdx.catalogo.adapter.out.jpa.mapper;

import com.krdx.catalogo.adapter.out.jpa.entity.TallaEntity;
import com.krdx.catalogo.domain.model.Talla;
import org.springframework.stereotype.Component;

@Component
public class TallaMapper {

    public Talla toDomain(TallaEntity e) {
        Talla t = Talla.of(e.getValor(), e.getTipo(), e.getOrdenVisual());
        t.setId(e.getId());
        t.setActivo(e.isActivo());
        return t;
    }

    public TallaEntity toEntity(Talla t) {
        TallaEntity e = new TallaEntity();
        e.setId(t.getId());
        e.setValor(t.getValor());
        e.setTipo(t.getTipo());
        e.setOrdenVisual(t.getOrdenVisual());
        e.setActivo(t.isActivo());
        return e;
    }
}
