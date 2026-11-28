package org.example.rpg.monstro;

import org.example.rpg.regras.TipoDeDano;

import java.util.HashMap;
import java.util.Map;

public class CatalogoDeMonstros {

    private final Map<String, TipoDeMonstro> tiposCriados = new HashMap<>();

    public TipoDeMonstro obter(String especie) {
        String chave = especie == null ? "" : especie.trim().toLowerCase();
        TipoDeMonstro tipo = tiposCriados.get(chave);
        if (tipo == null) {
            tipo = criar(chave);
            tiposCriados.put(chave, tipo);
        }
        return tipo;
    }

    public int totalDeTiposCriados() {
        return tiposCriados.size();
    }

    private TipoDeMonstro criar(String chave) {
        switch (chave) {
            case "goblin":
                return new TipoDeMonstro("Goblin", 7, "1d6", TipoDeDano.FISICO, 25);
            case "esqueleto":
                return new TipoDeMonstro("Esqueleto", 10, "1d6", TipoDeDano.FISICO, 30);
            case "orc":
                return new TipoDeMonstro("Orc", 15, "1d8+2", TipoDeDano.FISICO, 50);
            case "dragao":
                return new TipoDeMonstro("Dragao", 60, "2d10+4", TipoDeDano.FOGO, 500);
            default:
                throw new IllegalArgumentException("Especie de monstro desconhecida: " + chave);
        }
    }
}
