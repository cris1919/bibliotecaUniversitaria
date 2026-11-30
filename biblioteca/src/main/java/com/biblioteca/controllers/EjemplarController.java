package com.biblioteca.controllers;
import com.biblioteca.models.Ejemplar;
import com.biblioteca.services.EjemplarService;
import com.biblioteca.services.LibroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class EjemplarController {
 private final EjemplarService ejemplares; private final LibroService libros;
 public EjemplarController(EjemplarService ejemplares,LibroService libros){this.ejemplares=ejemplares;this.libros=libros;}
 @GetMapping("/ejemplares") public String listar(Model model){model.addAttribute("ejemplares",ejemplares.listar());model.addAttribute("libros",libros.listar());model.addAttribute("nuevoEjemplar",new Ejemplar());return "ejemplares";}
 @PostMapping("/ejemplares/guardar") public String guardar(@ModelAttribute Ejemplar ejemplar){ejemplares.guardar(ejemplar);return "redirect:/ejemplares";}
}
