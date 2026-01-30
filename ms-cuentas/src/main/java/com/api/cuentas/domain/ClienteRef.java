package com.api.cuentas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "cliente_ref")
public class ClienteRef {

  @Id
  @Column(name = "cliente_id", nullable = false, updatable = false)
  private UUID clienteId;

  @Column(nullable = false, length = 120)
  private String nombre;

  @Column(nullable = false, length = 40, unique = true)
  private String identificacion;

  @Column(nullable = false)
  private Boolean estado;

  protected ClienteRef() {}

  public ClienteRef(UUID clienteId, String nombre, String identificacion, Boolean estado) {
    this.clienteId = clienteId;
    this.nombre = nombre;
    this.identificacion = identificacion;
    this.estado = estado;
  }

  public UUID getClienteId() { return clienteId; }
  public void setClienteId(UUID clienteId) { this.clienteId = clienteId; }

  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }

  public String getIdentificacion() { return identificacion; }
  public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

  public Boolean getEstado() { return estado; }
  public void setEstado(Boolean estado) { this.estado = estado; }
}
