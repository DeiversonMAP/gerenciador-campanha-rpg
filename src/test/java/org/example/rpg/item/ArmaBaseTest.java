package org.example.rpg.item;

import org.example.rpg.dados.FonteFixa;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArmaBaseTest {

    @Test
    public void deveRolarODanoDescritoNaExpressao() {
        ArmaBase espada = new ArmaBase("Espada longa", "1d8+2", 3, 150);
        assertEquals(9, espada.rolarDano(FonteFixa.faces(7)));
    }

    @Test
    public void deveInformarDadosDaArma() {
        ArmaBase espada = new ArmaBase("Espada longa", "1d8+2", 3, 150);
        assertEquals("Espada longa", espada.getNome());
        assertEquals(3, espada.getPeso());
        assertEquals(150, espada.getValor());
        assertEquals("1d8+2", espada.getDescricaoDoDano());
        assertEquals(TipoDeDano.FISICO, espada.getTipoDeDano());
    }

    @Test
    public void deveRecusarExpressaoOuDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new ArmaBase("Espada", "oito", 3, 10));
        assertThrows(IllegalArgumentException.class, () -> new ArmaBase(" ", "1d8", 3, 10));
        assertThrows(IllegalArgumentException.class, () -> new ArmaBase("Espada", "1d8", -3, 10));
    }

    @Test
    public void devePoderSerGuardadaEmMochila() {
        Mochila mochila = new Mochila("Mochila", 10);
        mochila.adicionar(new ArmaBase("Adaga", "1d4", 1, 20));
        assertEquals(20, mochila.getValor());
    }
}
