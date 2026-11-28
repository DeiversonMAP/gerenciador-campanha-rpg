package org.example.rpg.grupo;

import org.example.rpg.personagem.Personagem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grupo {

    private final List<Personagem> membros = new ArrayList<>();

    public void adicionar(Personagem personagem) {
        if (personagem == null) {
            throw new IllegalArgumentException("O personagem e obrigatorio");
        }
        for (Personagem membro : membros) {
            if (membro.getNome().equals(personagem.getNome())) {
                throw new IllegalArgumentException("Ja existe um membro chamado " + personagem.getNome());
            }
        }
        membros.add(personagem);
    }

    public List<Personagem> getMembros() {
        return Collections.unmodifiableList(membros);
    }

    public List<Personagem> membrosAtivos() {
        List<Personagem> ativos = new ArrayList<>();
        for (Personagem membro : membros) {
            if (membro.podeAgir()) {
                ativos.add(membro);
            }
        }
        return ativos;
    }

    public boolean temMembroAtivo() {
        return !membrosAtivos().isEmpty();
    }

    public PontoDeSalvamento salvar(String rotulo) {
        if (rotulo == null || rotulo.isBlank()) {
            throw new IllegalArgumentException("O rotulo do salvamento e obrigatorio");
        }
        Map<String, Integer> vidas = new HashMap<>();
        for (Personagem membro : membros) {
            vidas.put(membro.getNome(), membro.getPontosDeVida());
        }
        return new PontoDeSalvamento(rotulo, vidas);
    }

    public void restaurar(PontoDeSalvamento ponto) {
        if (ponto == null) {
            throw new IllegalArgumentException("O ponto de salvamento e obrigatorio");
        }
        for (Personagem membro : membros) {
            if (ponto.vidaDe(membro.getNome()) == null) {
                throw new IllegalStateException(
                        "O salvamento \"" + ponto.getRotulo() + "\" nao conhece " + membro.getNome());
            }
        }
        for (Personagem membro : membros) {
            membro.restaurarPontosDeVida(ponto.vidaDe(membro.getNome()));
        }
    }
}
