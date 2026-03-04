package com.krdx.proveedores.application.service;

import com.krdx.proveedores.application.dto.CrearProveedorCommand;
import com.krdx.proveedores.application.dto.ProveedorResponse;
import com.krdx.proveedores.domain.model.Proveedor;
import com.krdx.proveedores.domain.port.in.CrearProveedorUseCase;
import com.krdx.proveedores.domain.port.out.ProveedorRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CrearProveedorService implements CrearProveedorUseCase {
    private final ProveedorRepositoryPort repo;

    public CrearProveedorService(ProveedorRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public ProveedorResponse crear(CrearProveedorCommand cmd) {
        return ProveedorResponse.from(repo.save(
                Proveedor.of(cmd.razonSocial(), cmd.rucNif(), cmd.contactoNombre(), cmd.email(), cmd.telefono())));
    }
}
