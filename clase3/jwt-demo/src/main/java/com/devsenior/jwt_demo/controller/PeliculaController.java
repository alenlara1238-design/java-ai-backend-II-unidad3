package com.devsenior.jwt_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PeliculaController {
    @GetMapping("/api/peliculas")
    public String obtenerPeliculas(){
        return "Este es el listado de peliculas: ...";
    }
}
