package com.biblioteca.services;

import com.biblioteca.models.Categoria;
import com.biblioteca.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;
    public CategoriaService(CategoriaRepository repository) { this.repository = repository; }
    public List<Categoria> listar() { return repository.findAll(); }
    public Categoria guardar(Categoria categoria) {
        if (categoria.getNombre() == null || categoria.getNombre().isBlank() || categoria.getNombre().trim().length() > 80)
            throw new IllegalArgumentException("El nombre de la categoría es obligatorio y debe tener hasta 80 caracteres.");
        categoria.setNombre(categoria.getNombre().trim());
        return repository.save(categoria);
    }
}
