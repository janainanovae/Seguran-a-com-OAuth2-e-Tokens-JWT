package com.exemplo.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AutenticacaoController {

    private final AutenticacaoService service;

    public AutenticacaoController(AutenticacaoService service) {
        this.service = service;
    }

    // POST /protegido: o usuário e a senha vão no corpo da requisição.
    // Só responde com sucesso se as credenciais forem válidas.
    @PostMapping("/protegido")
    public ResponseEntity<MensagemResponse> acessar(@RequestBody Credenciais credenciais) {
        if (credenciais.usuario() == null || credenciais.usuario().isBlank()
                || credenciais.senha() == null || credenciais.senha().isBlank()) {
            return ResponseEntity.badRequest().body(new MensagemResponse("Informe usuário e senha."));
        }

        Usuario usuario = service.autenticar(credenciais);
        return ResponseEntity.ok(new MensagemResponse("Acesso liberado! Bem-vindo(a), " + usuario.getUsuario() + "."));
    }
}
