package org.example.rpg.grupo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CadernoDeSavesTest {

    private CadernoDeSaves caderno;
    private PontoDeSalvamento ponto;

    @BeforeEach
    public void preparar() {
        caderno = new CadernoDeSaves();
        ponto = new PontoDeSalvamento("Taverna", new HashMap<>());
    }

    @Test
    public void deveGuardarECarregarPorNome() {
        caderno.guardar("sessao-1", ponto);
        assertSame(ponto, caderno.carregar("sessao-1"));
        assertEquals(1, caderno.quantidade());
    }

    @Test
    public void guardarComOMesmoNomeDeveSubstituir() {
        PontoDeSalvamento novo = new PontoDeSalvamento("Torre", new HashMap<>());
        caderno.guardar("sessao-1", ponto);
        caderno.guardar("sessao-1", novo);
        assertSame(novo, caderno.carregar("sessao-1"));
        assertEquals(1, caderno.quantidade());
    }

    @Test
    public void deveListarOsNomesNaOrdemDeCriacao() {
        caderno.guardar("b", ponto);
        caderno.guardar("a", ponto);
        assertEquals("b", caderno.nomes().get(0));
        assertEquals("a", caderno.nomes().get(1));
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> caderno.carregar("nao-existe"));
        assertThrows(IllegalArgumentException.class, () -> caderno.guardar(" ", ponto));
        assertThrows(IllegalArgumentException.class, () -> caderno.guardar("x", null));
    }
}
