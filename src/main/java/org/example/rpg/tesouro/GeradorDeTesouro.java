package org.example.rpg.tesouro;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.item.Item;
import org.example.rpg.item.Mochila;

public abstract class GeradorDeTesouro {

    public final Mochila gerar(int quantidade, FonteAleatoria fonte) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade de itens deve ser maior que zero");
        }
        if (fonte == null) {
            throw new IllegalArgumentException("A fonte aleatoria e obrigatoria");
        }
        Mochila tesouro = Mochila.semLimite(nomeDoTesouro());
        for (int i = 0; i < quantidade; i++) {
            tesouro.adicionar(criarItem(fonte));
        }
        return tesouro;
    }

    protected abstract Item criarItem(FonteAleatoria fonte);

    protected abstract String nomeDoTesouro();
}
