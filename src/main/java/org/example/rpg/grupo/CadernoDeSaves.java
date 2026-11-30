package org.example.rpg.grupo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CadernoDeSaves {

    private final Map<String, PontoDeSalvamento> saves = new LinkedHashMap<>();

    public void guardar(String nome, PontoDeSalvamento ponto) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do save e obrigatorio");
        }
        if (ponto == null) {
            throw new IllegalArgumentException("O ponto de salvamento e obrigatorio");
        }
        saves.put(nome, ponto);
    }

    public PontoDeSalvamento carregar(String nome) {
        PontoDeSalvamento ponto = saves.get(nome);
        if (ponto == null) {
            throw new IllegalArgumentException("Nao existe save chamado " + nome);
        }
        return ponto;
    }

    public List<String> nomes() {
        return new ArrayList<>(saves.keySet());
    }

    public int quantidade() {
        return saves.size();
    }
}
