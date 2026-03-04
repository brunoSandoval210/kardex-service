package com.krdx.inventario.application.service;

import com.krdx.inventario.application.dto.StockResponse;
import com.krdx.inventario.domain.exception.VarianteNotFoundException;
import com.krdx.inventario.domain.model.Variante;
import com.krdx.inventario.domain.port.in.ConsultarStockUseCase;
import com.krdx.inventario.domain.port.out.VarianteRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ConsultarStockService implements ConsultarStockUseCase {

    private final VarianteRepositoryPort varianteRepo;

    public ConsultarStockService(VarianteRepositoryPort varianteRepo) {
        this.varianteRepo = varianteRepo;
    }

    @Override
    public StockResponse consultar(UUID idVariante) {
        Variante v = varianteRepo.findById(idVariante)
                .orElseThrow(() -> new VarianteNotFoundException(idVariante));
        return StockResponse.from(v);
    }
}
