package org.example.rpg.combate;

import org.example.rpg.dados.FonteAleatoria;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlvoAleatorio implements EstrategiaDeAlvo {

    private final FonteAleatoria fonte;

    public AlvoAleatorio(FonteAleatoria fonte) {
        if (fonte == null) {
            throw new IllegalArgumentException("A fonte aleatoria e obrigatoria");
        }
        this.fonte = fonte;
    }

    @Override
    public Optional<Combatente> escolher(List<Combatente> candidatos) {
        List<Combatente> ativos = new ArrayList<>();
        for (Combatente candidato : candidatos) {
            if (candidato.podeAgir()) {
                ativos.add(candidato);
            }
        }
        if (ativos.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(ativos.get(fonte.proximoInteiro(ativos.size())));
    }
}