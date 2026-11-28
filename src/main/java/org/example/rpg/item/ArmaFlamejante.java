package org.example.rpg.item;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.regras.TipoDeDano;

public class ArmaFlamejante extends ArmaEncantada {

    private static final int FACES_DO_FOGO = 4;
    private static final int VALOR_DO_ENCANTAMENTO = 100;

    public ArmaFlamejante(Arma arma) {
        super(arma);
    }

    @Override
    public int rolarDano(FonteAleatoria fonte) {
        int danoBase = super.rolarDano(fonte);
        return danoBase + 1 + fonte.proximoInteiro(FACES_DO_FOGO);
    }

    @Override
    public TipoDeDano getTipoDeDano() {
        return TipoDeDano.FOGO;
    }

    @Override
    public String getDescricaoDoDano() {
        return super.getDescricaoDoDano() + "+1d4";
    }

    @Override
    public String getNome() {
        return super.getNome() + " flamejante";
    }

    @Override
    public int getValor() {
        return super.getValor() + VALOR_DO_ENCANTAMENTO;
    }
}
