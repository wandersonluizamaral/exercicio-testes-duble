package com.exercicio;

public class ProcessadorDeCompra {

    public void processar(Cliente cliente, IConta conta, double valor) {

        if (!cliente.isAtivo()) {
            throw new IllegalStateException("Cliente inativo.");
        }

        if (conta.getSaldo() < valor) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }

        conta.debitar(valor);
    }
}