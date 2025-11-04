package br.com.jpcadinelli.chainOfResponsability;


public class VerificacaoPagamentoHandler extends PedidoHandler {
    @Override
    public String processar(Pedido pedido) {
        if (!pedido.isPagamentoAprovado()) {
            return "Falha: pagamento não aprovado.";
        }
        if (proximo != null) {
            return proximo.processar(pedido);
        }
        return "Pagamento aprovado com sucesso.";
    }
}
