package com.krdx.inventario.application.service;

import com.krdx.inventario.application.dto.ActualizarVarianteCommand;
import com.krdx.inventario.application.dto.VarianteResponse;
import com.krdx.inventario.domain.exception.VarianteNotFoundException;
import com.krdx.inventario.domain.model.Variante;
import com.krdx.inventario.domain.port.in.ActualizarVarianteUseCase;
import com.krdx.inventario.domain.port.out.ObtenerProductoPort;
import com.krdx.inventario.domain.port.out.VarianteRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Transactional
public class ActualizarVarianteService implements ActualizarVarianteUseCase {

    private final VarianteRepositoryPort varianteRepo;
    private final ObtenerProductoPort productoPort;

    public ActualizarVarianteService(VarianteRepositoryPort varianteRepo, ObtenerProductoPort productoPort) {
        this.varianteRepo = varianteRepo;
        this.productoPort = productoPort;
    }

    @Override
    public VarianteResponse actualizar(UUID id, ActualizarVarianteCommand cmd) {
        Variante variante = varianteRepo.findById(id)
                .orElseThrow(() -> new VarianteNotFoundException(id));
        variante.actualizar(cmd.precioVentaEspecifico(), cmd.stockMinimo());

        BigDecimal precioEstandar = productoPort.findById(variante.getIdProducto())
                .map(ObtenerProductoPort.ProductoInfo::precioVentaEstandar)
                .orElse(BigDecimal.ZERO);

        return VarianteResponse.from(varianteRepo.save(variante), precioEstandar);
    }
}
