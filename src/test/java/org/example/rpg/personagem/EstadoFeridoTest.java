package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EstadoFeridoTest {

    @Test
    public void deveAgirComPenalidadeDeUmPonto() {
        assertTrue(EstadoFerido.INSTANCIA.podeAgir());
        assertEquals(5, EstadoFerido.INSTANCIA.ajustarDanoCausado(6));
        assertEquals("ferido", EstadoFerido.INSTANCIA.getNome());
    }

    @Test
    public void penalidadeNaoDeveGerarDanoNegativo() {
        assertEquals(0, EstadoFerido.INSTANCIA.ajustarDanoCausado(0));
    }
}
