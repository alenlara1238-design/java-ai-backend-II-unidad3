package com.devsenior.jwt_demo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.jwt_demo.model.LoginRequest;
import com.devsenior.jwt_demo.security.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private JwtService service;

    public AuthController(JwtService service){
        this.service = service;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request){
        if(request.getUsername().equals("admin")
            && request.getPassword().equals("12345")){
                String token = this.service.generateToken(request.getUsername());
                return Map.of("token", token);
        }
        return Map.of("error", "Las credenciales son incorrectas");
    }
}
