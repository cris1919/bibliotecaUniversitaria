package com.biblioteca.controllers;
import com.biblioteca.models.Usuario;
import com.biblioteca.services.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class UsuarioController {
 private final UsuarioService service;
 public UsuarioController(UsuarioService service){this.service=service;}
 @GetMapping("/usuarios") public String listar(Model model){model.addAttribute("usuarios",service.listar());model.addAttribute("nuevoUsuario",new Usuario());return "usuarios";}
 @PostMapping("/usuarios/guardar") public String guardar(@ModelAttribute Usuario usuario){service.guardar(usuario);return "redirect:/usuarios";}
}
