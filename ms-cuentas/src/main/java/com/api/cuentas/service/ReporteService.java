package com.api.cuentas.service;

import com.api.cuentas.api.dto.ReporteItem;
import com.api.cuentas.domain.ClienteRef;
import com.api.cuentas.domain.Cuenta;
import com.api.cuentas.domain.Movimiento;
import com.api.cuentas.exception.NotFoundException;
import com.api.cuentas.repository.ClienteRefRepository;
import com.api.cuentas.repository.CuentaRepository;
import com.api.cuentas.repository.MovimientoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ReporteService {

  private final ClienteRefRepository clienteRepo;
  private final CuentaRepository cuentaRepo;
  private final MovimientoRepository movRepo;

  public ReporteService(ClienteRefRepository clienteRepo, CuentaRepository cuentaRepo, MovimientoRepository movRepo) {
    this.clienteRepo = clienteRepo;
    this.cuentaRepo = cuentaRepo;
    this.movRepo = movRepo;
  }

  public List<ReporteItem> estadoCuenta(UUID clienteId, LocalDate desde, LocalDate hasta) {
    ClienteRef cliente = clienteRepo.findById(clienteId).orElseThrow(() -> new NotFoundException("Cliente no existe en ms-cuentas (clienteId=" + clienteId + ")"));
    List<Cuenta> cuentas = cuentaRepo.findByClienteId(clienteId);

    List<ReporteItem> items = new ArrayList<>();
    for (Cuenta c : cuentas) {
      List<Movimiento> movs = movRepo.findByNumeroCuentaAndFechaBetweenOrderByFechaAscMovimientoIdAsc(c.getNumeroCuenta(), desde, hasta);
      for (Movimiento m : movs) {
        items.add(new ReporteItem(
            m.getFecha(),
            cliente.getNombre(),
            c.getNumeroCuenta(),
            c.getTipoCuenta().name(),
            c.getSaldoInicial(),
            c.getEstado(),
            m.getValor(),
            m.getSaldo()
        ));
      }
      // si no hay movimientos, igual devolvemos una línea de resumen de cuenta
      if (movs.isEmpty()) {
        items.add(new ReporteItem(
            desde,
            cliente.getNombre(),
            c.getNumeroCuenta(),
            c.getTipoCuenta().name(),
            c.getSaldoInicial(),
            c.getEstado(),
            null,
            c.getSaldoActual()
        ));
      }
    }
    return items;
  }
}
