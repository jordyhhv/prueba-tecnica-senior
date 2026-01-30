package com.api.cuentas.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

public record MovimientoRequest(
    @NotNull LocalDate fecha,
    @NotBlank String tipoMovimiento,  // DEPOSITO | RETIRO
    @NotNull BigDecimal valor,
    @NotBlank String numeroCuenta
)implements Serializable {}
