package com.biblioteca.controllers;

import com.biblioteca.models.Bibliotecario;
import com.biblioteca.repository.BibliotecarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private BibliotecarioRepository bibliotecarioRepository;

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String iniciarSesion(@RequestParam("usuario") String usuario,
                                @RequestParam("contrasena") String contrasena,
                                HttpSession session) {

        // 1. Buscar al bibliotecario por su usuario
        Bibliotecario bibliotecario = bibliotecarioRepository
                .findByUsuario(usuario)
                .orElse(null);

        // 2. Validar credenciales con tu método iniciarSesion()
        if (bibliotecario != null && bibliotecario.iniciarSesion(usuario, contrasena)) {
            session.setAttribute("bibliotecarioLogueado", bibliotecario);
            return "redirect:/libros";
        }

        // 3. Si falla, volver al login con error
        return "redirect:/login?error";
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }
}