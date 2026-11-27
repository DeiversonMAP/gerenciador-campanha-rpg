package org.example.rpg.dados;

import java.util.Random;

public class FonteComSemente implements FonteAleatoria {

    private final Random random;

    public FonteComSemente(long semente) {
        this.random = new Random(semente);
    }

    @Override
    public int proximoInteiro(int limite) {
        if (limite <= 0) {
            throw new IllegalArgumentException("O limite deve ser maior que zero");
        }
        return random.nextInt(limite);
    }
}
