package com.exemplo.auth;

public class SenhaIncorretaException extends RuntimeException {

    public SenhaIncorretaException(String mensagem) {
        super(mensagem);
    }
}
