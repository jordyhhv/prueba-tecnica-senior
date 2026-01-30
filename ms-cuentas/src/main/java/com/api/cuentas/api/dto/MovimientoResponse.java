package com.api.cuentas.api.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record MovimientoResponse(
    UUID movimientoId,
    LocalDate fecha,
    String tipoMovimiento,
    BigDecimal valor,
    BigDecimal saldo,
    String numeroCuenta
) implements Serializable {}
