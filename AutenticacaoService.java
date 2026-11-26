package com.exemplo.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AutenticacaoService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AutenticacaoService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    // Busca o usuário no banco e confere a senha. Lança uma exceção específica para cada tipo de erro.
    @Transactional(readOnly = true)
    public Usuario autenticar(Credenciais credenciais) {
        Usuario usuario = repository.findByUsuario(credenciais.usuario())
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado."));

        // matches() compara a senha digitada com o hash guardado; não existe "descriptografar" um BCrypt
        if (!passwordEncoder.matches(credenciais.senha(), usuario.getSenhaHash())) {
            throw new SenhaIncorretaException("Senha incorreta.");
        }

        return usuario;
    }
}
