package org.example.rpg.grupo;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PontoDeSalvamentoTest {

    @Test
    public void deveGuardarRotuloEVidaDeCadaMembro() {
        Map<String, Integer> vidas = new HashMap<>();
        vidas.put("Thorin", 9);
        PontoDeSalvamento ponto = new PontoDeSalvamento("Taverna", vidas);
        assertEquals("Taverna", ponto.getRotulo());
        assertEquals(9, ponto.vidaDe("Thorin").intValue());
        assertNull(ponto.vidaDe("Lia"));
        assertTrue(ponto.nomesSalvos().contains("Thorin"));
    }

    @Test
    public void deveCopiarOsDadosRecebidos() {
        Map<String, Integer> vidas = new HashMap<>();
        vidas.put("Thorin", 9);
        PontoDeSalvamento ponto = new PontoDeSalvamento("Taverna", vidas);
        vidas.put("Thorin", 1);
        assertEquals(9, ponto.vidaDe("Thorin").intValue());
    }
}
