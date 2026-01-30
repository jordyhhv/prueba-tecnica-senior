package com.api.clientes.api.dto;

import java.io.Serializable;
import java.util.UUID;

public record ClienteResponse(
    UUID clienteId,
    String nombre,
    String genero,
    Integer edad,
    String identificacion,
    String direccion,
    String telefono,
    Boolean estado
) implements Serializable {}
