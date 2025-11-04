package br.com.jpcadinelli.chainOfResponsability;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoChainTest {

    private PedidoHandler construirCadeia() {
        PedidoHandler estoque = new VerificacaoEstoqueHandler();
        PedidoHandler pagamento = new VerificacaoPagamentoHandler();
        PedidoHandler envio = new EnvioHandler();
        PedidoHandler entrega = new EntregaHandler();

        estoque.definirProximo(pagamento)
                .definirProximo(envio)
                .definirProximo(entrega);

        return estoque;
    }

    @Test
    public void testProcessamentoCompleto() {
        Pedido pedido = new Pedido(true, true);
        PedidoHandler cadeia = construirCadeia();

        String resultado = cadeia.processar(pedido);

        assertEquals("Pedido entregue com sucesso.", resultado);
        assertTrue(pedido.isEnviado());
        assertTrue(pedido.isEntregue());
    }

    @Test
    public void testFalhaEstoque() {
        Pedido pedido = new Pedido(false, true);
        PedidoHandler cadeia = construirCadeia();

        String resultado = cadeia.processar(pedido);

        assertEquals("Falha: produto fora de estoque.", resultado);
        assertFalse(pedido.isEnviado());
    }

    @Test
    public void testFalhaPagamento() {
        Pedido pedido = new Pedido(true, false);
        PedidoHandler cadeia = construirCadeia();

        String resultado = cadeia.processar(pedido);

        assertEquals("Falha: pagamento não aprovado.", resultado);
        assertFalse(pedido.isEnviado());
    }
}
