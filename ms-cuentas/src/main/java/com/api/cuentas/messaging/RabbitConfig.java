package com.api.cuentas.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
  public static final String EXCHANGE_CLIENTES = "clientes.exchange";
  public static final String QUEUE_CLIENTES_EVENTS = "clientes.events";

  @Bean
  public TopicExchange clientesExchange() {
    return new TopicExchange(EXCHANGE_CLIENTES, true, false);
  }

  @Bean
  public Queue clientesEventsQueue() {
    return QueueBuilder.durable(QUEUE_CLIENTES_EVENTS).build();
  }

  @Bean
  public Binding bindingAll(TopicExchange clientesExchange, Queue clientesEventsQueue) {
    return BindingBuilder.bind(clientesEventsQueue).to(clientesExchange).with("clientes.*");
  }
}
