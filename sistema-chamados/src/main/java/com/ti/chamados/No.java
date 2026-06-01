package com.ti.chamados;

public class No {
    private Chamado chamado;
    private No proximo;

    public No(Chamado chamado) {
        this.chamado = chamado;
        this.proximo = null;
    }

    public Chamado getChamado() {
        return chamado;
    }

    public No getProximo() {
        return proximo;
    }

    public void setProximo(No proximo) {
        this.proximo = proximo;
    }
}
