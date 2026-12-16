package com.devsenior.biblioteca.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class BibliotecaConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http // es un objeto que me permite establecer reglas
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/biblioteca/publico").permitAll()
                .anyRequest().authenticated()
            );
        return http.build();
    }
}
