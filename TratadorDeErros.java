package com.exemplo.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Transforma as exceções de autenticação em respostas HTTP 401 com a mensagem de cada erro
@RestControllerAdvice
public class TratadorDeErros {

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<MensagemResponse> usuarioNaoEncontrado(UsuarioNaoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new MensagemResponse(e.getMessage()));
    }

    @ExceptionHandler(SenhaIncorretaException.class)
    public ResponseEntity<MensagemResponse> senhaIncorreta(SenhaIncorretaException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new MensagemResponse(e.getMessage()));
    }
}
