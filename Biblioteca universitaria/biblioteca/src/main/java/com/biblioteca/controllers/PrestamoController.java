package com.biblioteca.controllers;

import com.biblioteca.models.Ejemplar;
import com.biblioteca.models.Prestamo;
import com.biblioteca.repository.BibliotecarioRepository;
import com.biblioteca.repository.EjemplarRepository;
import com.biblioteca.repository.PrestamoRepository;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@Controller
public class PrestamoController {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EjemplarRepository ejemplarRepository;

    @Autowired
    private BibliotecarioRepository bibliotecarioRepository;

    @GetMapping("/prestamos")
    public String listarPrestamos(Model model) {
        List<Prestamo> lista = prestamoRepository.findAll();
        model.addAttribute("prestamos", lista);
        model.addAttribute("usuarios", usuarioRepository.findAll());
        model.addAttribute("ejemplares", ejemplarRepository.findAll());
        model.addAttribute("bibliotecarios", bibliotecarioRepository.findAll());
        model.addAttribute("nuevoPrestamo", new Prestamo());
        return "prestamos";
    }

    @PostMapping("/prestamos/guardar")
    public String guardarPrestamo(@ModelAttribute Prestamo prestamo) {

        // 1. Traer el ejemplar real desde la BD
        Ejemplar ejemplar = ejemplarRepository
                .findById(prestamo.getEjemplar().getIdEjemplar())
                .orElseThrow();

        // 2. Validar que esté disponible
        if (!ejemplar.estaDisponible()) {
            return "redirect:/prestamos?error";
        }

        // 3. Poner el ejemplar real dentro del préstamo
        prestamo.setEjemplar(ejemplar);

        // 4. Activar el préstamo (ACTIVO + ejemplar PRESTADO)
        prestamo.registrarPrestamo();

        // 5. Guardar ambos
        ejemplarRepository.save(ejemplar);
        prestamoRepository.save(prestamo);

        return "redirect:/prestamos";
    }

    @PostMapping("/prestamos/devolver/{id}")
    public String devolverPrestamo(@PathVariable Integer id) {

        // 1. Buscar el préstamo
        Prestamo prestamo = prestamoRepository.findById(id).orElseThrow();

        // 2. Solo se devuelve si sigue activo
        if (!"ACTIVO".equals(prestamo.getEstado())) {
            return "redirect:/prestamos?error";
        }

        // 3. Fecha de devolución + estado DEVUELTO/VENCIDO + ejemplar DISPONIBLE
        prestamo.registrarDevolucion();

        // 4. Guardar ambos
        ejemplarRepository.save(prestamo.getEjemplar());
        prestamoRepository.save(prestamo);

        return "redirect:/prestamos";
    }
}