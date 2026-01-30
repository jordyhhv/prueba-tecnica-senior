package com.api.cuentas.repository;

import com.api.cuentas.domain.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface MovimientoRepository extends JpaRepository<Movimiento, UUID> {
  List<Movimiento> findByNumeroCuentaAndFechaBetweenOrderByFechaAscMovimientoIdAsc(String numeroCuenta, LocalDate desde, LocalDate hasta);
  List<Movimiento> findByNumeroCuentaOrderByFechaAscMovimientoIdAsc(String numeroCuenta);
}
