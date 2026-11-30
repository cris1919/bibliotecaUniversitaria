package com.biblioteca.repository;

import com.biblioteca.models.Bibliotecario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface BibliotecarioRepository extends JpaRepository<Bibliotecario, Integer> {

    Optional<Bibliotecario> findByUsuario(String usuario);
}