package com.krdx.catalogo.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.application.dto.TallaResponse;
import com.krdx.catalogo.domain.port.in.ListarTallasActivasUseCase;
import com.krdx.catalogo.domain.port.out.TallaRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarTallasActivasService implements ListarTallasActivasUseCase {

    private final TallaRepositoryPort repositoryPort;

    public ListarTallasActivasService(TallaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<TallaResponse> listar() {
        return repositoryPort.findAllActivas().stream()
                .map(TallaResponse::from)
                .toList();
    }
}
