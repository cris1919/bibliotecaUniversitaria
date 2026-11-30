package com.biblioteca.services;

import com.biblioteca.models.Usuario;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;
    public UsuarioService(UsuarioRepository repository) { this.repository = repository; }
    public List<Usuario> listar() { return repository.findAll(); }
    public Usuario guardar(Usuario usuario) {
        if (vacio(usuario.getCodigo()) || usuario.getCodigo().trim().length() > 15) throw new IllegalArgumentException("El código es obligatorio y admite hasta 15 caracteres.");
        if (vacio(usuario.getNombre()) || usuario.getNombre().trim().length() > 80) throw new IllegalArgumentException("El nombre es obligatorio y admite hasta 80 caracteres.");
        if (vacio(usuario.getApellidos()) || usuario.getApellidos().trim().length() > 100) throw new IllegalArgumentException("Los apellidos son obligatorios y admiten hasta 100 caracteres.");
        if (usuario.getCorreo() != null && !usuario.getCorreo().isBlank() && !usuario.getCorreo().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) throw new IllegalArgumentException("Ingresa un correo válido.");
        if (!List.of("ESTUDIANTE", "DOCENTE").contains(usuario.getTipo())) throw new IllegalArgumentException("Selecciona un tipo de usuario válido.");
        if (!List.of("ACTIVO", "INACTIVO").contains(usuario.getEstado())) throw new IllegalArgumentException("Selecciona un estado válido.");
        usuario.setCodigo(usuario.getCodigo().trim()); usuario.setNombre(usuario.getNombre().trim()); usuario.setApellidos(usuario.getApellidos().trim());
        if (usuario.getCorreo() != null) usuario.setCorreo(usuario.getCorreo().trim());
        return repository.save(usuario);
    }
    private boolean vacio(String valor) { return valor == null || valor.isBlank(); }
}
