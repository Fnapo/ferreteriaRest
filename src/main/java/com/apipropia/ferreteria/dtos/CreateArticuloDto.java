package com.apipropia.ferreteria.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateArticuloDto {
  @JsonProperty("nombrearticulo")
  private String nombre;
  private double precio;
  private int existencias;

  public CreateArticuloDto() {

  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  public int getExistencias() {
    return existencias;
  }

  public void setExistencias(int existencias) {
    this.existencias = existencias;
  }
}
