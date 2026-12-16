package com.example.demo.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.model.*;

@Repository
public class UsuarioRepository {

    private List<Usuario> usuarios = new ArrayList<>();

    public UsuarioRepository() {

        usuarios.add(new Usuario(
                1L, "estudiante", "12345", "USER"));

        usuarios.add(new Usuario(
                2L, "administrador", "12345", "ADMIN"));
    }

    public List<Usuario> findAll() {
        return usuarios;
    }

    public Usuario findByUsername(String username) {

        for (Usuario usuario : usuarios) {

            if (usuario.getUsername().equals(username)) {
                return usuario;
            }
        }

        return null;
    }
}
