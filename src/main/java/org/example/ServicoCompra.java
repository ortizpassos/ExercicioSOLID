package org.example;

public class ServicoCompra {
    private final Pagamento pagamento;
    private final Notificacao notificacao;

    public ServicoCompra(Pagamento pagamento, Notificacao notificacao) {
        this.pagamento = pagamento;
        this.notificacao = notificacao;
    }

    public void realizarCompra(Cliente cliente, Jogo jogo) {
        if (!jogo.possuiEstoque()) {
            System.out.println("Não foi possível comprar: estoque esgotado de " + jogo.getNome());
            return;
        }

        jogo.debitarUmaUnidade();
        pagamento.processar(cliente, jogo.getPreco());
        notificacao.enviar(cliente, "Sua compra do jogo " + jogo.getNome() + " foi confirmada!");
    }
}
