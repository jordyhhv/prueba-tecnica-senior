package com.api.cuentas.service;

import com.api.cuentas.domain.Cuenta;
import com.api.cuentas.exception.ConflictException;
import com.api.cuentas.exception.NotFoundException;
import com.api.cuentas.repository.ClienteRefRepository;
import com.api.cuentas.repository.CuentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static com.api.cuentas.util.Constants.*;

@Service
public class CuentaService {

  private final CuentaRepository cuentaRepo;
  private final ClienteRefRepository clienteRefRepo;

  public CuentaService(CuentaRepository cuentaRepo, ClienteRefRepository clienteRefRepo) {
    this.cuentaRepo = cuentaRepo;
    this.clienteRefRepo = clienteRefRepo;
  }

  @Transactional
  public Cuenta create(Cuenta cuenta) {
    // Validación: cliente debe existir en el read-model local (async).
    UUID clienteId = cuenta.getClienteId();
    clienteRefRepo.findById(clienteId).orElseThrow(() -> new NotFoundException(CUSTOMER_NOT_FOUND + clienteId + ")"));
    if (cuentaRepo.existsById(cuenta.getNumeroCuenta())) {
      throw new ConflictException(ACCOUNT_EXISTING + cuenta.getNumeroCuenta());
    }
    return cuentaRepo.save(cuenta);
  }

  public Cuenta get(String numeroCuenta) {
    return cuentaRepo.findById(numeroCuenta).orElseThrow(() -> new NotFoundException(ACCOUNT_NOT_FOUND + numeroCuenta));
  }

  public List<Cuenta> list() {
    return cuentaRepo.findAll();
  }

  @Transactional
  public Cuenta update(String numeroCuenta, Cuenta changes) {
    Cuenta current = get(numeroCuenta);
    current.setTipoCuenta(changes.getTipoCuenta());
    current.setEstado(changes.getEstado());
    // saldoInicial no se altera en update (banca real).
    return cuentaRepo.save(current);
  }

  @Transactional
  public void delete(String numeroCuenta) {
    Cuenta current = get(numeroCuenta);
    cuentaRepo.delete(current);
  }

  public List<Cuenta> listByCliente(UUID clienteId) {
    return cuentaRepo.findByClienteId(clienteId);
  }
}
