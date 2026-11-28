package org.example.rpg.personagem;

import java.util.HashMap;
import java.util.Map;

public class CatalogoDeNpcs {

    private final Map<String, Npc> modelos = new HashMap<>();

    public void registrar(String chave, Npc modelo) {
        if (modelo == null) {
            throw new IllegalArgumentException("O modelo e obrigatorio");
        }
        modelos.put(normalizar(chave), modelo.clonar());
    }

    public Npc criar(String chave, String nome) {
        Npc modelo = modelos.get(normalizar(chave));
        if (modelo == null) {
            throw new IllegalArgumentException("Nao existe modelo de NPC chamado " + chave);
        }
        Npc copia = modelo.clonar();
        copia.renomear(nome);
        return copia;
    }

    public boolean possui(String chave) {
        return modelos.containsKey(normalizar(chave));
    }

    private String normalizar(String chave) {
        if (chave == null || chave.isBlank()) {
            throw new IllegalArgumentException("A chave do modelo e obrigatoria");
        }
        return chave.trim().toLowerCase();
    }
}
