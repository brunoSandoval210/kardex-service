package com.krdx.inventario.application.service;

import com.krdx.inventario.application.dto.VarianteResponse;
import com.krdx.inventario.domain.exception.ProductoNotFoundException;
import com.krdx.inventario.domain.port.in.ListarVariantePorProductoUseCase;
import com.krdx.inventario.domain.port.out.ObtenerProductoPort;
import com.krdx.inventario.domain.port.out.ObtenerProveedorPort;
import com.krdx.inventario.domain.port.out.VarianteRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ListarVariantePorProductoService implements ListarVariantePorProductoUseCase {

    private final VarianteRepositoryPort varianteRepositoryPort;
    private final ObtenerProductoPort productoPort;
    private final ObtenerProveedorPort proveedorPort;

    public ListarVariantePorProductoService(VarianteRepositoryPort varianteRepositoryPort, ObtenerProductoPort productoPort, ObtenerProveedorPort proveedorPort) {
        this.varianteRepositoryPort = varianteRepositoryPort;
        this.productoPort = productoPort;
        this.proveedorPort = proveedorPort;
    }

    @Override
    public List<VarianteResponse> listar(UUID idProducto) {
        return varianteRepositoryPort.findAllActivasByProducto(idProducto)
                .stream()
                .map(variante -> {
                    ObtenerProductoPort.ProductoInfo producto = productoPort.findById(variante.getIdProducto())
                            .orElseThrow(() -> new ProductoNotFoundException(variante.getIdProducto()));

                    ObtenerProveedorPort.ProveedorInfo proveedor = proveedorPort.findById(variante.getIdProveedor())
                            .orElseThrow(
                                    () -> new com.krdx.inventario.domain.exception.ProveedorNotFoundException(
                                            variante.getIdProveedor()));
                    return VarianteResponse.from(
                            variante, producto.precioVentaEstandar()
                    );
                })
                .collect(java.util.stream.Collectors.toList());
    }
}
