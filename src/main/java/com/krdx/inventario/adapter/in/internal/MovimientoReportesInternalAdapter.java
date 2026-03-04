package com.krdx.inventario.adapter.in.internal;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.krdx.inventario.adapter.out.jpa.repository.MovimientoJpaRepository;
import com.krdx.reportes.domain.port.out.MovimientoReportData;
import com.krdx.reportes.domain.port.out.MovimientoReportesPort;

@Component
public class MovimientoReportesInternalAdapter implements MovimientoReportesPort {

    private final MovimientoJpaRepository repository;

    public MovimientoReportesInternalAdapter(MovimientoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<MovimientoReportData> findByMes(YearMonth mes) {
        LocalDateTime start = mes.atDay(1).atStartOfDay();
        LocalDateTime end = mes.atEndOfMonth().atTime(23, 59, 59, 999999999);
        
        return repository.findAllByFechaHoraBetween(start, end).stream()
                .map(e -> new MovimientoReportData(
                        e.getId(), e.getIdVariante(), e.getTipo(),
                        e.getCantidad(), e.getCostoUnitario(),
                        e.getCppResultante(), e.getFechaHora()))
                .collect(Collectors.toList());
    }

    @Override
    public List<MovimientoReportData> findRecientes(int limit) {
        return repository.findRecientesLimitada(limit).stream()
                .map(e -> new MovimientoReportData(
                        e.getId(), e.getIdVariante(), e.getTipo(),
                        e.getCantidad(), e.getCostoUnitario(),
                        e.getCppResultante(), e.getFechaHora()))
                .collect(Collectors.toList());
    }
}
