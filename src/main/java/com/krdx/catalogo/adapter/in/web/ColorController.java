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

import com.krdx.catalogo.application.dto.ActualizarColorCommand;
import com.krdx.catalogo.application.dto.ColorResponse;
import com.krdx.catalogo.application.dto.CrearColorCommand;
import com.krdx.catalogo.domain.port.in.ActualizarColorUseCase;
import com.krdx.catalogo.domain.port.in.CrearColorUseCase;
import com.krdx.catalogo.domain.port.in.DesactivarColorUseCase;
import com.krdx.catalogo.domain.port.in.ListarColoresActivosUseCase;
import com.krdx.catalogo.domain.port.in.ListarColoresUseCase;
import com.krdx.shared.web.response.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/colores")
public class ColorController {

    private final CrearColorUseCase crearUseCase;
    private final ActualizarColorUseCase actualizarUseCase;
    private final DesactivarColorUseCase desactivarUseCase;
    private final ListarColoresUseCase listarUseCase;
    private final ListarColoresActivosUseCase listarActivosUseCase;

    public ColorController(CrearColorUseCase crearUseCase, ActualizarColorUseCase actualizarUseCase,
            DesactivarColorUseCase desactivarUseCase, ListarColoresUseCase listarUseCase,
            ListarColoresActivosUseCase listarActivosUseCase) {
        this.crearUseCase = crearUseCase;
        this.actualizarUseCase = actualizarUseCase;
        this.desactivarUseCase = desactivarUseCase;
        this.listarUseCase = listarUseCase;
        this.listarActivosUseCase = listarActivosUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ColorResponse>> crear(@Valid @RequestBody CrearColorCommand cmd,
            HttpServletRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(crearUseCase.crear(cmd), "Color creado exitosamente", req.getRequestURI(),
                        201));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<com.krdx.shared.dto.PageResponse<ColorResponse>>> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            @RequestParam(defaultValue = "") String nombre,
            @RequestParam(required = false) Boolean activo,
            HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(listarUseCase.listar(page, size, sort, dir, nombre, activo), "Colores obtenidos", req.getRequestURI(), 200));
    }

    @GetMapping("/activos")
    public ResponseEntity<ApiResponse<List<ColorResponse>>> listarActivos(HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(listarActivosUseCase.listar(), "Colores activos obtenidos", req.getRequestURI(), 200));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ColorResponse>> actualizar(@PathVariable UUID id,
            @RequestBody ActualizarColorCommand cmd, HttpServletRequest req) {
        return ResponseEntity.ok(ApiResponse.success(actualizarUseCase.actualizar(id, cmd), "Color actualizado",
                req.getRequestURI(), 200));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Void>> actualizarStatus(@PathVariable UUID id, HttpServletRequest req) {
        desactivarUseCase.desactivar(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Color actualizado", req.getRequestURI(), 200));
    }
}
