package br.com.jpcadinelli.chainOfResponsability;

public abstract class PedidoHandler {
    protected PedidoHandler proximo;

    public PedidoHandler definirProximo(PedidoHandler proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract String processar(Pedido pedido);
}
