package com.api.clientes.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Entity
@Table(name = "clientes")
public class Cliente extends Persona {

  @Id
  @Column(name = "cliente_id", nullable = false, updatable = false)
  private UUID clienteId;

  @NotBlank
  @Column(nullable = false, length = 120)
  private String contrasena;

  @NotNull
  @Column(nullable = false)
  private Boolean estado;

  @Version
  private long version;

  protected Cliente() {
    this.clienteId = UUID.randomUUID();
  }

  public Cliente(UUID clienteId,
                 String nombre,
                 String genero,
                 Integer edad,
                 String identificacion,
                 String direccion,
                 String telefono,
                 String contrasena,
                 Boolean estado) {
    super(nombre, genero, edad, identificacion, direccion, telefono);
    this.clienteId = (clienteId == null) ? UUID.randomUUID() : clienteId;
    this.contrasena = contrasena;
    this.estado = estado;
  }

  /** Reglas de dominio mínimas (para prueba unitaria requerida). */
  public void validate() {
    if (getEdad() == null || getEdad() < 0) throw new IllegalArgumentException("edad inválida");
    if (isBlank(getNombre())) throw new IllegalArgumentException("nombre requerido");
    if (isBlank(getIdentificacion())) throw new IllegalArgumentException("identificación requerida");
    if (isBlank(contrasena)) throw new IllegalArgumentException("contraseña requerida");
    if (estado == null) throw new IllegalArgumentException("estado requerido");
  }

  private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }

  public UUID getClienteId() { return clienteId; }
  public void setClienteId(UUID clienteId) { this.clienteId = clienteId; }

  public String getContrasena() { return contrasena; }
  public void setContrasena(String contrasena) { this.contrasena = contrasena; }

  public Boolean getEstado() { return estado; }
  public void setEstado(Boolean estado) { this.estado = estado; }
}
