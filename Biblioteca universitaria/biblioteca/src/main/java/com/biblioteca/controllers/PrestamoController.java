package com.biblioteca.controllers;

import com.biblioteca.models.Bibliotecario;
import com.biblioteca.models.Ejemplar;
import com.biblioteca.models.Prestamo;
import com.biblioteca.models.Usuario;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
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
    public String guardarPrestamo(@ModelAttribute Prestamo prestamo,
                                  RedirectAttributes redirectAttributes) {

        // 1. Validar que vengan los datos obligatorios
        if (prestamo.getUsuario() == null || prestamo.getUsuario().getIdUsuario() == null) {
            redirectAttributes.addFlashAttribute("error", "Debes seleccionar un usuario.");
            return "redirect:/prestamos";
        }
        if (prestamo.getEjemplar() == null || prestamo.getEjemplar().getIdEjemplar() == null) {
            redirectAttributes.addFlashAttribute("error", "Debes seleccionar un ejemplar.");
            return "redirect:/prestamos";
        }
        if (prestamo.getBibliotecario() == null || prestamo.getBibliotecario().getIdBibliotecario() == null) {
            redirectAttributes.addFlashAttribute("error", "Debes seleccionar un bibliotecario.");
            return "redirect:/prestamos";
        }
        if (prestamo.getFechaPrestamo() == null || prestamo.getFechaVencimiento() == null) {
            redirectAttributes.addFlashAttribute("error", "Las fechas de préstamo y vencimiento son obligatorias.");
            return "redirect:/prestamos";
        }

        // 2. Validar consistencia de fechas
        if (prestamo.getFechaVencimiento().isBefore(prestamo.getFechaPrestamo())) {
            redirectAttributes.addFlashAttribute("error", "La fecha de vencimiento no puede ser anterior a la fecha de préstamo.");
            return "redirect:/prestamos";
        }

        // 3. Comprobar que usuario, ejemplar y bibliotecario existan en la BD
        Usuario usuario = usuarioRepository
                .findById(prestamo.getUsuario().getIdUsuario())
                .orElse(null);
        Ejemplar ejemplar = ejemplarRepository
                .findById(prestamo.getEjemplar().getIdEjemplar())
                .orElse(null);
        Bibliotecario bibliotecario = bibliotecarioRepository
                .findById(prestamo.getBibliotecario().getIdBibliotecario())
                .orElse(null);

        if (usuario == null || ejemplar == null || bibliotecario == null) {
            redirectAttributes.addFlashAttribute("error", "El usuario, ejemplar o bibliotecario seleccionado no existe.");
            return "redirect:/prestamos";
        }

        // 4. Validar que el ejemplar esté disponible
        if (!ejemplar.estaDisponible()) {
            redirectAttributes.addFlashAttribute("error", "Ese ejemplar ya está prestado.");
            return "redirect:/prestamos";
        }

        // 5. Poner los objetos reales dentro del préstamo
        prestamo.setUsuario(usuario);
        prestamo.setEjemplar(ejemplar);
        prestamo.setBibliotecario(bibliotecario);

        // 6. Activar el préstamo (ACTIVO + ejemplar PRESTADO)
        prestamo.registrarPrestamo();

        // 7. Guardar ambos
        ejemplarRepository.save(ejemplar);
        prestamoRepository.save(prestamo);

        redirectAttributes.addFlashAttribute("mensaje", "Préstamo registrado correctamente.");
        return "redirect:/prestamos";
    }

    @PostMapping("/prestamos/devolver/{id}")
    public String devolverPrestamo(@PathVariable Integer id,
                                   RedirectAttributes redirectAttributes) {

        // 1. Buscar el préstamo
        Prestamo prestamo = prestamoRepository.findById(id).orElse(null);

        if (prestamo == null) {
            redirectAttributes.addFlashAttribute("error", "El préstamo no existe.");
            return "redirect:/prestamos";
        }

        // 2. Solo se devuelve si sigue activo
        if (!"ACTIVO".equals(prestamo.getEstado())) {
            redirectAttributes.addFlashAttribute("error", "Este préstamo ya fue devuelto.");
            return "redirect:/prestamos";
        }

        // 3. Fecha de devolución + estado DEVUELTO/VENCIDO + ejemplar DISPONIBLE
        prestamo.registrarDevolucion();

        // 4. Guardar ambos
        ejemplarRepository.save(prestamo.getEjemplar());
        prestamoRepository.save(prestamo);

        redirectAttributes.addFlashAttribute("mensaje", "Devolución registrada correctamente.");
        return "redirect:/prestamos";
    }
}