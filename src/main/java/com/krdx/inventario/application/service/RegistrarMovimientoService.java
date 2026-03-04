package com.krdx.inventario.application.service;

import com.krdx.inventario.application.dto.RegistrarMovimientoCommand;
import com.krdx.inventario.application.dto.MovimientoResponse;
import com.krdx.inventario.domain.exception.VarianteNotFoundException;
import com.krdx.inventario.domain.model.*;
import com.krdx.inventario.domain.port.in.RegistrarMovimientoUseCase;
import com.krdx.inventario.domain.port.out.MovimientoRepositoryPort;
import com.krdx.inventario.domain.port.out.VarianteRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Transactional
public class RegistrarMovimientoService implements RegistrarMovimientoUseCase {

    private final VarianteRepositoryPort varianteRepo;
    private final MovimientoRepositoryPort movimientoRepo;

    public RegistrarMovimientoService(VarianteRepositoryPort varianteRepo,
            MovimientoRepositoryPort movimientoRepo) {
        this.varianteRepo = varianteRepo;
        this.movimientoRepo = movimientoRepo;
    }

    @Override
    public MovimientoResponse registrar(UUID idVariante, RegistrarMovimientoCommand cmd) {
        // 1. Buscar Variante
        Variante variante = varianteRepo.findById(idVariante)
                .orElseThrow(() -> new VarianteNotFoundException(idVariante));

        BigDecimal cppResultante = variante.getCostoCpp();
        EstadoStock estadoOrigen = cmd.estadoOrigen() != null ? cmd.estadoOrigen() : resolverEstadoOrigen(cmd.tipo());
        EstadoStock estadoDestino = cmd.estadoDestino();

        // 2. Si ENTRADA: recalcular CPP ANTES de mutar stock
        if (cmd.tipo() == TipoMovimiento.ENTRADA && cmd.costoUnitario() != null) {
            cppResultante = variante.recalcularCpp(cmd.cantidad(), cmd.costoUnitario());
        }

        // 3. Ejecutar mutación de stock según tipo
        switch (cmd.tipo()) {
            case ENTRADA -> variante.aplicarEntrada(cmd.cantidad(),
                    estadoDestino != null ? estadoDestino : EstadoStock.DISPONIBLE);
            case SALIDA -> variante.aplicarSalida(cmd.cantidad(), estadoOrigen);
            case RESERVA -> variante.aplicarReserva(cmd.cantidad());
            case LIBERAR -> variante.liberarReserva(cmd.cantidad());
            case APROBAR -> variante.aprobarCuarentena(cmd.cantidad());
            case MERMA -> variante.aplicarMerma(cmd.cantidad());
            case AJUSTE -> variante.aplicarAjuste(cmd.cantidad());
        }

        // 4. Persistir Movimiento con cpp_resultante
        Movimiento movimiento = Movimiento.crear(
                idVariante, cmd.tipo(), cmd.cantidad(),
                cmd.costoUnitario(), cppResultante,
                estadoOrigen, estadoDestino, cmd.motivo());
        Movimiento saved = movimientoRepo.save(movimiento);

        // 5. Persistir Variante actualizada
        varianteRepo.save(variante);

        return MovimientoResponse.from(saved);
    }

    private EstadoStock resolverEstadoOrigen(TipoMovimiento tipo) {
        if (tipo == null) return null;
        switch (tipo) {
            case SALIDA:
            case MERMA:
            case AJUSTE:
            case RESERVA:
                return EstadoStock.DISPONIBLE;
            case LIBERAR:
                return EstadoStock.RESERVADO;
            case APROBAR:
                return EstadoStock.CUARENTENA;
            default:
                return null;
        }
    }
}
