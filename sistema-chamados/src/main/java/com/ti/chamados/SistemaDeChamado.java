package com.ti.chamados;

/**
 * Sistema de fila de chamados com suporte a prioridade.
 *
 * Regras:
 *  - Chamados com maior prioridade são atendidos primeiro.
 *  - Chamados com mesma prioridade seguem ordem de chegada (FIFO).
 *  - NÃO utiliza java.util.PriorityQueue.
 *
 * Implementação: lista encadeada ordenada por prioridade (decrescente)
 * com inserção estável (novos nós de mesma prioridade vão após os existentes).
 */
public class SistemaDeChamado {

    private No inicio;
    private No fim;
    private long tamanho;

    public SistemaDeChamado() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    /**
     * Adiciona um chamado na fila respeitando a prioridade.
     * Chamados com maior prioridade ficam na frente.
     * Chamados de mesma prioridade são inseridos após os de mesma prioridade
     * já existentes, preservando a ordem de chegada.
     */
    public void adicionar(Chamado chamado) {
        No novo = new No(chamado);
        tamanho++;

        // Fila vazia
        if (inicio == null) {
            inicio = novo;
            fim = novo;
            return;
        }

        // Novo chamado tem prioridade maior que o primeiro: insere no início
        if (chamado.getPrioridade() > inicio.getChamado().getPrioridade()) {
            novo.setProximo(inicio);
            inicio = novo;
            return;
        }

        // Percorre a lista para encontrar a posição correta (após os de mesma
        // prioridade, antes dos de prioridade menor)
        No atual = inicio;
        while (atual.getProximo() != null
                && atual.getProximo().getChamado().getPrioridade() >= chamado.getPrioridade()) {
            atual = atual.getProximo();
        }

        // Insere após 'atual'
        novo.setProximo(atual.getProximo());
        atual.setProximo(novo);

        // Atualiza fim se o novo nó foi inserido no final
        if (novo.getProximo() == null) {
            fim = novo;
        }
    }

    /**
     * Remove e retorna o próximo chamado a ser atendido (maior prioridade / mais antigo).
     * Retorna null se a fila estiver vazia.
     */
    public Chamado proximo() {
        if (inicio == null) {
            return null;
        }

        No removido = inicio;
        inicio = inicio.getProximo();

        if (inicio == null) {
            fim = null;
        }

        tamanho--;
        return removido.getChamado();
    }

    /**
     * Consulta o próximo chamado sem removê-lo da fila.
     * Retorna null se a fila estiver vazia.
     */
    public Chamado consultarOProximo() {
        if (inicio == null) {
            return null;
        }
        return inicio.getChamado();
    }

    /**
     * Retorna o número de chamados na fila.
     */
    public long tamanho() {
        return tamanho;
    }
}
