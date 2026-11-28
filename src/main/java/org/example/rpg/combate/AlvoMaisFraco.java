package org.example.rpg.combate;

import java.util.List;
import java.util.Optional;

public class AlvoMaisFraco implements EstrategiaDeAlvo {

    @Override
    public Optional<Combatente> escolher(List<Combatente> candidatos) {
        Combatente escolhido = null;
        for (Combatente candidato : candidatos) {
            if (!candidato.podeAgir()) {
                continue;
            }
            if (escolhido == null || candidato.getPontosDeVida() < escolhido.getPontosDeVida()) {
                escolhido = candidato;
            }
        }
        return Optional.ofNullable(escolhido);
    }
}
