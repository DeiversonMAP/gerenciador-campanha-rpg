package org.example.rpg.tesouro;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.item.ArmaBase;
import org.example.rpg.item.ArmaFlamejante;
import org.example.rpg.item.Item;
import org.example.rpg.item.ItemSimples;

public class GeradorDeTesouroDeMasmorra extends GeradorDeTesouro {

    @Override
    protected Item criarItem(FonteAleatoria fonte) {
        switch (fonte.proximoInteiro(3)) {
            case 0:
                return new ItemSimples("Moeda antiga", 1, 20);
            case 1:
                return new ArmaFlamejante(new ArmaBase("Espada curta", "1d6", 3, 150));
            default:
                return new ItemSimples("Gema bruta", 1, 200);
        }
    }

    @Override
    protected String nomeDoTesouro() {
        return "Tesouro da masmorra";
    }
}