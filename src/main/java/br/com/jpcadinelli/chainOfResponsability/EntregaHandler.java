package br.com.jpcadinelli.chainOfResponsability;

public class EntregaHandler extends PedidoHandler {
    @Override
    public String processar(Pedido pedido) {
        pedido.setEntregue(true);
        return "Pedido entregue com sucesso.";
    }
}
