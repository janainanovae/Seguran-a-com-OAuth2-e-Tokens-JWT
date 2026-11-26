package com.exemplo.auth;

// Representa o usuário e a senha recebidos no corpo da requisição (JSON)
public record Credenciais(String usuario, String senha) {
}
