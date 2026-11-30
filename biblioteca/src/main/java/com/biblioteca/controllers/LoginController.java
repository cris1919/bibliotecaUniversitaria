package com.biblioteca.controllers;
import com.biblioteca.services.BibliotecarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
@Controller public class LoginController {
 private final BibliotecarioService service;
 public LoginController(BibliotecarioService service){this.service=service;}
 @GetMapping("/login") public String mostrarLogin(){return "login";}
 @PostMapping("/login") public String iniciarSesion(@RequestParam("usuario") String usuario,@RequestParam("contrasena") String contrasena,HttpSession session){
  var bibliotecario=service.autenticar(usuario,contrasena).orElse(null);
  if(bibliotecario!=null){session.setAttribute("bibliotecarioLogueado",bibliotecario);return "redirect:/libros";}
  return "redirect:/login?error";
 }
 @GetMapping("/logout") public String cerrarSesion(HttpSession session){session.invalidate();return "redirect:/login?logout";}
}
