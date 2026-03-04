package com.krdx.proveedores.application.service;

import com.krdx.proveedores.application.dto.ProveedorResponse;
import com.krdx.proveedores.domain.exception.ProveedorNotFoundException;
import com.krdx.proveedores.domain.port.in.ObtenerProveedorUseCase;
import com.krdx.proveedores.domain.port.out.ProveedorRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ObtenerProveedorService implements ObtenerProveedorUseCase {
    private final ProveedorRepositoryPort repo;

    public ObtenerProveedorService(ProveedorRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public ProveedorResponse obtener(UUID id) {
        return repo.findById(id).map(ProveedorResponse::from)
                .orElseThrow(() -> new ProveedorNotFoundException(id));
    }
}
