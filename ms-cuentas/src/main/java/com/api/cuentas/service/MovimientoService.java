package com.api.cuentas.service;

import com.api.cuentas.domain.Cuenta;
import com.api.cuentas.domain.Movimiento;
import com.api.cuentas.domain.TipoCuenta;
import com.api.cuentas.domain.TipoMovimiento;
import com.api.cuentas.exception.CuentaNoDisponibleException;
import com.api.cuentas.exception.NotFoundException;
import com.api.cuentas.exception.SaldoNoDisponibleException;
import com.api.cuentas.repository.CuentaRepository;
import com.api.cuentas.repository.MovimientoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static com.api.cuentas.util.Constants.*;

@Service
public class MovimientoService {

  private final CuentaRepository cuentaRepo;
  private final MovimientoRepository movRepo;


  public MovimientoService(CuentaRepository cuentaRepo, MovimientoRepository movRepo) {
    this.cuentaRepo = cuentaRepo;
    this.movRepo = movRepo;
  }

  /** registrar movimientos, actualizar saldo y validar saldo no disponible. */
  @Transactional
  public Movimiento registrarMovimiento(LocalDate fecha, String numeroCuenta, String tipoMovimiento, BigDecimal valor) {
    Cuenta cuenta = cuentaRepo.findByNumeroCuentaForUpdate(numeroCuenta)
        .orElseThrow(() -> new NotFoundException(ACCOUNT_NOT_FOUND + numeroCuenta));

    BigDecimal saldoActual = cuenta.getSaldoActual();
    BigDecimal nuevoSaldo = saldoActual.add(valor);
    Boolean estado = cuenta.getEstado();

    if (estado.equals(false)){
      throw new CuentaNoDisponibleException(ACCOUNT_NOT_AVAILABLE);
    }
  //CUENTA TIPO AHORRO NO PUEDE TENER SALDO NEGATIVO, SOLO CORRIENTE
    if (tipoMovimiento.equals(WITHDRAW) && cuenta.getTipoCuenta().equals(TipoCuenta.AHORRO) && (saldoActual.compareTo(BigDecimal.ZERO) <= 0)) {
      throw new SaldoNoDisponibleException(BALANCE_NOT_AVAILABLE);
    }

    if (tipoMovimiento.equals(WITHDRAW)){
      nuevoSaldo = saldoActual.subtract(valor);
    }else if (tipoMovimiento.equals(DEPOSIT)) {
      nuevoSaldo = saldoActual.add(valor);
    }

    Movimiento mov = new Movimiento(null, fecha, Enum.valueOf(TipoMovimiento.class, tipoMovimiento), valor, nuevoSaldo, numeroCuenta);
    Movimiento saved = movRepo.save(mov);

    cuenta.setSaldoActual(nuevoSaldo);
    cuentaRepo.save(cuenta);

    return saved;
  }

  public Movimiento get(UUID id) {
    return movRepo.findById(id).orElseThrow(() -> new NotFoundException(TRANSACTION_NOT_FOUND + id));
  }

  public List<Movimiento> list() {
    return movRepo.findAll();
  }

  /** CRUD completo: actualizar movimiento y recalcular saldo de cuenta. */
  @Transactional
  public Movimiento update(UUID movimientoId, LocalDate fecha, String tipoMovimiento, BigDecimal valor) {
    Movimiento current = get(movimientoId);
    current.setFecha(fecha);
    current.setTipoMovimiento(Enum.valueOf(TipoMovimiento.class, tipoMovimiento));
    current.setValor(valor);
    movRepo.save(current);

    recalculateCuentaSaldo(current.getNumeroCuenta());
    return movRepo.findById(movimientoId).orElseThrow();
  }

  @Transactional
  public void delete(UUID movimientoId) {
    Movimiento current = get(movimientoId);
    String numeroCuenta = current.getNumeroCuenta();
    movRepo.delete(current);
    recalculateCuentaSaldo(numeroCuenta);
  }

  public List<Movimiento> listByCuentaAndRango(String numeroCuenta, LocalDate desde, LocalDate hasta) {
    return movRepo.findByNumeroCuentaAndFechaBetweenOrderByFechaAscMovimientoIdAsc(numeroCuenta, desde, hasta);
  }

  /** Recalcula saldoActual y el saldo por movimiento, partiendo de saldoInicial. */
  private void recalculateCuentaSaldo(String numeroCuenta) {
    Cuenta cuenta = cuentaRepo.findByNumeroCuentaForUpdate(numeroCuenta)
        .orElseThrow(() -> new NotFoundException(ACCOUNT_NOT_FOUND + numeroCuenta));

    BigDecimal saldo = cuenta.getSaldoInicial();
    List<Movimiento> movimientos = movRepo.findByNumeroCuentaOrderByFechaAscMovimientoIdAsc(numeroCuenta);

    for (Movimiento m : movimientos) {
      saldo = saldo.add(m.getValor());
      if (saldo.compareTo(BigDecimal.ZERO) < 0) {
        throw new SaldoNoDisponibleException(BALANCE_NOT_AVAILABLE);
      }
      m.setSaldo(saldo);
    }
    movRepo.saveAll(movimientos);

    cuenta.setSaldoActual(saldo);
    cuentaRepo.save(cuenta);
  }
}
