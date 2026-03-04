package com.krdx.inventario.domain.port.in;

import com.krdx.inventario.application.dto.VarianteResponse;

import java.util.List;

public interface ListarVariantesConPocoStockUseCase {
    List<VarianteResponse> listar();

}
