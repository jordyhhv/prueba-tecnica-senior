package com.api.cuentas.messaging;

import com.api.cuentas.domain.ClienteRef;
import com.api.cuentas.repository.ClienteRefRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static com.api.cuentas.messaging.RabbitConfig.QUEUE_CLIENTES_EVENTS;

@Component
public class ClienteEventsListener {

  private final ClienteRefRepository repo;

  public ClienteEventsListener(ClienteRefRepository repo) {
    this.repo = repo;
  }

  @RabbitListener(queues = QUEUE_CLIENTES_EVENTS)
  @Transactional
  public void onMessage(ClienteEvent event) {
    if (event == null || event.clienteId() == null) return;

    switch (String.valueOf(event.type()).toUpperCase()) {
      case "CREATED", "UPDATED" -> {
        ClienteRef ref = new ClienteRef(event.clienteId(), event.nombre(), event.identificacion(), event.estado());
        repo.save(ref);
      }
      case "DELETED" -> repo.deleteById(event.clienteId());
      default -> { /* ignore */ }
    }
  }
}
