package com.api.clientes.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;

public record ClienteRequest(
    @NotBlank String nombre,
    @NotBlank String genero,
    @NotNull @Min(0) Integer edad,
    @NotBlank String identificacion,
    @NotBlank String direccion,
    @NotBlank String telefono,
    @NotBlank String contrasena,
    @NotNull Boolean estado
) implements Serializable {}
