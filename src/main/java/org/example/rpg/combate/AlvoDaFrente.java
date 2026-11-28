package org.example.rpg.combate;

import java.util.List;
import java.util.Optional;

public class AlvoDaFrente implements EstrategiaDeAlvo {

    @Override
    public Optional<Combatente> escolher(List<Combatente> candidatos) {
        for (Combatente candidato : candidatos) {
            if (candidato.podeAgir()) {
                return Optional.of(candidato);
            }
        }
        return Optional.empty();
    }
}
