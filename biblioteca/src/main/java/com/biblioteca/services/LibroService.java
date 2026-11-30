package com.biblioteca.services;

import com.biblioteca.models.Autor;
import com.biblioteca.models.Libro;
import com.biblioteca.repository.AutorRepository;
import com.biblioteca.repository.LibroRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LibroService {
    private final LibroRepository libros;
    private final AutorRepository autores;
    public LibroService(LibroRepository libros, AutorRepository autores) {
        this.libros = libros;
        this.autores = autores;
    }
    public List<Libro> listar() { return libros.findAll(); }
    public List<Autor> buscarAutores(List<Integer> ids) { return ids == null ? List.of() : autores.findAllById(ids); }
    public Libro guardar(Libro libro, List<Integer> autoresIds) {
        if (libro.getIsbn() == null || libro.getIsbn().isBlank() || libro.getIsbn().trim().length() > 20)
            throw new IllegalArgumentException("El ISBN es obligatorio y admite hasta 20 caracteres.");
        if (libro.getTitulo() == null || libro.getTitulo().isBlank() || libro.getTitulo().trim().length() > 200)
            throw new IllegalArgumentException("El título es obligatorio y admite hasta 200 caracteres.");
        if (libro.getEditorial() != null && libro.getEditorial().length() > 100)
            throw new IllegalArgumentException("La editorial admite hasta 100 caracteres.");
        if (libro.getAnio() != null && (libro.getAnio() < 0 || libro.getAnio() > java.time.Year.now().getValue()))
            throw new IllegalArgumentException("El año del libro no es válido.");
        if (libro.getCategoria() == null || libro.getCategoria().getIdCategoria() == null)
            throw new IllegalArgumentException("Selecciona una categoría.");
        libro.setIsbn(libro.getIsbn().trim()); libro.setTitulo(libro.getTitulo().trim());
        libro.setAutores(buscarAutores(autoresIds));
        return libros.save(libro);
    }
}
