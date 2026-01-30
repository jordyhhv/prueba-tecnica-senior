package com.api.cuentas.api;

import com.api.cuentas.api.dto.MovimientoRequest;
import com.api.cuentas.api.dto.MovimientoResponse;
import com.api.cuentas.domain.Movimiento;
import com.api.cuentas.service.MovimientoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/movimientos")
public class MovimientoController {

  private final MovimientoService service;

  public MovimientoController(MovimientoService service) {
    this.service = service;
  }

  /** F2/F3: endpoint recomendado para registrar el movimiento. */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public MovimientoResponse create(@Valid @RequestBody MovimientoRequest req) {
    Movimiento saved = service.registrarMovimiento(req.fecha(), req.numeroCuenta(), req.tipoMovimiento(), req.valor());
    return toResponse(saved);
  }

  @GetMapping("/{id}")
  public MovimientoResponse get(@PathVariable UUID id) {
    return toResponse(service.get(id));
  }

  @GetMapping
  public List<MovimientoResponse> list() {
    return service.list().stream().map(MovimientoController::toResponse).toList();
  }

  @PutMapping("/{id}")
  public MovimientoResponse update(@PathVariable UUID id, @Valid @RequestBody MovimientoRequest req) {
    Movimiento updated = service.update(id, req.fecha(), req.tipoMovimiento(), req.valor());
    return toResponse(updated);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable UUID id) {
    service.delete(id);
  }

  private static MovimientoResponse toResponse(Movimiento m) {
    return new MovimientoResponse(m.getMovimientoId(), m.getFecha(), m.getTipoMovimiento().name(), m.getValor(), m.getSaldo(), m.getNumeroCuenta());
  }
}
