package com.krdx.inventario.domain.port.out;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.krdx.inventario.domain.model.Movimiento;

public interface MovimientoRepositoryPort {
    Movimiento save(Movimiento movimiento);

    List<Movimiento> findByVarianteId(UUID idVariante);
    
    org.springframework.data.domain.Page<Movimiento> findByVarianteId(UUID idVariante, org.springframework.data.domain.Pageable pageable, String tipo, LocalDate fechaInicio, LocalDate fechaFin);
}
