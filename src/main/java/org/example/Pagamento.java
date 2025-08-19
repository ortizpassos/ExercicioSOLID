package org.example;

/** ISP + DIP → abstração para qualquer tipo de pagamento */
public interface Pagamento {
    void processar(Cliente cliente, double valor);
}
