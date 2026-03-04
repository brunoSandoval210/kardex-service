package com.krdx.inventario.application.service;

import com.krdx.inventario.domain.exception.VarianteNotFoundException;
import com.krdx.inventario.domain.model.Variante;
import com.krdx.inventario.domain.port.in.DesactivarVarianteUseCase;
import com.krdx.inventario.domain.port.out.VarianteRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class DesactivarVarianteService implements DesactivarVarianteUseCase {

    private final VarianteRepositoryPort varianteRepo;

    public DesactivarVarianteService(VarianteRepositoryPort varianteRepo) {
        this.varianteRepo = varianteRepo;
    }

    @Override
    public void desactivar(UUID id) {
        Variante variante = varianteRepo.findById(id)
                .orElseThrow(() -> new VarianteNotFoundException(id));
        variante.desactivar();
        varianteRepo.save(variante);
    }
}
