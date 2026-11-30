package org.example.rpg.personagem;

public final class EstadoCaido implements EstadoDoPersonagem {

    static final EstadoCaido INSTANCIA = new EstadoCaido();

    private EstadoCaido() {
    }

    @Override
    public String getNome() {
        return "caido";
    }

    @Override
    public boolean podeAgir() {
        return false;
    }

    @Override
    public int ajustarDanoCausado(int dano) {
        return 0;
    }
}
