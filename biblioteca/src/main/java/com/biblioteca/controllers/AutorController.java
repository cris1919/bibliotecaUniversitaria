package com.biblioteca.controllers;
import com.biblioteca.models.Autor;
import com.biblioteca.services.AutorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class AutorController {
 private final AutorService service;
 public AutorController(AutorService service){this.service=service;}
 @GetMapping("/autores") public String listar(Model model){model.addAttribute("autores",service.listar());model.addAttribute("nuevoAutor",new Autor());return "autores";}
 @PostMapping("/autores/guardar") public String guardar(@ModelAttribute Autor autor){service.guardar(autor);return "redirect:/autores";}
}
