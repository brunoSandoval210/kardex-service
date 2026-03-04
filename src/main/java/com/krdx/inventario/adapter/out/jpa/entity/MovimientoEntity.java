package com.krdx.inventario.adapter.out.jpa.entity;

import com.krdx.inventario.domain.model.EstadoStock;
import com.krdx.inventario.domain.model.TipoMovimiento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "movimientos")
@Getter
@Setter
@NoArgsConstructor
public class MovimientoEntity {

    @Id
    private UUID id;

    @Column(name = "id_variante", nullable = false)
    private UUID idVariante;

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoMovimiento tipo;

    @Column(nullable = false)
    private int cantidad;

    @Column(name = "costo_unitario", precision = 12, scale = 4)
    private BigDecimal costoUnitario;

    @Column(name = "cpp_resultante", precision = 12, scale = 4)
    private BigDecimal cppResultante;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_origen")
    private EstadoStock estadoOrigen;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_destino")
    private EstadoStock estadoDestino;

    @Column(columnDefinition = "TEXT")
    private String motivo;
}
