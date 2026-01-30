package com.api.cuentas.api;

import com.api.cuentas.api.dto.ReporteItem;
import com.api.cuentas.service.ReporteService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/reportes")
public class ReporteController {

  private final ReporteService service;

  public ReporteController(ReporteService service) {
    this.service = service;
  }

  /**
   * F4: /reportes?fecha=rango fechas
   * - Soporta:
   *   a) /reportes?clienteId=...&fechaDesde=YYYY-MM-DD&fechaHasta=YYYY-MM-DD
   *   b) /reportes?clienteId=...&fecha=YYYY-MM-DD,YYYY-MM-DD   (compatibilidad con enunciado)
   */
  @GetMapping
  public List<ReporteItem> estadoCuenta(@RequestParam UUID clienteId,
                                       @RequestParam(required = false) String fecha,
                                       @RequestParam(required = false) String fechaDesde,
                                       @RequestParam(required = false) String fechaHasta) {
    LocalDate desde;
    LocalDate hasta;

    if (fecha != null && !fecha.isBlank()) {
      String[] parts = fecha.split(",");
      if (parts.length != 2) throw new IllegalArgumentException("Parámetro 'fecha' debe ser 'YYYY-MM-DD,YYYY-MM-DD'");
      desde = LocalDate.parse(parts[0].trim());
      hasta = LocalDate.parse(parts[1].trim());
    } else {
      if (fechaDesde == null || fechaHasta == null) throw new IllegalArgumentException("Debe enviar fechaDesde y fechaHasta, o 'fecha'");
      desde = LocalDate.parse(fechaDesde);
      hasta = LocalDate.parse(fechaHasta);
    }

    return service.estadoCuenta(clienteId, desde, hasta);
  }
}
