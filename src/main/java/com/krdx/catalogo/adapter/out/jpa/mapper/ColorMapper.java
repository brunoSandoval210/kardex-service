package com.krdx.catalogo.adapter.out.jpa.mapper;

import com.krdx.catalogo.adapter.out.jpa.entity.ColorEntity;
import com.krdx.catalogo.domain.model.Color;
import org.springframework.stereotype.Component;

@Component
public class ColorMapper {

    public Color toDomain(ColorEntity e) {
        Color c = Color.of(e.getNombre(), e.getHexCode());
        c.setId(e.getId());
        c.setActivo(e.isActivo());
        return c;
    }

    public ColorEntity toEntity(Color c) {
        ColorEntity e = new ColorEntity();
        e.setId(c.getId());
        e.setNombre(c.getNombre());
        e.setHexCode(c.getHexCode());
        e.setActivo(c.isActivo());
        return e;
    }
}
