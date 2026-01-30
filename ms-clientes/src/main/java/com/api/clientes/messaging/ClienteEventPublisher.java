package com.api.clientes.messaging;

import com.api.clientes.domain.Cliente;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

import static com.api.clientes.messaging.RabbitConfig.*;

@Component
public class ClienteEventPublisher {

  private final RabbitTemplate rabbitTemplate;

  public ClienteEventPublisher(RabbitTemplate rabbitTemplate) {
    this.rabbitTemplate = rabbitTemplate;
  }

  public void publishCreated(Cliente c) {
    publish(ROUTING_CREATED, "CREATED", c);
  }

  public void publishUpdated(Cliente c) {
    publish(ROUTING_UPDATED, "UPDATED", c);
  }

  public void publishDeleted(Cliente c) {
    publish(ROUTING_DELETED, "DELETED", c);
  }

  private void publish(String routingKey, String type, Cliente c) {
    ClienteEvent event = new ClienteEvent(
        type,
        c.getClienteId(),
        c.getNombre(),
        c.getIdentificacion(),
        c.getEstado(),
        Instant.now()
    );
    rabbitTemplate.convertAndSend(EXCHANGE_CLIENTES, routingKey, event);
  }
}
