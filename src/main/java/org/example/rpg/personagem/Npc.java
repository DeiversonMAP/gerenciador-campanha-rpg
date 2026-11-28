package org.example.rpg.personagem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Npc implements Prototipo<Npc> {

    private String nome;
    private final String ocupacao;
    private final List<String> falas;

    public Npc(String nome, String ocupacao, List<String> falas) {
        if (ocupacao == null || ocupacao.isBlank()) {
            throw new IllegalArgumentException("A ocupacao do NPC e obrigatoria");
        }
        this.ocupacao = ocupacao;
        this.falas = new ArrayList<>(falas);
        renomear(nome);
    }

    @Override
    public Npc clonar() {
        return new Npc(nome, ocupacao, falas);
    }

    public void renomear(String novoNome) {
        if (novoNome == null || novoNome.isBlank()) {
            throw new IllegalArgumentException("O nome do NPC e obrigatorio");
        }
        this.nome = novoNome.trim();
    }

    public void adicionarFala(String fala) {
        if (fala == null || fala.isBlank()) {
            throw new IllegalArgumentException("A fala nao pode ser vazia");
        }
        falas.add(fala);
    }

    public String getNome() {
        return nome;
    }

    public String getOcupacao() {
        return ocupacao;
    }

    public List<String> getFalas() {
        return Collections.unmodifiableList(falas);
    }
}
