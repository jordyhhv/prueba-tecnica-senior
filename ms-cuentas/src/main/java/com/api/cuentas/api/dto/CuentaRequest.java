package com.api.cuentas.api.dto;

import com.api.cuentas.domain.TipoCuenta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

public record CuentaRequest(
    @NotBlank String numeroCuenta,
    @NotNull TipoCuenta tipoCuenta,
    @NotNull BigDecimal saldoInicial,
    @NotNull Boolean estado,
    @NotNull UUID clienteId
) implements Serializable {}
