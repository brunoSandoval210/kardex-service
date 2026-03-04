package com.krdx.inventario.adapter.in.web;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.krdx.inventario.application.dto.ActualizarVarianteCommand;
import com.krdx.inventario.application.dto.CrearVarianteCommand;
import com.krdx.inventario.application.dto.MovimientoResponse;
import com.krdx.inventario.application.dto.RegistrarMovimientoCommand;
import com.krdx.inventario.application.dto.StockResponse;
import com.krdx.inventario.application.dto.VarianteFiltros;
import com.krdx.inventario.application.dto.VarianteResponse;
import com.krdx.inventario.domain.port.in.ActualizarVarianteUseCase;
import com.krdx.inventario.domain.port.in.ConsultarStockUseCase;
import com.krdx.inventario.domain.port.in.CrearVarianteUseCase;
import com.krdx.inventario.domain.port.in.DesactivarVarianteUseCase;
import com.krdx.inventario.domain.port.in.ListarMovimientosUseCase;
import com.krdx.inventario.domain.port.in.ListarVariantePorProductoUseCase;
import com.krdx.inventario.domain.port.in.ListarVariantesConPocoStockUseCase;
import com.krdx.inventario.domain.port.in.ListarVariantesUseCase;
import com.krdx.inventario.domain.port.in.RegistrarMovimientoUseCase;
import com.krdx.shared.web.response.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/variantes")
public class VarianteController {

        private final CrearVarianteUseCase crearUseCase;
        private final ConsultarStockUseCase consultarStockUseCase;
        private final RegistrarMovimientoUseCase registrarMovimientoUseCase;
        private final ListarMovimientosUseCase listarMovimientosUseCase;
        private final ActualizarVarianteUseCase actualizarUseCase;
        private final DesactivarVarianteUseCase desactivarUseCase;
        private final ListarVariantePorProductoUseCase listarPorProductoUseCase;
        private final ListarVariantesConPocoStockUseCase listarPorPocoStockUseCase;
        private final ListarVariantesUseCase listarUseCase;

        public VarianteController(CrearVarianteUseCase crearUseCase,
                        ConsultarStockUseCase consultarStockUseCase,
                        RegistrarMovimientoUseCase registrarMovimientoUseCase,
                        ListarMovimientosUseCase listarMovimientosUseCase,
                        ActualizarVarianteUseCase actualizarUseCase,
                        DesactivarVarianteUseCase desactivarUseCase,
                        ListarVariantePorProductoUseCase listarPorProductoUseCase,
                        ListarVariantesConPocoStockUseCase listarPorPocoStockUseCase,
                        ListarVariantesUseCase listarUseCase) {
                this.crearUseCase = crearUseCase;
                this.consultarStockUseCase = consultarStockUseCase;
                this.registrarMovimientoUseCase = registrarMovimientoUseCase;
                this.listarMovimientosUseCase = listarMovimientosUseCase;
                this.actualizarUseCase = actualizarUseCase;
                this.desactivarUseCase = desactivarUseCase;
                this.listarPorProductoUseCase = listarPorProductoUseCase;
                this.listarPorPocoStockUseCase = listarPorPocoStockUseCase;
                this.listarUseCase = listarUseCase;
        }

        @GetMapping
        public ResponseEntity<ApiResponse<com.krdx.shared.dto.PageResponse<VarianteResponse>>> listarVariantes(
                @RequestParam UUID idProducto,
                @RequestParam(required = false) UUID idColor,
                @RequestParam(required = false) UUID idTalla,
                @RequestParam(required = false) UUID idProveedor,
                @RequestParam(required = false) Boolean activo,
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "20") int size,
                HttpServletRequest req) {

                VarianteFiltros filtros = new VarianteFiltros(idProducto, idColor, idTalla, idProveedor, activo);

                return ResponseEntity.ok(
                        ApiResponse.success(listarUseCase.listar(filtros, page, size), "Variantes filtradas obtenidas",
                                req.getRequestURI(), 200));
        }

        @PostMapping
        public ResponseEntity<ApiResponse<VarianteResponse>> crear(@Valid @RequestBody CrearVarianteCommand cmd,
                        HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(ApiResponse.success(crearUseCase.crear(cmd), "Variante creada exitosamente",
                                                req.getRequestURI(),
                                                201));
        }

        @GetMapping("/{id}")
        public ResponseEntity<ApiResponse<StockResponse>> consultarStock(@PathVariable UUID id,
                        HttpServletRequest req) {
                return ResponseEntity.ok(
                                ApiResponse.success(consultarStockUseCase.consultar(id), "Stock consultado",
                                                req.getRequestURI(), 200));
        }

        @GetMapping("/poco-stock")
        public ResponseEntity<ApiResponse<List<VarianteResponse>>> listarVariantesConMinimoStock(HttpServletRequest req) {
            return ResponseEntity.ok(
                    ApiResponse.success(listarPorPocoStockUseCase.listar(), "Variantes con Minimo stock",
                            req.getRequestURI(), 200));
        }

       @GetMapping("/producto/{idProducto}")
       public ResponseEntity<ApiResponse<List<VarianteResponse>>> consultarVariante(@PathVariable UUID idProducto, HttpServletRequest req) {
           return ResponseEntity.ok(
                   ApiResponse.successList(listarPorProductoUseCase.listar(idProducto), "Variantes consultadas",
                           req.getRequestURI(), 200));
       }

        @PutMapping("/{id}")
        public ResponseEntity<ApiResponse<VarianteResponse>> actualizar(@PathVariable UUID id,
                        @RequestBody ActualizarVarianteCommand cmd, HttpServletRequest req) {
                return ResponseEntity
                                .ok(ApiResponse.success(actualizarUseCase.actualizar(id, cmd), "Variante actualizada",
                                                req.getRequestURI(), 200));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<ApiResponse<Void>> desactivar(@PathVariable UUID id, HttpServletRequest req) {
                desactivarUseCase.desactivar(id);
                return ResponseEntity.ok(ApiResponse.success(null, "Variante desactivada", req.getRequestURI(), 200));
        }

        @PostMapping("/{id}/movimientos")
        public ResponseEntity<ApiResponse<MovimientoResponse>> registrarMovimiento(@PathVariable UUID id,
                        @Valid @RequestBody RegistrarMovimientoCommand cmd,
                        HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(ApiResponse.success(registrarMovimientoUseCase.registrar(id, cmd),
                                                "Movimiento registrado",
                                                req.getRequestURI(), 201));
        }

        @GetMapping("/{id}/movimientos")
        public ResponseEntity<ApiResponse<com.krdx.shared.dto.PageResponse<MovimientoResponse>>> listarMovimientos(
                        @PathVariable UUID id,
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "20") int size,
                        @RequestParam (required= false) String tipo,
                        @RequestParam (required= false) @DateTimeFormat(iso = ISO.DATE) LocalDate fechaInicio,
                        @RequestParam (required= false) @DateTimeFormat(iso = ISO.DATE) LocalDate fechaFin,  
                        HttpServletRequest req) {
                return ResponseEntity
                                .ok(ApiResponse.success(listarMovimientosUseCase.listar(id, page, size, tipo, fechaInicio, fechaFin), "Movimientos obtenidos",
                                                req.getRequestURI(), 200));
        }
}
