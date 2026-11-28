package org.example.rpg.tesouro;

import org.example.rpg.dados.FonteFixa;
import org.example.rpg.item.Mochila;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GeradorDeTesouroDeFlorestaTest {

    private final GeradorDeTesouroDeFloresta gerador = new GeradorDeTesouroDeFloresta();

    @Test
    public void deveGerarErvaArcoOuPele() {
        Mochila tesouro = gerador.gerar(3, FonteFixa.faces(1, 2, 3));
        assertEquals("Erva medicinal", tesouro.getItens().get(0).getNome());
        assertEquals("Arco curto", tesouro.getItens().get(1).getNome());
        assertEquals("Pele de lobo", tesouro.getItens().get(2).getNome());
    }

    @Test
    public void deveNomearOTesouro() {
        assertEquals("Tesouro da floresta", gerador.gerar(1, FonteFixa.faces(1)).getNome());
    }
}
