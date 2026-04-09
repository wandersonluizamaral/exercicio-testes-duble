package com.exercicio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProcessadorDeCompraTest {

    @Mock
    private IConta conta;

    @Mock
    private IRegistradora registradora;

    @Test
    void clienteInativo_lancaIllegalStateException() {
        Cliente cliente = new Cliente(false);
        ProcessadorDeCompra processador = new ProcessadorDeCompra();

        assertThrows(IllegalStateException.class, () -> {
            processador.processar(cliente, conta, 100.0);
        });
    }

    @Test
    void saldoInsuficiente_lancaIllegalArgumentException() {
        Cliente cliente = new Cliente(true);
        when(conta.getSaldo()).thenReturn(50.0);
        ProcessadorDeCompra processador = new ProcessadorDeCompra();

        assertThrows(IllegalArgumentException.class, () -> {
            processador.processar(cliente, conta, 100.0);
        });
    }

    @Test
    void compraValida_debitaValorDaConta() {
        Cliente cliente = new Cliente(true);
        when(conta.getSaldo()).thenReturn(200.0);
        ProcessadorDeCompra processador = new ProcessadorDeCompra();

        processador.processar(cliente, conta, 100.0);

        verify(conta).debitar(100.0);
    }

    @Test
    void compraValida_registraOperacao() {
        Cliente cliente = new Cliente(true);
        when(conta.getSaldo()).thenReturn(200.0);
        ProcessadorDeCompra processador = new ProcessadorDeCompra();

        processador.processar(cliente, conta, 100.0);

        verify(registradora, never()).registrar(any(), anyDouble());
    }
}