package org.example.rpg.tesouro;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.item.ArmaBase;
import org.example.rpg.item.Item;
import org.example.rpg.item.ItemSimples;

public class GeradorDeTesouroDeFloresta extends GeradorDeTesouro {

    @Override
    protected Item criarItem(FonteAleatoria fonte) {
        switch (fonte.proximoInteiro(3)) {
            case 0:
                return new ItemSimples("Erva medicinal", 1, 15);
            case 1:
                return new ArmaBase("Arco curto", "1d6", 2, 75);
            default:
                return new ItemSimples("Pele de lobo", 3, 30);
        }
    }

    @Override
    protected String nomeDoTesouro() {
        return "Tesouro da floresta";
    }
}