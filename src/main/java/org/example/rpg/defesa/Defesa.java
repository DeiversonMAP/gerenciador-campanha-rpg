package org.example.rpg.defesa;

import org.example.rpg.regras.Dano;

public abstract class Defesa {

    private Defesa proxima;

    public Defesa encadear(Defesa proxima) {
        if (proxima == null || proxima == this) {
            throw new IllegalArgumentException("Proximo elo invalido");
        }
        this.proxima = proxima;
        return proxima;
    }

    public final Dano absorver(Dano dano) {
        Dano restante = aplicar(dano);
        if (restante.getValor() == 0 || proxima == null) {
            return restante;
        }
        return proxima.absorver(restante);
    }

    protected abstract Dano aplicar(Dano dano);
}
