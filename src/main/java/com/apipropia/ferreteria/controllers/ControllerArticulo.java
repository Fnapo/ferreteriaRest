package com.apipropia.ferreteria.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.apipropia.ferreteria.dtos.ArticuloDto;
import com.apipropia.ferreteria.services.ServiceArticulo;
import org.springframework.ui.Model;

@Controller
public class ControllerArticulo {
  private final ServiceArticulo servicio;

  public ControllerArticulo(ServiceArticulo servicio) {
    this.servicio = servicio;
  }

  @GetMapping("/")
  public String obtenerTodos(Model model) {
    List<ArticuloDto> articulos = servicio.obtenerTodos();

    model.addAttribute("articulos", articulos);

    return "articulos/index";
  }

  @GetMapping("/actualizar/{id}")
  public String actualizar(@PathVariable long id, Model model) {
    ArticuloDto registro = servicio.buscarId(id);

    if (registro == null) {
      return "redirect:/";
    }
    model.addAttribute("modificado", registro);

    return "articulos/actualizar";
  }

  @PostMapping("/actualizar")
  public String guardar(@ModelAttribute ArticuloDto modificado) {
    servicio.guardar(modificado);

    return "redirect:/";
  }
}
