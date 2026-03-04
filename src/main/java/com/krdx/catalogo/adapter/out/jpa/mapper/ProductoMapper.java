package com.krdx.catalogo.adapter.out.jpa.mapper;

import com.krdx.catalogo.adapter.out.jpa.entity.ProductoEntity;
import com.krdx.catalogo.domain.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto toDomain(ProductoEntity e) {
        Producto p = Producto.of(e.getIdCategoria(), e.getNombre(), e.getDescripcion(),
                e.getEmojiIcono(), e.getPrecioVentaEstandar());
        p.setId(e.getId());
        p.setActivo(e.isActivo());
        return p;
    }

    public ProductoEntity toEntity(Producto p) {
        ProductoEntity e = new ProductoEntity();
        e.setId(p.getId());
        e.setIdCategoria(p.getIdCategoria());
        e.setNombre(p.getNombre());
        e.setDescripcion(p.getDescripcion());
        e.setEmojiIcono(p.getEmojiIcono());
        e.setPrecioVentaEstandar(p.getPrecioVentaEstandar());
        e.setActivo(p.isActivo());
        return e;
    }
}
