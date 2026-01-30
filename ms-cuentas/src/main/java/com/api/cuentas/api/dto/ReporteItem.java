package com.api.cuentas.api.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ReporteItem(
    LocalDate fecha,
    String cliente,
    String numeroCuenta,
    String tipo,
    BigDecimal saldoInicial,
    Boolean estado,
    BigDecimal movimiento,
    BigDecimal saldoDisponible
)implements Serializable {}
