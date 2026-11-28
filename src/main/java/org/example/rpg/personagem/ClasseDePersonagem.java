package org.example.rpg.personagem;

public enum ClasseDePersonagem {
    GUERREIRO(14, 10, 14),
    MAGO(8, 12, 10),
    LADINO(10, 14, 10);

    private final int forcaInicial;
    private final int destrezaInicial;
    private final int constituicaoInicial;

    ClasseDePersonagem(int forcaInicial, int destrezaInicial, int constituicaoInicial) {
        this.forcaInicial = forcaInicial;
        this.destrezaInicial = destrezaInicial;
        this.constituicaoInicial = constituicaoInicial;
    }

    public int getForcaInicial() {
        return forcaInicial;
    }

    public int getDestrezaInicial() {
        return destrezaInicial;
    }

    public int getConstituicaoInicial() {
        return constituicaoInicial;
    }
}
