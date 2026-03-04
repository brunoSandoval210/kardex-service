package com.krdx.ecommerce.adapter.in.web;

import com.krdx.ecommerce.application.dto.StockPublicoResponse;
import com.krdx.ecommerce.domain.port.in.ConsultarStockPublicoUseCase;
import com.krdx.shared.web.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/publico")
public class PublicoController {

    private final ConsultarStockPublicoUseCase consultarStockPublicoUseCase;

    public PublicoController(ConsultarStockPublicoUseCase consultarStockPublicoUseCase) {
        this.consultarStockPublicoUseCase = consultarStockPublicoUseCase;
    }

    @GetMapping("/productos/{id}/stock")
    public ResponseEntity<ApiResponse<List<StockPublicoResponse>>> consultarStock(@PathVariable UUID id,
            HttpServletRequest req) {
        return ResponseEntity.ok(ApiResponse.success(
                consultarStockPublicoUseCase.consultar(id),
                "Stock público consultado", req.getRequestURI(), 200));
    }
}
