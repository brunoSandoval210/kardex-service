package com.krdx.catalogo.adapter.in.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.krdx.catalogo.application.dto.ActualizarTallaCommand;
import com.krdx.catalogo.application.dto.CrearTallaCommand;
import com.krdx.catalogo.application.dto.TallaResponse;
import com.krdx.catalogo.domain.port.in.ActualizarTallaUseCase;
import com.krdx.catalogo.domain.port.in.CrearTallaUseCase;
import com.krdx.catalogo.domain.port.in.DesactivarTallaUseCase;
import com.krdx.catalogo.domain.port.in.ListarTallasActivasUseCase;
import com.krdx.catalogo.domain.port.in.ListarTallasUseCase;
import com.krdx.shared.web.response.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/tallas")
public class TallaController {

    private final CrearTallaUseCase crearUseCase;
    private final ActualizarTallaUseCase actualizarUseCase;
    private final DesactivarTallaUseCase desactivarUseCase;
    private final ListarTallasUseCase listarUseCase;
    private final ListarTallasActivasUseCase listarActivasUseCase;

    public TallaController(CrearTallaUseCase crearUseCase, ActualizarTallaUseCase actualizarUseCase,
            DesactivarTallaUseCase desactivarUseCase, ListarTallasUseCase listarUseCase,
            ListarTallasActivasUseCase listarActivasUseCase) {
        this.crearUseCase = crearUseCase;
        this.actualizarUseCase = actualizarUseCase;
        this.desactivarUseCase = desactivarUseCase;
        this.listarUseCase = listarUseCase;
        this.listarActivasUseCase = listarActivasUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TallaResponse>> crear(@Valid @RequestBody CrearTallaCommand cmd,
            HttpServletRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(crearUseCase.crear(cmd), "Talla creada exitosamente", req.getRequestURI(),
                        201));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<com.krdx.shared.dto.PageResponse<TallaResponse>>> listar(
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) Boolean activo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(listarUseCase.listar(page, size, sort, dir, tipo, activo), "Tallas obtenidas", req.getRequestURI(), 200));
    }

    @GetMapping("/activas")
    public ResponseEntity<ApiResponse<List<TallaResponse>>> listarActivas(HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(listarActivasUseCase.listar(), "Tallas activas obtenidas", req.getRequestURI(), 200));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TallaResponse>> actualizar(@PathVariable UUID id,
            @RequestBody ActualizarTallaCommand cmd, HttpServletRequest req) {
        return ResponseEntity.ok(ApiResponse.success(actualizarUseCase.actualizar(id, cmd), "Talla actualizada",
                req.getRequestURI(), 200));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Void>> actualizarStatus(@PathVariable UUID id, HttpServletRequest req) {
        desactivarUseCase.desactivar(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Talla actualizada", req.getRequestURI(), 200));
    }
}
