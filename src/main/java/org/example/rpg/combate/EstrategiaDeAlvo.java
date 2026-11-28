package org.example.rpg.combate;

import java.util.List;
import java.util.Optional;

public interface EstrategiaDeAlvo {

    Optional<Combatente> escolher(List<Combatente> candidatos);
}
