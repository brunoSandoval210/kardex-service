package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.TallaResponse;
import com.krdx.catalogo.application.dto.CrearTallaCommand;
import com.krdx.catalogo.domain.model.Talla;
import com.krdx.catalogo.domain.port.in.CrearTallaUseCase;
import com.krdx.catalogo.domain.port.out.TallaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CrearTallaService implements CrearTallaUseCase {

    private final TallaRepositoryPort repositoryPort;

    public CrearTallaService(TallaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public TallaResponse crear(CrearTallaCommand cmd) {
        Talla talla = Talla.of(cmd.valor(), cmd.tipo(), cmd.ordenVisual());
        return TallaResponse.from(repositoryPort.save(talla));
    }
}
