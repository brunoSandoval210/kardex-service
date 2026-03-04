package com.krdx.proveedores.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.proveedores.application.dto.ProveedorResponse;
import com.krdx.proveedores.domain.port.in.ListarProveedoresActivosUseCase;
import com.krdx.proveedores.domain.port.out.ProveedorRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarProveedoresActivosService implements ListarProveedoresActivosUseCase {
    private final ProveedorRepositoryPort repo;

    public ListarProveedoresActivosService(ProveedorRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public List<ProveedorResponse> listar() {
        return repo.findAllActivos().stream().map(ProveedorResponse::from).toList();
    }
}
