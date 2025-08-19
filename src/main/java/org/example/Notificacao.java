package org.example;

/** ISP + DIP → abstração para qualquer tipo de notificação */
public interface Notificacao {
    void enviar(Cliente cliente, String mensagem);
}
