package com.ti.chamados;

public class Main {

    public static void main(String[] args) {
        SistemaDeChamado sistema = new SistemaDeChamado();

        System.out.println("=== Sistema de Fila de Chamados - TI ===\n");

        // Adicionando chamados com diferentes prioridades
        sistema.adicionar(new Chamado(2, "Impressora sem papel"));
        sistema.adicionar(new Chamado(5, "Servidor fora do ar"));
        sistema.adicionar(new Chamado(3, "Email não funciona"));
        sistema.adicionar(new Chamado(5, "Banco de dados corrompido"));  // mesma prioridade, deve vir após o anterior
        sistema.adicionar(new Chamado(1, "Trocar mouse"));
        sistema.adicionar(new Chamado(3, "VPN não conecta"));             // mesma prioridade que "Email não funciona"
        sistema.adicionar(new Chamado(4, "Computador lento"));

        System.out.println("Chamados adicionados. Total na fila: " + sistema.tamanho());
        System.out.println("Próximo a ser atendido (consulta): " + sistema.consultarOProximo());
        System.out.println();

        System.out.println("--- Atendendo chamados em ordem de prioridade ---");
        while (sistema.tamanho() > 0) {
            Chamado atendido = sistema.proximo();
            System.out.println("Atendendo: " + atendido);
        }

        System.out.println("\nFila vazia. Tamanho: " + sistema.tamanho());
        System.out.println("Próximo (fila vazia): " + sistema.proximo());

        System.out.println("\n=== Teste de ordem de chegada com mesma prioridade ===");
        SistemaDeChamado sistema2 = new SistemaDeChamado();
        sistema2.adicionar(new Chamado(3, "Primeiro chamado prioridade 3"));
        sistema2.adicionar(new Chamado(3, "Segundo chamado prioridade 3"));
        sistema2.adicionar(new Chamado(3, "Terceiro chamado prioridade 3"));

        System.out.println("Esperado: Primeiro -> Segundo -> Terceiro");
        System.out.println("Obtido:");
        while (sistema2.tamanho() > 0) {
            System.out.println("  " + sistema2.proximo());
        }
    }
}
