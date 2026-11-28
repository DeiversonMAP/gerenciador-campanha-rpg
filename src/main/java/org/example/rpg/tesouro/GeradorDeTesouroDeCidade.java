package org.example.rpg.tesouro;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.item.ArmaAfiada;
import org.example.rpg.item.ArmaBase;
import org.example.rpg.item.Item;
import org.example.rpg.item.ItemSimples;

public class GeradorDeTesouroDeCidade extends GeradorDeTesouro {

    @Override
    protected Item criarItem(FonteAleatoria fonte) {
        switch (fonte.proximoInteiro(3)) {
            case 0:
                return new ItemSimples("Pocao de cura", 1, 50);
            case 1:
                return new ItemSimples("Joia fina", 1, 300);
            default:
                return new ArmaAfiada(new ArmaBase("Adaga", "1d4", 1, 20), 1);
        }
    }

    @Override
    protected String nomeDoTesouro() {
        return "Tesouro da cidade";
    }
}