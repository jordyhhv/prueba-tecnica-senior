package com.api.clientes.domain;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@MappedSuperclass
public abstract class Persona {

  @NotBlank
  @Column(nullable = false, length = 120)
  private String nombre;

  @NotBlank
  @Column(nullable = false, length = 20)
  private String genero;

  @NotNull
  @Min(0)
  @Column(nullable = false)
  private Integer edad;

  @NotBlank
  @Column(nullable = false, unique = true, length = 40)
  private String identificacion;

  @NotBlank
  @Column(nullable = false, length = 200)
  private String direccion;

  @NotBlank
  @Column(nullable = false, length = 40)
  private String telefono;

  protected Persona() {}

  protected Persona(String nombre, String genero, Integer edad, String identificacion, String direccion, String telefono) {
    this.nombre = nombre;
    this.genero = genero;
    this.edad = edad;
    this.identificacion = identificacion;
    this.direccion = direccion;
    this.telefono = telefono;
  }

  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }

  public String getGenero() { return genero; }
  public void setGenero(String genero) { this.genero = genero; }

  public Integer getEdad() { return edad; }
  public void setEdad(Integer edad) { this.edad = edad; }

  public String getIdentificacion() { return identificacion; }
  public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

  public String getDireccion() { return direccion; }
  public void setDireccion(String direccion) { this.direccion = direccion; }

  public String getTelefono() { return telefono; }
  public void setTelefono(String telefono) { this.telefono = telefono; }
}
