package org.example;

import java.util.Objects;

public final class Cliente {
    private  String nome;
    private  String email;

    public Cliente(String nome, String email) {
        this.nome = Objects.requireNonNull(nome, "nome é obrigatório");
        this.email = Objects.requireNonNull(email, "email é obrigatório");
        if (this.nome.isBlank()) throw new IllegalArgumentException("nome não pode ser vazio");
        if (this.email.isBlank()) throw new IllegalArgumentException("email não pode ser vazio");
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
}
