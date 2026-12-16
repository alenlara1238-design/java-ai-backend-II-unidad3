package com.devsenior.biblioteca;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/biblioteca")
public class BibliotecaController {

    @GetMapping("/publico")
    public String publico(){
        return "Bienvenido a la biblioteca";
    }

    @GetMapping("/libros")
    public String libros(){
        return "Esta es una lista de libros:";
    }

    @GetMapping("/admin")
    public String admin(){
        return "información adminnistativa";
    }
}
