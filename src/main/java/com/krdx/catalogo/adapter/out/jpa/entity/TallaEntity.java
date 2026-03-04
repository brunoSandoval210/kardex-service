package com.krdx.catalogo.adapter.out.jpa.entity;

import com.krdx.catalogo.domain.model.TipoTalla;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "tallas")
@Getter
@Setter
@NoArgsConstructor
public class TallaEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoTalla tipo;

    @Column(name = "orden_visual", nullable = false)
    private int ordenVisual;

    @Column(nullable = false)
    private boolean activo = true;
}
