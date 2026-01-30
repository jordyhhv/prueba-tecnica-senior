package com.api.cuentas.repository;

import com.api.cuentas.domain.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CuentaRepository extends JpaRepository<Cuenta, String> {
  List<Cuenta> findByClienteId(UUID clienteId);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select c from Cuenta c where c.numeroCuenta = :numeroCuenta")
  Optional<Cuenta> findByNumeroCuentaForUpdate(@Param("numeroCuenta") String numeroCuenta);
}
