package org.example.rpg.item;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.regras.TipoDeDano;

public abstract class ArmaEncantada implements Arma {

    private final Arma arma;

    protected ArmaEncantada(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("A arma a encantar e obrigatoria");
        }
        this.arma = arma;
    }

    @Override
    public int rolarDano(FonteAleatoria fonte) {
        return arma.rolarDano(fonte);
    }

    @Override
    public TipoDeDano getTipoDeDano() {
        return arma.getTipoDeDano();
    }

    @Override
    public String getDescricaoDoDano() {
        return arma.getDescricaoDoDano();
    }

    @Override
    public String getNome() {
        return arma.getNome();
    }

    @Override
    public int getPeso() {
        return arma.getPeso();
    }

    @Override
    public int getValor() {
        return arma.getValor();
    }
}
