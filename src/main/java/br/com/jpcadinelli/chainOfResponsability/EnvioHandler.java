package br.com.jpcadinelli.chainOfResponsability;

public class EnvioHandler extends PedidoHandler {
    @Override
    public String processar(Pedido pedido) {
        pedido.setEnviado(true);
        if (proximo != null) {
            return proximo.processar(pedido);
        }
        return "Pedido enviado.";
    }
}
