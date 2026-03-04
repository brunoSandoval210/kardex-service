package com.krdx.catalogo.application.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.application.dto.TallaResponse;
import com.krdx.catalogo.domain.model.Talla;
import com.krdx.catalogo.domain.model.TipoTalla;
import com.krdx.catalogo.domain.port.in.ListarTallasUseCase;
import com.krdx.catalogo.domain.port.out.TallaRepositoryPort;
import com.krdx.shared.dto.PageResponse;

@Service
@Transactional(readOnly = true)
public class ListarTallasService implements ListarTallasUseCase {

    private final TallaRepositoryPort repositoryPort;

    public ListarTallasService(TallaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public PageResponse<TallaResponse> listar(int page, int size, String sort, String dir, String tipo, Boolean activo) {
        if (size > 100) size = 100;
        if (page < 0) page = 0;
        
        Direction direction = dir != null && dir.equalsIgnoreCase("desc") ? 
            Direction.DESC : Direction.ASC;
            
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort != null ? sort : "id"));
        
        Page<Talla> pageResult = repositoryPort.findAll(pageable, tipo != null ? TipoTalla.valueOf(tipo) : null, activo);
        Page<TallaResponse> responsePage = pageResult.map(TallaResponse::from);
        
        return PageResponse.from(responsePage);
    }
}
