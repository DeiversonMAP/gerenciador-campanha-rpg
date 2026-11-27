package org.example.rpg.diario;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiarioDaCampanhaTest {

    private DiarioDaCampanha diario;

    @BeforeEach
    public void preparar() {
        diario = new DiarioDaCampanha();
    }

    @Test
    public void diarioNovoDeveEstarVazio() {
        assertEquals(0, diario.quantidade());
        assertTrue(diario.getEntradas().isEmpty());
    }

    @Test
    public void deveNumerarAsEntradasNaOrdemDeChegada() {
        diario.aoOcorrer(new EventoDeCampanha(TipoDeEvento.RECRUTAMENTO, "Thorin entrou no grupo"));
        diario.aoOcorrer(new EventoDeCampanha(TipoDeEvento.COMBATE, "Thorin atacou o Goblin"));
        assertEquals("1. [RECRUTAMENTO] Thorin entrou no grupo", diario.getEntradas().get(0));
        assertEquals("2. [COMBATE] Thorin atacou o Goblin", diario.getEntradas().get(1));
    }

    @Test
    public void deveFiltrarEventosPorTipo() {
        diario.aoOcorrer(new EventoDeCampanha(TipoDeEvento.COMBATE, "a"));
        diario.aoOcorrer(new EventoDeCampanha(TipoDeEvento.TESOURO, "b"));
        diario.aoOcorrer(new EventoDeCampanha(TipoDeEvento.COMBATE, "c"));
        assertEquals(2, diario.eventosDoTipo(TipoDeEvento.COMBATE).size());
        assertEquals(1, diario.eventosDoTipo(TipoDeEvento.TESOURO).size());
        assertEquals(0, diario.eventosDoTipo(TipoDeEvento.SESSAO).size());
    }

    @Test
    public void naoDeveAlterarAsEntradasPorFora() {
        assertThrows(UnsupportedOperationException.class, () -> diario.getEntradas().add("x"));
    }
}
