-- V1__init_schema.sql
-- KRDX Sistema de Inventario — Esquema inicial
-- Todos los IDs son UUID. Sin FK entre módulos distintos.

-- ─── Módulo: catalogo ─────────────────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS categorias (
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    nombre      VARCHAR(200) NOT NULL,
    descripcion TEXT,
    activo      BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS colores (
    id       UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    nombre   VARCHAR(100) NOT NULL,
    hex_code VARCHAR(7) NOT NULL,
    activo   BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS tallas (
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    valor        VARCHAR(20) NOT NULL,
    tipo         VARCHAR(20) NOT NULL,
    orden_visual INTEGER NOT NULL,
    activo       BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS productos (
    id                     UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    id_categoria           UUID NOT NULL,        -- ref por ID, sin FK inter-módulo
    nombre                 VARCHAR(200) NOT NULL,
    descripcion            TEXT,
    emoji_icono            VARCHAR(10),
    precio_venta_estandar  NUMERIC(12, 2) NOT NULL,
    activo                 BOOLEAN NOT NULL DEFAULT TRUE
);

-- ─── Módulo: proveedores ──────────────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS proveedores (
    id               UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    razon_social     VARCHAR(300) NOT NULL,
    ruc_nif          VARCHAR(50) NOT NULL,
    contacto_nombre  VARCHAR(200),
    email            VARCHAR(200),
    telefono         VARCHAR(50),
    activo           BOOLEAN NOT NULL DEFAULT TRUE
);

-- ─── Módulo: inventario ───────────────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS variantes (
    id                      UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    sku                     VARCHAR(100) UNIQUE NOT NULL,
    id_producto             UUID NOT NULL,        -- ref por ID, sin FK inter-módulo
    id_color               UUID NOT NULL,        -- ref por ID, sin FK inter-módulo
    id_talla               UUID NOT NULL,        -- ref por ID, sin FK inter-módulo
    id_proveedor           UUID NOT NULL,        -- ref por ID, sin FK inter-módulo
    costo_cpp              NUMERIC(12, 4) DEFAULT 0,
    precio_venta_especifico NUMERIC(12, 2),
    stock_disponible       INTEGER NOT NULL DEFAULT 0,
    stock_cuarentena       INTEGER NOT NULL DEFAULT 0,
    stock_reservado        INTEGER NOT NULL DEFAULT 0,
    stock_minimo           INTEGER NOT NULL DEFAULT 0,
    activo                 BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS movimientos (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    id_variante     UUID NOT NULL REFERENCES variantes(id),  -- única FK legítima: mismo módulo
    fecha_hora      TIMESTAMP NOT NULL DEFAULT NOW(),
    tipo            VARCHAR(20) NOT NULL,
    cantidad        INTEGER NOT NULL,
    costo_unitario  NUMERIC(12, 4),
    cpp_resultante  NUMERIC(12, 4),
    estado_origen   VARCHAR(20),
    estado_destino  VARCHAR(20),
    motivo          TEXT
);

-- ─── Índices ──────────────────────────────────────────────────────────────────

CREATE INDEX IF NOT EXISTS idx_variantes_producto ON variantes(id_producto);
CREATE INDEX IF NOT EXISTS idx_variantes_sku ON variantes(sku);
CREATE INDEX IF NOT EXISTS idx_variantes_activo ON variantes(activo);
CREATE INDEX IF NOT EXISTS idx_movimientos_variante ON movimientos(id_variante);
CREATE INDEX IF NOT EXISTS idx_movimientos_fecha ON movimientos(fecha_hora);
CREATE INDEX IF NOT EXISTS idx_productos_categoria ON productos(id_categoria);
CREATE INDEX IF NOT EXISTS idx_productos_activo ON productos(activo);
CREATE INDEX IF NOT EXISTS idx_productos_nombre ON productos(nombre);
CREATE INDEX IF NOT EXISTS idx_productos_id_categoria ON productos(id_categoria);
CREATE INDEX IF NOT EXISTS idx_variantes_id_producto ON variantes(id_producto);
CREATE INDEX IF NOT EXISTS idx_movimientos_id_variante_fecha ON movimientos(id_variante, fecha_hora DESC);
CREATE INDEX IF NOT EXISTS idx_tallas_tipo ON tallas(tipo);
