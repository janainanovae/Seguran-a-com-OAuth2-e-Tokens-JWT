# Autenticação básica com usuário e senha (Spring Boot)

Endpoint que recebe usuário e senha no corpo da requisição, busca o usuário no banco
(H2) e confere a senha com BCrypt. Sem OAuth2 e sem JWT.

## Como executar

Requisitos: Java 17+ e Maven (ou uma IDE que importe projetos Maven).

```
mvn spring-boot:run
```

Ao subir, um usuário de teste é criado: `ana` / `senha123` (a senha é salva como hash BCrypt).

## Endpoint

| Verbo | Rota        | Corpo (JSON)                          |
|-------|-------------|---------------------------------------|
| POST  | /protegido  | `{"usuario": "...", "senha": "..."}`  |

| Situação             | Status | Mensagem                                   |
|----------------------|--------|--------------------------------------------|
| Credenciais válidas  | 200    | Acesso liberado! Bem-vindo(a), ana.        |
| Usuário inexistente  | 401    | Usuário não encontrado.                    |
| Senha incorreta      | 401    | Senha incorreta.                           |
| Campos vazios        | 400    | Informe usuário e senha.                   |

## Testando com curl

```
curl -X POST http://localhost:8080/protegido -H "Content-Type: application/json" -d '{"usuario":"ana","senha":"senha123"}'
curl -X POST http://localhost:8080/protegido -H "Content-Type: application/json" -d '{"usuario":"ana","senha":"errada"}'
curl -X POST http://localhost:8080/protegido -H "Content-Type: application/json" -d '{"usuario":"carlos","senha":"123"}'
```

## Conferindo o hash no banco

Abra `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:authdb`, usuário `sa`, senha vazia)
e execute `SELECT * FROM usuarios;`. A coluna `senha_hash` mostra algo como `$2a$10$...`, nunca a senha.
