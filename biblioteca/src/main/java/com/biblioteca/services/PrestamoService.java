package com.biblioteca.services;

import com.biblioteca.models.*;
import com.biblioteca.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PrestamoService {
    private final PrestamoRepository prestamos;
    private final UsuarioRepository usuarios;
    private final EjemplarRepository ejemplares;
    private final BibliotecarioRepository bibliotecarios;
    public PrestamoService(PrestamoRepository prestamos, UsuarioRepository usuarios,
                           EjemplarRepository ejemplares, BibliotecarioRepository bibliotecarios) {
        this.prestamos = prestamos; this.usuarios = usuarios;
        this.ejemplares = ejemplares; this.bibliotecarios = bibliotecarios;
    }
    public List<Prestamo> listar() { return prestamos.findAll(); }
    public List<Usuario> listarUsuarios() { return usuarios.findAll(); }
    public List<Ejemplar> listarEjemplares() { return ejemplares.findAll(); }
    public List<Bibliotecario> listarBibliotecarios() { return bibliotecarios.findAll(); }
    @Transactional
    public Optional<String> guardar(Prestamo prestamo) {
        if (prestamo.getUsuario() == null || prestamo.getUsuario().getIdUsuario() == null ||
            prestamo.getEjemplar() == null || prestamo.getEjemplar().getIdEjemplar() == null ||
            prestamo.getBibliotecario() == null || prestamo.getBibliotecario().getIdBibliotecario() == null)
            return Optional.of("Debes seleccionar usuario, ejemplar y bibliotecario.");
        if (prestamo.getFechaPrestamo() == null || prestamo.getFechaVencimiento() == null)
            return Optional.of("Las fechas de préstamo y vencimiento son obligatorias.");
        if (prestamo.getFechaVencimiento().isBefore(prestamo.getFechaPrestamo()))
            return Optional.of("La fecha de vencimiento no puede ser anterior a la fecha de préstamo.");
        Usuario usuario = usuarios.findById(prestamo.getUsuario().getIdUsuario()).orElse(null);
        Ejemplar ejemplar = ejemplares.findById(prestamo.getEjemplar().getIdEjemplar()).orElse(null);
        Bibliotecario bibliotecario = bibliotecarios.findById(prestamo.getBibliotecario().getIdBibliotecario()).orElse(null);
        if (usuario == null || ejemplar == null || bibliotecario == null)
            return Optional.of("El usuario, ejemplar o bibliotecario seleccionado no existe.");
        if (!ejemplar.estaDisponible()) return Optional.of("Ese ejemplar ya está prestado.");
        prestamo.setUsuario(usuario); prestamo.setEjemplar(ejemplar); prestamo.setBibliotecario(bibliotecario);
        prestamo.registrarPrestamo(); ejemplares.save(ejemplar); prestamos.save(prestamo);
        return Optional.empty();
    }
    @Transactional
    public Optional<String> devolver(Integer id) {
        Prestamo prestamo = prestamos.findById(id).orElse(null);
        if (prestamo == null) return Optional.of("El préstamo no existe.");
        if (!"ACTIVO".equals(prestamo.getEstado())) return Optional.of("Este préstamo ya fue devuelto.");
        prestamo.registrarDevolucion(); ejemplares.save(prestamo.getEjemplar()); prestamos.save(prestamo);
        return Optional.empty();
    }
}
