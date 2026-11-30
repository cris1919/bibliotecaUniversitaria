package com.biblioteca.services;

import com.biblioteca.models.Bibliotecario;
import com.biblioteca.repository.BibliotecarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;
import java.util.Optional;

@Service
public class BibliotecarioService {
    private final BibliotecarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    public BibliotecarioService(BibliotecarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }
    public List<Bibliotecario> listar() { return repository.findAll(); }
    public Bibliotecario guardar(Bibliotecario bibliotecario) {
        String rawPassword = bibliotecario.getContrasena();
        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException("La contraseña es obligatoria.");
        }
        bibliotecario.setContrasena(passwordEncoder.encode(rawPassword));
        return repository.save(bibliotecario);
    }
    public Optional<Bibliotecario> buscarPorUsuario(String usuario) { return repository.findByUsuario(usuario); }
    public Optional<Bibliotecario> autenticar(String usuario, String contrasena) {
        return repository.findByUsuario(usuario)
                .filter(bibliotecario -> passwordEncoder.matches(contrasena, bibliotecario.getContrasena()));
    }
}
