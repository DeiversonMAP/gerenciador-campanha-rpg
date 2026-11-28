package org.example.rpg.combate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LadoTest {

    @Test
    public void deveDevolverOLadoOposto() {
        assertEquals(Lado.MONSTROS, Lado.HEROIS.oposto());
        assertEquals(Lado.HEROIS, Lado.MONSTROS.oposto());
    }
}
