package org.example.rpg.defesa;

import org.example.rpg.regras.Dano;

public class DefesaEscudo extends Defesa {

    private final int bloqueio;

    public DefesaEscudo(int bloqueio) {
        if (bloqueio <= 0) {
            throw new IllegalArgumentException("O bloqueio deve ser maior que zero");
        }
        this.bloqueio = bloqueio;
    }

    @Override
    protected Dano aplicar(Dano dano) {
        return dano.comValor(dano.getValor() - bloqueio);
    }
}
