package com.biblioteca.models;

import jakarta.persistence.*;
@Entity
@Table(name = "bibliotecario")

public class Bibliotecario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bibliotecario")
    private Integer idBibliotecario;

    @Column(name = "nombre", nullable = false, length = 80)
    private String nombre;

    @Column(name = "usuario", nullable = false, unique = true, length = 40)
    private String usuario;

    @Column(name = "contrasena", nullable = false, length = 255)
    private String contrasena;

    @Column(name = "rol", nullable = false, length = 20)
    private String rol = "BIBLIOTECARIO";

    public Bibliotecario() {
    }

    public Bibliotecario(String nombre, String usuario, String contrasena) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    // La verificación de contraseñas se realiza en BibliotecarioService con BCrypt.

    public Integer getIdBibliotecario() {
        return idBibliotecario;
    }

    public void setIdBibliotecario(Integer idBibliotecario) {
        this.idBibliotecario = idBibliotecario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
