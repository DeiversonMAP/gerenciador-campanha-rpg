package org.example.rpg.personagem;

public final class EstadoSaudavel implements EstadoDoPersonagem {

    static final EstadoSaudavel INSTANCIA = new EstadoSaudavel();

    private EstadoSaudavel() {
    }

    @Override
    public String getNome() {
        return "saudavel";
    }

    @Override
    public boolean podeAgir() {
        return true;
    }

    @Override
    public int ajustarDanoCausado(int dano) {
        return dano;
    }
}
