package org.example.rpg.personagem;

public final class EstadoFerido implements EstadoDoPersonagem {

    static final EstadoFerido INSTANCIA = new EstadoFerido();

    private static final int PENALIDADE = 1;

    private EstadoFerido() {
    }

    @Override
    public String getNome() {
        return "ferido";
    }

    @Override
    public boolean podeAgir() {
        return true;
    }

    @Override
    public int ajustarDanoCausado(int dano) {
        return Math.max(0, dano - PENALIDADE);
    }
}
