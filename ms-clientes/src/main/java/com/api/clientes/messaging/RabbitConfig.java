package com.api.clientes.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Exchange;
import org.springframework.amqp.core.ExchangeBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

  public static final String EXCHANGE_CLIENTES = "clientes.exchange";
  public static final String QUEUE_CLIENTES_EVENTS = "clientes.events";
  public static final String ROUTING_CREATED = "clientes.created";
  public static final String ROUTING_UPDATED = "clientes.updated";
  public static final String ROUTING_DELETED = "clientes.deleted";

  @Bean
  public TopicExchange clientesExchange() {
    return ExchangeBuilder.topicExchange(EXCHANGE_CLIENTES).durable(true).build();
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
