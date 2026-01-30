package com.api.cuentas.api;

import com.api.cuentas.api.dto.CuentaRequest;
import com.api.cuentas.api.dto.CuentaResponse;
import com.api.cuentas.domain.Cuenta;
import com.api.cuentas.service.CuentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class CuentaController {

  private final CuentaService service;

  public CuentaController(CuentaService service) {
    this.service = service;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public CuentaResponse create(@Valid @RequestBody CuentaRequest req) {
    Cuenta saved = service.create(new Cuenta(req.numeroCuenta(), req.tipoCuenta(), req.saldoInicial(), req.estado(), req.clienteId()));
    return toResponse(saved);
  }

  @GetMapping("/{numeroCuenta}")
  public CuentaResponse get(@PathVariable String numeroCuenta) {
    return toResponse(service.get(numeroCuenta));
  }

  @GetMapping
  public List<CuentaResponse> list() {
    return service.list().stream().map(CuentaController::toResponse).toList();
  }

  @PutMapping("/{numeroCuenta}")
  public CuentaResponse update(@PathVariable String numeroCuenta, @Valid @RequestBody CuentaRequest req) {
    Cuenta saved = service.update(numeroCuenta, new Cuenta(req.numeroCuenta(), req.tipoCuenta(), req.saldoInicial(), req.estado(), req.clienteId()));
    return toResponse(saved);
  }

  @DeleteMapping("/{numeroCuenta}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable String numeroCuenta) {
    service.delete(numeroCuenta);
  }

  private static CuentaResponse toResponse(Cuenta c) {
    return new CuentaResponse(c.getNumeroCuenta(), c.getTipoCuenta(), c.getSaldoInicial(), c.getSaldoActual(), c.getEstado(), c.getClienteId());
  }
}
