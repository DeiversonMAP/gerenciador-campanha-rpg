package org.example.rpg.item;

import org.example.rpg.dados.FonteAleatoria;

public class ArmaAfiada extends ArmaEncantada {

    private static final int VALOR_POR_PONTO_DE_BONUS = 50;

    private final int bonus;

    public ArmaAfiada(Arma arma, int bonus) {
        super(arma);
        if (bonus <= 0) {
            throw new IllegalArgumentException("O bonus deve ser maior que zero");
        }
        this.bonus = bonus;
    }

    @Override
    public int rolarDano(FonteAleatoria fonte) {
        return super.rolarDano(fonte) + bonus;
    }

    @Override
    public String getDescricaoDoDano() {
        return super.getDescricaoDoDano() + "+" + bonus;
    }

    @Override
    public String getNome() {
        return super.getNome() + " afiada";
    }

    @Override
    public int getValor() {
        return super.getValor() + bonus * VALOR_POR_PONTO_DE_BONUS;
    }
}
