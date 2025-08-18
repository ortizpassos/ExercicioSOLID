package org.example;

class Cliente {
    String nome;
    String email;

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public void comprarJogo(Jogo jogo) {
        jogo.vender();
    }
}