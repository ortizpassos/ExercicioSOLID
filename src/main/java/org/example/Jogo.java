package org.example;

class Jogo {
    String nome;
    double preco;
    int estoque;

    public Jogo(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void vender() {
        if(estoque > 0) {
            estoque--;
            System.out.println(nome + " vendido!");
            enviarEmailCliente();
        } else {
            System.out.println("Jogo esgotado!");
        }
    }

    public void enviarEmailCliente() {
        System.out.println("Email enviado sobre a compra do jogo " + nome);
    }

    public void atualizarEstoqueBanco() {
        System.out.println("Estoque do jogo atualizado no banco de dados");
    }
}