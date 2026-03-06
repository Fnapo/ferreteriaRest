package com.apipropia.ferreteria.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ArticuloDto {
  @JsonProperty("idarticulo")
  private long id;
  @JsonProperty("nombrearticulo")
  private String nombre;
  private double precio;
  private int existencias;

  public ArticuloDto() {

  }

  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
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
