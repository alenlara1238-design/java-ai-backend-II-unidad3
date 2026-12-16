package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.*;
import com.example.demo.service.RecursoService;

@RestController
@RequestMapping("/api")
public class RecursoController {

    private final RecursoService recursoService;

    public RecursoController(RecursoService recursoService) {
        this.recursoService = recursoService;
    }

    @GetMapping("/publico")
    public ResponseEntity<String> publico() {

        return ResponseEntity.ok("Este es un recurso público.");
    }

    @GetMapping("/perfil")
    public ResponseEntity<String> perfil() {

        return ResponseEntity.ok(recursoService.obtenerPerfil());
    }

    @GetMapping("/admin")
    public ResponseEntity<String> admin() {

        return ResponseEntity.ok(recursoService.obtenerPanelAdmin());
    }

    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> usuarios() {

        return ResponseEntity.ok(recursoService.obtenerUsuarios());
    }
}
