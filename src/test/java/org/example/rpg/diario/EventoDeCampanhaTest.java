package org.example.rpg.diario;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EventoDeCampanhaTest {

    @Test
    public void deveGuardarTipoEDescricao() {
        EventoDeCampanha evento = new EventoDeCampanha(TipoDeEvento.COMBATE, "Thorin atacou");
        assertEquals(TipoDeEvento.COMBATE, evento.getTipo());
        assertEquals("Thorin atacou", evento.getDescricao());
        assertEquals("[COMBATE] Thorin atacou", evento.toString());
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new EventoDeCampanha(null, "x"));
        assertThrows(IllegalArgumentException.class, () -> new EventoDeCampanha(TipoDeEvento.SESSAO, " "));
    }
}
