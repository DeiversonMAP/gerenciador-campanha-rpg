package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EstadoSaudavelTest {

    @Test
    public void deveAgirSemPenalidade() {
        assertTrue(EstadoSaudavel.INSTANCIA.podeAgir());
        assertEquals(6, EstadoSaudavel.INSTANCIA.ajustarDanoCausado(6));
        assertEquals("saudavel", EstadoSaudavel.INSTANCIA.getNome());
    }
}
