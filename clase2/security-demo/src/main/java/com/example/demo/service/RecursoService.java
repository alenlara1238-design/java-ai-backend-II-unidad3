package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.*;
import com.example.demo.repository.UsuarioRepository;

@Service
public class RecursoService {

    private final UsuarioRepository usuarioRepository;

    public RecursoService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> obtenerUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarUsuario(String username) {
        return usuarioRepository.findByUsername(username);
    }

    public String obtenerPerfil() {
        return "Bienvenido al perfil del usuario.";
    }

    public String obtenerPanelAdmin() {
        return "Bienvenido al panel de administración.";
    }
}
