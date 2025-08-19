package org.example;

public class PagamentoCartao implements Pagamento {
    @Override
    public void processar(Cliente cliente, double valor) {
        System.out.println("Pagamento no cartão de R$" + valor + " processado para " + cliente.getNome());
    }
}
