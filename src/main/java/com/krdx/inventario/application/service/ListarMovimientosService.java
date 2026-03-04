package com.krdx.inventario.application.service;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.inventario.application.dto.MovimientoResponse;
import com.krdx.inventario.domain.port.in.ListarMovimientosUseCase;
import com.krdx.inventario.domain.port.out.MovimientoRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarMovimientosService implements ListarMovimientosUseCase {

    private final MovimientoRepositoryPort movimientoRepo;

    public ListarMovimientosService(MovimientoRepositoryPort movimientoRepo) {
        this.movimientoRepo = movimientoRepo;
    }

    @Override
    public com.krdx.shared.dto.PageResponse<MovimientoResponse> listar(UUID idVariante, int page, int size, String tipo, LocalDate fechaInicio, LocalDate fechaFin) {
        if (size > 100) size = 100;
        if (page < 0) page = 0;

        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size, org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "fechaHora"));

        org.springframework.data.domain.Page<com.krdx.inventario.domain.model.Movimiento> pageResult = movimientoRepo.findByVarianteId(idVariante, pageable, tipo, fechaInicio, fechaFin);
        org.springframework.data.domain.Page<MovimientoResponse> responsePage = pageResult.map(MovimientoResponse::from);

        return com.krdx.shared.dto.PageResponse.from(responsePage);
    }
}
