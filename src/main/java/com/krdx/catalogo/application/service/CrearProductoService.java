package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.CrearProductoCommand;
import com.krdx.catalogo.application.dto.ProductoResponse;
import com.krdx.catalogo.domain.model.Producto;
import com.krdx.catalogo.domain.port.in.CrearProductoUseCase;
import com.krdx.catalogo.domain.port.out.ProductoRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CrearProductoService implements CrearProductoUseCase {

    private final ProductoRepositoryPort repositoryPort;

    public CrearProductoService(ProductoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public ProductoResponse crear(CrearProductoCommand cmd) {
        Producto producto = Producto.of(
                cmd.idCategoria(), cmd.nombre(), cmd.descripcion(),
                cmd.emojiIcono(), cmd.precioVentaEstandar());
        return ProductoResponse.from(repositoryPort.save(producto));
    }
}
