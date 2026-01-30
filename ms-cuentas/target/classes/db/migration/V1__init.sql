CREATE TABLE IF NOT EXISTS cliente_ref (
  cliente_id UUID PRIMARY KEY,
  nombre VARCHAR(120) NOT NULL,
  identificacion VARCHAR(40) NOT NULL UNIQUE,
  estado BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS cuentas (
  numero_cuenta VARCHAR(30) PRIMARY KEY,
  tipo_cuenta VARCHAR(20) NOT NULL,
  saldo_inicial NUMERIC(18,2) NOT NULL,
  saldo_actual NUMERIC(18,2) NOT NULL,
  estado BOOLEAN NOT NULL,
  cliente_id UUID NOT NULL,
  version BIGINT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS movimientos (
  movimiento_id UUID PRIMARY KEY,
  fecha DATE NOT NULL,
  tipo_movimiento VARCHAR(20) NOT NULL,
  valor NUMERIC(18,2) NOT NULL,
  saldo NUMERIC(18,2) NOT NULL,
  numero_cuenta VARCHAR(30) NOT NULL REFERENCES cuentas(numero_cuenta)
);

CREATE INDEX IF NOT EXISTS idx_mov_numero_fecha ON movimientos(numero_cuenta, fecha);
CREATE INDEX IF NOT EXISTS idx_cuentas_cliente ON cuentas(cliente_id);
