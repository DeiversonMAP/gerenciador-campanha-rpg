package org.example.rpg.combate;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;

public class HistoricoDeAcoes {

    private final Deque<AcaoDeCombate> executadas = new ArrayDeque<>();

    public void executar(AcaoDeCombate acao) {
        if (acao == null) {
            throw new IllegalArgumentException("A acao e obrigatoria");
        }
        acao.executar();
        executadas.push(acao);
    }

    public boolean desfazerUltima() {
        if (executadas.isEmpty()) {
            return false;
        }
        executadas.pop().desfazer();
        return true;
    }

    public Optional<AcaoDeCombate> ultima() {
        return Optional.ofNullable(executadas.peek());
    }

    public int tamanho() {
        return executadas.size();
    }
}
