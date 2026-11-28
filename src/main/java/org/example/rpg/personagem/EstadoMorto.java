package org.example.rpg.personagem;

public final class EstadoMorto implements EstadoDoPersonagem {

    static final EstadoMorto INSTANCIA = new EstadoMorto();

    private EstadoMorto() {
    }

    @Override
    public String getNome() {
        return "morto";
    }

    @Override
    public boolean podeAgir() {
        return false;
    }

    @Override
    public int ajustarDanoCausado(int dano) {
        return 0;
    }

    @Override
    public int receberDano(Personagem personagem, int dano) {
        return 0;
    }

    @Override
    public int curar(Personagem personagem, int valor) {
        return 0;
    }
}
