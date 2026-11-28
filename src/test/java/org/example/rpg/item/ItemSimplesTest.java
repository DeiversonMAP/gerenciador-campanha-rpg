package org.example.rpg.item;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ItemSimplesTest {

    @Test
    public void deveGuardarOsDados() {
        ItemSimples corda = new ItemSimples("Corda", 2, 5);
        assertEquals("Corda", corda.getNome());
        assertEquals(2, corda.getPeso());
        assertEquals(5, corda.getValor());
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new ItemSimples(" ", 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new ItemSimples(null, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new ItemSimples("Tocha", -1, 1));
        assertThrows(IllegalArgumentException.class, () -> new ItemSimples("Tocha", 1, -1));
    }
}
