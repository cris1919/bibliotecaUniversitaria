package com.biblioteca.controllers;
import com.biblioteca.models.Categoria;
import com.biblioteca.services.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class CategoriaController {
 private final CategoriaService service;
 public CategoriaController(CategoriaService service){this.service=service;}
 @GetMapping("/categorias") public String listar(Model model){model.addAttribute("categorias",service.listar());model.addAttribute("nuevaCategoria",new Categoria());return "categorias";}
 @PostMapping("/categorias/guardar") public String guardar(@ModelAttribute Categoria categoria){service.guardar(categoria);return "redirect:/categorias";}
}
