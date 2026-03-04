package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.ActualizarProductoCommand;
import com.krdx.catalogo.application.dto.ProductoResponse;
import com.krdx.catalogo.domain.exception.ProductoNotFoundException;
import com.krdx.catalogo.domain.model.Producto;
import com.krdx.catalogo.domain.port.in.ActualizarProductoUseCase;
import com.krdx.catalogo.domain.port.out.ProductoRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class ActualizarProductoService implements ActualizarProductoUseCase {

    private final ProductoRepositoryPort repositoryPort;

    public ActualizarProductoService(ProductoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public ProductoResponse actualizar(UUID id, ActualizarProductoCommand cmd) {
        Producto producto = repositoryPort.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        producto.actualizar(cmd.nombre(), cmd.descripcion(), cmd.emojiIcono(),
                cmd.precioVentaEstandar(), cmd.idCategoria());
        return ProductoResponse.from(repositoryPort.save(producto));
    }
}
