package br.com.jpcadinelli.chainOfResponsability;

public class VerificacaoEstoqueHandler extends PedidoHandler {
    @Override
    public String processar(Pedido pedido) {
        if (!pedido.isEstoqueDisponivel()) {
            return "Falha: produto fora de estoque.";
        }
        if (proximo != null) {
            return proximo.processar(pedido);
        }
        return "Estoque verificado com sucesso.";
    }
}
