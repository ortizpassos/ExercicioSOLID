package org.example;

public class NotificacaoEmail implements Notificacao {
    @Override
    public void enviar(Cliente cliente, String mensagem) {
        System.out.println("Email enviado para " + cliente.getEmail() + ": " + mensagem);
    }
}
