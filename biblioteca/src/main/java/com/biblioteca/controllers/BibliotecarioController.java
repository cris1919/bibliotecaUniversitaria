package com.biblioteca.controllers;
import com.biblioteca.models.Bibliotecario;
import com.biblioteca.services.BibliotecarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class BibliotecarioController {
 private final BibliotecarioService service;
 public BibliotecarioController(BibliotecarioService service){this.service=service;}
 @GetMapping("/bibliotecarios") public String listar(Model model){model.addAttribute("bibliotecarios",service.listar());model.addAttribute("nuevoBibliotecario",new Bibliotecario());return "bibliotecarios";}
 @PostMapping("/bibliotecarios/guardar") public String guardar(@ModelAttribute Bibliotecario bibliotecario){service.guardar(bibliotecario);return "redirect:/bibliotecarios";}
}
