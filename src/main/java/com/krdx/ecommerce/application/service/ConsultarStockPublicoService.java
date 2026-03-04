package com.krdx.ecommerce.application.service;

import com.krdx.ecommerce.application.dto.StockPublicoResponse;
import com.krdx.ecommerce.domain.port.in.ConsultarStockPublicoUseCase;
import com.krdx.ecommerce.domain.port.out.StockAgregadoRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ConsultarStockPublicoService implements ConsultarStockPublicoUseCase {

    private final StockAgregadoRepositoryPort stockRepo;

    public ConsultarStockPublicoService(StockAgregadoRepositoryPort stockRepo) {
        this.stockRepo = stockRepo;
    }

    @Override
    public List<StockPublicoResponse> consultar(UUID idProducto) {
        return stockRepo.findStockPublicoPorProducto(idProducto).stream()
                .map(p -> new StockPublicoResponse(
                        p.idProducto(), p.idColor(), p.idTalla(),
                        p.stockTotal(), p.precioEfectivo()))
                .toList();
    }
}
