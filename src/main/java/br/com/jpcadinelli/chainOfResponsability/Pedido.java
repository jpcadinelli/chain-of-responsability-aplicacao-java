package br.com.jpcadinelli.chainOfResponsability;

public class Pedido {
    private boolean estoqueDisponivel;
    private boolean pagamentoAprovado;
    private boolean enviado;
    private boolean entregue;

    public Pedido(boolean estoqueDisponivel, boolean pagamentoAprovado) {
        this.estoqueDisponivel = estoqueDisponivel;
        this.pagamentoAprovado = pagamentoAprovado;
    }

    public boolean isEstoqueDisponivel() {
        return estoqueDisponivel;
    }

    public boolean isPagamentoAprovado() {
        return pagamentoAprovado;
    }

    public boolean isEnviado() {
        return enviado;
    }

    public void setEnviado(boolean enviado) {
        this.enviado = enviado;
    }

    public boolean isEntregue() {
        return entregue;
    }

    public void setEntregue(boolean entregue) {
        this.entregue = entregue;
    }
}
