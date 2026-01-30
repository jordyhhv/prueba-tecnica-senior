package com.api.cuentas.api.dto;

import com.api.cuentas.domain.TipoCuenta;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

public record CuentaResponse(
    String numeroCuenta,
    TipoCuenta tipoCuenta,
    BigDecimal saldoInicial,
    BigDecimal saldoActual,
    Boolean estado,
    UUID clienteId
) implements Serializable {}
