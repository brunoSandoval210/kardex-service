package com.krdx.proveedores.application.service;

import com.krdx.proveedores.domain.exception.ProveedorNotFoundException;
import com.krdx.proveedores.domain.model.Proveedor;
import com.krdx.proveedores.domain.port.in.DesactivarProveedorUseCase;
import com.krdx.proveedores.domain.port.out.ProveedorRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class DesactivarProveedorService implements DesactivarProveedorUseCase {
    private final ProveedorRepositoryPort repo;

    public DesactivarProveedorService(ProveedorRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public void desactivar(UUID id) {
        Proveedor p = repo.findById(id).orElseThrow(() -> new ProveedorNotFoundException(id));
        p.actualizarEstado();
        repo.save(p);
    }
}
