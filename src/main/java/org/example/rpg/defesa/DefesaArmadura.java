package org.example.rpg.defesa;

import org.example.rpg.regras.Dano;
import org.example.rpg.regras.TipoDeDano;

public class DefesaArmadura extends Defesa {

    private final int reducao;

    public DefesaArmadura(int reducao) {
        if (reducao <= 0) {
            throw new IllegalArgumentException("A reducao deve ser maior que zero");
        }
        this.reducao = reducao;
    }

    @Override
    protected Dano aplicar(Dano dano) {
        if (dano.getTipo() != TipoDeDano.FISICO) {
            return dano;
        }
        return dano.comValor(dano.getValor() - reducao);
    }
}
