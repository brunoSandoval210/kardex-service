package com.krdx.catalogo.adapter.out.jpa.mapper;

import com.krdx.catalogo.adapter.out.jpa.entity.CategoriaEntity;
import com.krdx.catalogo.domain.model.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {

    public Categoria toDomain(CategoriaEntity e) {
        Categoria c = Categoria.of(e.getNombre(), e.getDescripcion());
        c.setId(e.getId());
        c.setActivo(e.isActivo());
        return c;
    }

    public CategoriaEntity toEntity(Categoria c) {
        CategoriaEntity e = new CategoriaEntity();
        e.setId(c.getId());
        e.setNombre(c.getNombre());
        e.setDescripcion(c.getDescripcion());
        e.setActivo(c.isActivo());
        return e;
    }
}
