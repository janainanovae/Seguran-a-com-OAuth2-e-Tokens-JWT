package com.exemplo.auth;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// Cria um usuário de teste ao iniciar a aplicação, já com a senha em hash BCrypt.
// (Apenas para o exercício: em um sistema real, os usuários seriam cadastrados por uma rota própria.)
@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (repository.findByUsuario("ana").isEmpty()) {
            // encode() gera o hash; o texto "senha123" nunca vai para o banco
            repository.save(new Usuario("ana", passwordEncoder.encode("senha123")));
            System.out.println("Usuário de teste criado: ana / senha123");
        }
    }
}
