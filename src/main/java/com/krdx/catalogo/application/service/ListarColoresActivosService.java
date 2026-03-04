package com.krdx.catalogo.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.application.dto.ColorResponse;
import com.krdx.catalogo.domain.port.in.ListarColoresActivosUseCase;
import com.krdx.catalogo.domain.port.out.ColorRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarColoresActivosService implements ListarColoresActivosUseCase {

    private final ColorRepositoryPort repositoryPort;

    public ListarColoresActivosService(ColorRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<ColorResponse> listar() {
        return repositoryPort.findAllActivos().stream()
                .map(ColorResponse::from)
                .toList();
    }
}
