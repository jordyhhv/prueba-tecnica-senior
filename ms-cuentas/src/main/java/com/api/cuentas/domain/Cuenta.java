package com.api.cuentas.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "cuentas")
public class Cuenta {

  @Id
  @Column(name = "numero_cuenta", nullable = false, updatable = false, length = 30)
  private String numeroCuenta;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_cuenta", nullable = false, length = 20)
  private TipoCuenta tipoCuenta;

  @Column(name = "saldo_inicial", nullable = false, precision = 18, scale = 2)
  private BigDecimal saldoInicial;

  @Column(name = "saldo_actual", nullable = false, precision = 18, scale = 2)
  private BigDecimal saldoActual;

  @NotNull
  @Column(nullable = false)
  private Boolean estado;

  @Column(name = "cliente_id", nullable = false)
  private UUID clienteId;

  @Version
  private long version;

  protected Cuenta() {}

  public Cuenta(String numeroCuenta, TipoCuenta tipoCuenta, BigDecimal saldoInicial, Boolean estado, UUID clienteId) {
    this.numeroCuenta = numeroCuenta;
    this.tipoCuenta = tipoCuenta;
    this.saldoInicial = saldoInicial;
    this.saldoActual = saldoInicial;
    this.estado = estado;
    this.clienteId = clienteId;
  }

  public String getNumeroCuenta() { return numeroCuenta; }
  public void setNumeroCuenta(String numeroCuenta) { this.numeroCuenta = numeroCuenta; }

  public TipoCuenta getTipoCuenta() { return tipoCuenta; }
  public void setTipoCuenta(TipoCuenta tipoCuenta) { this.tipoCuenta = tipoCuenta; }

  public BigDecimal getSaldoInicial() { return saldoInicial; }
  public void setSaldoInicial(BigDecimal saldoInicial) { this.saldoInicial = saldoInicial; }

  public BigDecimal getSaldoActual() { return saldoActual; }
  public void setSaldoActual(BigDecimal saldoActual) { this.saldoActual = saldoActual; }

  public Boolean getEstado() { return estado; }
  public void setEstado(Boolean estado) { this.estado = estado; }

  public UUID getClienteId() { return clienteId; }
  public void setClienteId(UUID clienteId) { this.clienteId = clienteId; }
}
