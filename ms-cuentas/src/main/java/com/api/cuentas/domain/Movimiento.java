package com.api.cuentas.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "movimientos")
public class Movimiento {

  @Id
  @Column(name = "movimiento_id", nullable = false, updatable = false)
  private UUID movimientoId;

  @Column(nullable = false)
  private LocalDate fecha;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_movimiento", nullable = false, length = 20)
  private TipoMovimiento tipoMovimiento;

  /** Valor firmado: positivo o negativo (según enunciado). */
  @Column(nullable = false, precision = 18, scale = 2)
  private BigDecimal valor;

  /** Saldo resultante después de aplicar el movimiento. */
  @Column(nullable = false, precision = 18, scale = 2)
  private BigDecimal saldo;

  @Column(name = "numero_cuenta", nullable = false, length = 30)
  private String numeroCuenta;

  protected Movimiento() {
    this.movimientoId = UUID.randomUUID();
  }

  public Movimiento(UUID movimientoId, LocalDate fecha, TipoMovimiento tipoMovimiento, BigDecimal valor, BigDecimal saldo, String numeroCuenta) {
    this.movimientoId = (movimientoId == null) ? UUID.randomUUID() : movimientoId;
    this.fecha = fecha;
    this.tipoMovimiento = tipoMovimiento;
    this.valor = valor;
    this.saldo = saldo;
    this.numeroCuenta = numeroCuenta;
  }

  public UUID getMovimientoId() { return movimientoId; }
  public void setMovimientoId(UUID movimientoId) { this.movimientoId = movimientoId; }

  public LocalDate getFecha() { return fecha; }
  public void setFecha(LocalDate fecha) { this.fecha = fecha; }

  public TipoMovimiento getTipoMovimiento() { return tipoMovimiento; }
  public void setTipoMovimiento(TipoMovimiento tipoMovimiento) { this.tipoMovimiento = tipoMovimiento; }

  public BigDecimal getValor() { return valor; }
  public void setValor(BigDecimal valor) { this.valor = valor; }

  public BigDecimal getSaldo() { return saldo; }
  public void setSaldo(BigDecimal saldo) { this.saldo = saldo; }

  public String getNumeroCuenta() { return numeroCuenta; }
  public void setNumeroCuenta(String numeroCuenta) { this.numeroCuenta = numeroCuenta; }
}
