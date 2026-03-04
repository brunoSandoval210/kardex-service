package com.krdx.proveedores.adapter.out.jpa.mapper;

import com.krdx.proveedores.adapter.out.jpa.entity.ProveedorEntity;
import com.krdx.proveedores.domain.model.Proveedor;
import org.springframework.stereotype.Component;

@Component
public class ProveedorMapper {

    public Proveedor toDomain(ProveedorEntity e) {
        Proveedor p = Proveedor.of(e.getRazonSocial(), e.getRucNif(), e.getContactoNombre(), e.getEmail(),
                e.getTelefono());
        p.setId(e.getId());
        p.setActivo(e.isActivo());
        return p;
    }

    public ProveedorEntity toEntity(Proveedor p) {
        ProveedorEntity e = new ProveedorEntity();
        e.setId(p.getId());
        e.setRazonSocial(p.getRazonSocial());
        e.setRucNif(p.getRucNif());
        e.setContactoNombre(p.getContactoNombre());
        e.setEmail(p.getEmail());
        e.setTelefono(p.getTelefono());
        e.setActivo(p.isActivo());
        return e;
    }
}
