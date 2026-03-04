package com.krdx.catalogo.application.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.domain.exception.ProductoNotFoundException;
import com.krdx.catalogo.domain.model.Producto;
import com.krdx.catalogo.domain.port.in.DesactivarProductoUseCase;
import com.krdx.catalogo.domain.port.out.ProductoRepositoryPort;

@Service
@Transactional
public class DesactivarProductoService implements DesactivarProductoUseCase {

    private final ProductoRepositoryPort repositoryPort;

    public DesactivarProductoService(ProductoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public void desactivar(UUID id) {
        Producto producto = repositoryPort.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        producto.cambiarStatus();
        repositoryPort.save(producto);
    }
}
