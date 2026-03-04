package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.ProductoResponse;
import com.krdx.catalogo.domain.exception.ProductoNotFoundException;
import com.krdx.catalogo.domain.port.in.ObtenerProductoUseCase;
import com.krdx.catalogo.domain.port.out.ProductoRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ObtenerProductoService implements ObtenerProductoUseCase {

    private final ProductoRepositoryPort repositoryPort;

    public ObtenerProductoService(ProductoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public ProductoResponse obtener(UUID id) {
        return repositoryPort.findById(id)
                .map(ProductoResponse::from)
                .orElseThrow(() -> new ProductoNotFoundException(id));
    }
}
