package org.example.rpg.defesa;

import org.example.rpg.regras.Dano;
import org.example.rpg.regras.TipoDeDano;

public class DefesaResistencia extends Defesa {

    private final TipoDeDano tipoResistido;

    public DefesaResistencia(TipoDeDano tipoResistido) {
        if (tipoResistido == null) {
            throw new IllegalArgumentException("O tipo resistido e obrigatorio");
        }
        this.tipoResistido = tipoResistido;
    }

    @Override
    protected Dano aplicar(Dano dano) {
        if (dano.getTipo() != tipoResistido) {
            return dano;
        }
        return dano.comValor(dano.getValor() / 2);
    }
}