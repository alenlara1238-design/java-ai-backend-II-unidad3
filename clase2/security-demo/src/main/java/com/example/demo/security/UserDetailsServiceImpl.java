package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class UserDetailsServiceImpl {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public InMemoryUserDetailsManager userDetailsService(PasswordEncoder encoder){

        UserDetails estudiante = User.builder()
                            .username("estudiante")
                            .password(encoder.encode("12345"))
                            .roles("USER")
                            .build();
        
        UserDetails administrador = User.builder()
                                    .username("administrador")
                                    .password(encoder.encode("12345"))
                                    .roles("ADMIN")
                                    .build();

        return new InMemoryUserDetailsManager(estudiante, administrador);

    }
}
