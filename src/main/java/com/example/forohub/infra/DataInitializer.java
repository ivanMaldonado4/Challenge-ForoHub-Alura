package com.example.forohub.infra;

import com.example.forohub.domain.usuario.usuario;
import com.example.forohub.domain.usuario.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsuarios(UsuarioRepository usuarioRepository,
                                   PasswordEncoder passwordEncoder) {

        return args -> {

            String email = "admin@forohub.com";

            if (usuarioRepository.findByEmail(email).isEmpty()) {

                usuario usuario = new usuario();

                usuario.setLogin("admin");
                usuario.setNombre("Administrador");
                usuario.setEmail(email);
                usuario.setPassword(
                        passwordEncoder.encode("123456")
                );

                usuarioRepository.save(usuario);

                System.out.println("Usuario inicial creado: " + email);
            }
        };
    }
}