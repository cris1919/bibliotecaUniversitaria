package com.biblioteca.controllers;
import com.biblioteca.models.Prestamo;
import com.biblioteca.services.PrestamoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional;
@Controller public class PrestamoController {
 private final PrestamoService service;
 public PrestamoController(PrestamoService service){this.service=service;}
 @GetMapping("/prestamos") public String listar(Model model){model.addAttribute("prestamos",service.listar());model.addAttribute("usuarios",service.listarUsuarios());model.addAttribute("ejemplares",service.listarEjemplares());model.addAttribute("bibliotecarios",service.listarBibliotecarios());model.addAttribute("nuevoPrestamo",new Prestamo());return "prestamos";}
 @PostMapping("/prestamos/guardar") public String guardar(@ModelAttribute Prestamo prestamo,RedirectAttributes flash){Optional<String> error=service.guardar(prestamo);if(error.isPresent())flash.addFlashAttribute("error",error.get());else flash.addFlashAttribute("mensaje","Préstamo registrado correctamente.");return "redirect:/prestamos";}
 @PostMapping("/prestamos/devolver/{id}") public String devolver(@PathVariable Integer id,RedirectAttributes flash){Optional<String> error=service.devolver(id);if(error.isPresent())flash.addFlashAttribute("error",error.get());else flash.addFlashAttribute("mensaje","Devolución registrada correctamente.");return "redirect:/prestamos";}
}
