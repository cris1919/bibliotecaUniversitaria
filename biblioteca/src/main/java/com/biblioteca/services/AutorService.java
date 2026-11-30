package com.biblioteca.services;

import com.biblioteca.models.Autor;
import com.biblioteca.repository.AutorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AutorService {
    private final AutorRepository repository;
    public AutorService(AutorRepository repository) { this.repository = repository; }
    public List<Autor> listar() { return repository.findAll(); }
    public Autor guardar(Autor autor) {
        if (autor.getNombre() == null || autor.getNombre().isBlank() || autor.getNombre().trim().length() > 100)
            throw new IllegalArgumentException("El nombre del autor es obligatorio y debe tener hasta 100 caracteres.");
        autor.setNombre(autor.getNombre().trim());
        return repository.save(autor);
    }
}
