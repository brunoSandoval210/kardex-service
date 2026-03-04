package com.krdx.proveedores.application.service;

import com.krdx.proveedores.application.dto.ActualizarProveedorCommand;
import com.krdx.proveedores.application.dto.ProveedorResponse;
import com.krdx.proveedores.domain.exception.ProveedorNotFoundException;
import com.krdx.proveedores.domain.model.Proveedor;
import com.krdx.proveedores.domain.port.in.ActualizarProveedorUseCase;
import com.krdx.proveedores.domain.port.out.ProveedorRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class ActualizarProveedorService implements ActualizarProveedorUseCase {
    private final ProveedorRepositoryPort repo;

    public ActualizarProveedorService(ProveedorRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public ProveedorResponse actualizar(UUID id, ActualizarProveedorCommand cmd) {
        Proveedor p = repo.findById(id).orElseThrow(() -> new ProveedorNotFoundException(id));
        p.actualizar(cmd.razonSocial(), cmd.rucNif(), cmd.contactoNombre(), cmd.email(), cmd.telefono());
        return ProveedorResponse.from(repo.save(p));
    }
}
