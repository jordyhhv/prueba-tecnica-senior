package com.api.clientes.service;

import com.api.clientes.domain.Cliente;
import com.api.clientes.exception.ConflictException;
import com.api.clientes.exception.NotFoundException;
import com.api.clientes.messaging.ClienteEventPublisher;
import com.api.clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static com.api.clientes.util.Constants.CUSTOMER_EXISTING;
import static com.api.clientes.util.Constants.CUSTOMER_NOT_FOUND;

@Service
public class ClienteService {

  private final ClienteRepository repo;
  private final ClienteEventPublisher publisher;

  public ClienteService(ClienteRepository repo, ClienteEventPublisher publisher) {
    this.repo = repo;
    this.publisher = publisher;
  }

  @Transactional
  public Cliente create(Cliente cliente) {
    cliente.validate();
    repo.findByIdentificacion(cliente.getIdentificacion()).ifPresent(c -> {
      throw new ConflictException(CUSTOMER_EXISTING + cliente.getIdentificacion());
    });
    Cliente saved = repo.save(cliente);
    publisher.publishCreated(saved);
    return saved;
  }

  public Cliente get(UUID id) {
    return repo.findById(id).orElseThrow(() -> new NotFoundException(CUSTOMER_NOT_FOUND + id));
  }

  public List<Cliente> list() {
    return repo.findAll();
  }

  @Transactional
  public Cliente update(UUID id, Cliente changes) {
    Cliente current = get(id);
    // Solo actualiza campos editables. (clienteId no cambia)
    current.setNombre(changes.getNombre());
    current.setGenero(changes.getGenero());
    current.setEdad(changes.getEdad());
    current.setIdentificacion(changes.getIdentificacion());
    current.setDireccion(changes.getDireccion());
    current.setTelefono(changes.getTelefono());
    current.setContrasena(changes.getContrasena());
    current.setEstado(changes.getEstado());
    current.validate();

    Cliente saved = repo.save(current);
    publisher.publishUpdated(saved);
    return saved;
  }

  @Transactional
  public void delete(UUID id) {
    Cliente current = get(id);
    repo.delete(current);
    publisher.publishDeleted(current);
  }
}
