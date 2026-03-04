package com.krdx.proveedores.domain.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.krdx.proveedores.domain.model.Proveedor;
import org.springframework.data.domain.Page;

public interface ProveedorRepositoryPort {
    Optional<Proveedor> findById(UUID id);

    Proveedor save(Proveedor proveedor);

    List<Proveedor> findAllActivos();
    
    Page<Proveedor> findAll(org.springframework.data.domain.Pageable pageable, String razonSocial, String rucNif, Boolean activo);
}
