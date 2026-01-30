package com.api.clientes.messaging;

import java.time.Instant;
import java.util.UUID;


public record ClienteEvent(
    String type,
    UUID clienteId,
    String nombre,
    String identificacion,
    Boolean estado,
    Instant occurredAt
) {}
