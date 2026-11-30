package com.biblioteca.controllers;
import com.biblioteca.models.Libro;
import com.biblioteca.services.AutorService;
import com.biblioteca.services.CategoriaService;
import com.biblioteca.services.LibroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller public class LibroController {
 private final LibroService libros; private final CategoriaService categorias; private final AutorService autores;
 public LibroController(LibroService libros,CategoriaService categorias,AutorService autores){this.libros=libros;this.categorias=categorias;this.autores=autores;}
 @GetMapping("/libros") public String listar(Model model){model.addAttribute("libros",libros.listar());model.addAttribute("categorias",categorias.listar());model.addAttribute("autores",autores.listar());model.addAttribute("nuevoLibro",new Libro());return "libros";}
 @PostMapping("/libros/guardar") public String guardar(@ModelAttribute Libro libro,@RequestParam(name="autoresIds",required=false) List<Integer> autoresIds){libros.guardar(libro,autoresIds);return "redirect:/libros";}
}
