package org.example.rpg.item;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.regras.TipoDeDano;

public interface Arma extends Item {

    int rolarDano(FonteAleatoria fonte);

    TipoDeDano getTipoDeDano();

    String getDescricaoDoDano();
}
