package org.example.rpg.tesouro;

import org.example.rpg.dados.FonteFixa;
import org.example.rpg.item.Mochila;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GeradorDeTesouroTest {

    @Test
    public void deveGerarAQuantidadePedidaDentroDeUmaMochila() {
        Mochila tesouro = new GeradorDeTesouroDeMasmorra().gerar(4, FonteFixa.faces(1, 2, 3, 1));
        assertEquals(4, tesouro.contarItens());
    }

    @Test
    public void deveRecusarQuantidadeOuFonteInvalida() {
        GeradorDeTesouro gerador = new GeradorDeTesouroDeCidade();
        assertThrows(IllegalArgumentException.class, () -> gerador.gerar(0, FonteFixa.faces(1)));
        assertThrows(IllegalArgumentException.class, () -> gerador.gerar(1, null));
    }

    @Test
    public void ambientesDiferentesDevemProduzirTesourosDiferentes() {
        Mochila masmorra = new GeradorDeTesouroDeMasmorra().gerar(1, FonteFixa.faces(1));
        Mochila floresta = new GeradorDeTesouroDeFloresta().gerar(1, FonteFixa.faces(1));
        assertFalse(masmorra.getItens().get(0).getNome().equals(floresta.getItens().get(0).getNome()));
    }
}
