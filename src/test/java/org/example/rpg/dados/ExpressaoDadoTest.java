package org.example.rpg.dados;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExpressaoDadoTest {

    @Test
    public void deveSomarAsFacesSorteadas() {
        ExpressaoDado dado = new ExpressaoDado(2, 6);
        assertEquals(9, dado.avaliar(FonteFixa.faces(4, 5)));
    }

    @Test
    public void deveInformarMinimoEMaximo() {
        ExpressaoDado dado = new ExpressaoDado(2, 6);
        assertEquals(2, dado.minimo());
        assertEquals(12, dado.maximo());
    }

    @Test
    public void deveRecusarQuantidadeOuFacesInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> new ExpressaoDado(0, 6));
        assertThrows(IllegalArgumentException.class, () -> new ExpressaoDado(1, 0));
    }

    @Test
    public void deveDescreverEmNotacaoDeDados() {
        assertEquals("2d6", new ExpressaoDado(2, 6).toString());
    }
}
