package org.example;

import java.util.Scanner;

public class LojaEstranha {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // entidades
        Jogo jogo1 = new Jogo("Super Mario", 150, 5);
        Jogo jogo2 = new Jogo("Zelda", 200, 3);
        Cliente cliente = new Cliente("Lucas", "lucas@email.com");

        // dependências injetadas
        Pagamento pagamento = new PagamentoCartao();
        Notificacao notificacao = new NotificacaoEmail();
        ServicoCompra servicoCompra = new ServicoCompra(pagamento, notificacao);

        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Comprar Super Mario");
            System.out.println("2 - Comprar Zelda");
            System.out.println("3 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1 -> servicoCompra.realizarCompra(cliente, jogo1);
                case 2 -> servicoCompra.realizarCompra(cliente, jogo2);
                case 3 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida, tente novamente!");
            }
        }

        scan.close();
    }
}
