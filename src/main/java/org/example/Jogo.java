package org.example;

import java.util.Objects;

public class Jogo {
    private  String nome;
    private  double preco;
    private int estoque;

    public Jogo(String nome, double preco, int estoque) {
        this.nome = Objects.requireNonNull(nome, "nome é obrigatório");
        if (nome.isBlank()) throw new IllegalArgumentException("nome não pode ser vazio");
        if (preco < 0) throw new IllegalArgumentException("preço não pode ser negativo");
        if (estoque < 0) throw new IllegalArgumentException("estoque não pode ser negativo");
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome()   { return nome; }
    public double getPreco()  { return preco; }
    public int getEstoque()   { return estoque; }

    public boolean possuiEstoque() { return estoque > 0; }

    /** regra de domínio: reduzir estoque de 1 unidade */
    public void debitarUmaUnidade() {
        if (!possuiEstoque()) {
            throw new IllegalStateException("Jogo esgotado");
        }
        estoque--;
    }
}
