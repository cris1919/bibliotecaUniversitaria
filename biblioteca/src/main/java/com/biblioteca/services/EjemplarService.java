package com.biblioteca.services;

import com.biblioteca.models.Ejemplar;
import com.biblioteca.repository.EjemplarRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EjemplarService {
    private final EjemplarRepository repository;
    public EjemplarService(EjemplarRepository repository) { this.repository = repository; }
    public List<Ejemplar> listar() { return repository.findAll(); }
    public Ejemplar guardar(Ejemplar ejemplar) {
        if (ejemplar.getCodigoBarras() == null || ejemplar.getCodigoBarras().isBlank() || ejemplar.getCodigoBarras().trim().length() > 30)
            throw new IllegalArgumentException("El código de barras es obligatorio y admite hasta 30 caracteres.");
        if (ejemplar.getLibro() == null || ejemplar.getLibro().getIdLibro() == null)
            throw new IllegalArgumentException("Selecciona un libro para el ejemplar.");
        if (!List.of("DISPONIBLE", "PRESTADO", "DANADO").contains(ejemplar.getEstado()))
            throw new IllegalArgumentException("Selecciona un estado válido para el ejemplar.");
        ejemplar.setCodigoBarras(ejemplar.getCodigoBarras().trim());
        return repository.save(ejemplar);
    }
}
