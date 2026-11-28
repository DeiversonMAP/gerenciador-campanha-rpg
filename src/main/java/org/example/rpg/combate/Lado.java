package org.example.rpg.combate;

public enum Lado {
    HEROIS,
    MONSTROS;

    public Lado oposto() {
        return this == HEROIS ? MONSTROS : HEROIS;
    }
}