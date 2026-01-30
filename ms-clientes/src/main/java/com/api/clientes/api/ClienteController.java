package com.api.clientes.api;

import com.api.clientes.api.dto.ClienteRequest;
import com.api.clientes.api.dto.ClienteResponse;
import com.api.clientes.domain.Cliente;
import com.api.clientes.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

  private final ClienteService service;

  public ClienteController(ClienteService service) {
    this.service = service;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ClienteResponse create(@Valid @RequestBody ClienteRequest req) {
    Cliente saved = service.create(toEntity(req));
    return toResponse(saved);
  }

  @GetMapping("/{id}")
  public ClienteResponse get(@PathVariable UUID id) {
    return toResponse(service.get(id));
  }

  @GetMapping
  public List<ClienteResponse> list() {
    return service.list().stream().map(ClienteController::toResponse).toList();
  }

  @PutMapping("/{id}")
  public ClienteResponse update(@PathVariable UUID id, @Valid @RequestBody ClienteRequest req) {
    Cliente updated = service.update(id, toEntity(req));
    return toResponse(updated);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable UUID id) {
    service.delete(id);
  }

  private static Cliente toEntity(ClienteRequest r) {
    return new Cliente(
        null,
        r.nombre(),
        r.genero(),
        r.edad(),
        r.identificacion(),
        r.direccion(),
        r.telefono(),
        r.contrasena(),
        r.estado()
    );
  }

  private static ClienteResponse toResponse(Cliente c) {
    return new ClienteResponse(
        c.getClienteId(),
        c.getNombre(),
        c.getGenero(),
        c.getEdad(),
        c.getIdentificacion(),
        c.getDireccion(),
        c.getTelefono(),
        c.getEstado()
    );
  }
}
