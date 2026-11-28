package org.example.rpg.grupo;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class PontoDeSalvamento {

    private final String rotulo;
    private final Map<String, Integer> vidaPorMembro;

    PontoDeSalvamento(String rotulo, Map<String, Integer> vidaPorMembro) {
        this.rotulo = rotulo;
        this.vidaPorMembro = new HashMap<>(vidaPorMembro);
    }

    public String getRotulo() {
        return rotulo;
    }

    Set<String> nomesSalvos() {
        return Collections.unmodifiableSet(vidaPorMembro.keySet());
    }

    Integer vidaDe(String nome) {
        return vidaPorMembro.get(nome);
    }
}
