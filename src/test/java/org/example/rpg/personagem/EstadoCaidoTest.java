package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class EstadoCaidoTest {

    @Test
    public void naoDeveAgirNemCausarDano() {
        assertFalse(EstadoCaido.INSTANCIA.podeAgir());
        assertEquals(0, EstadoCaido.INSTANCIA.ajustarDanoCausado(9));
        assertEquals("caido", EstadoCaido.INSTANCIA.getNome());
    }
}
