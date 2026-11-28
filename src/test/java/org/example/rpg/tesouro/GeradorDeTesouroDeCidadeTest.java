package org.example.rpg.tesouro;

import org.example.rpg.dados.FonteFixa;
import org.example.rpg.item.Mochila;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GeradorDeTesouroDeCidadeTest {

    private final GeradorDeTesouroDeCidade gerador = new GeradorDeTesouroDeCidade();

    @Test
    public void deveGerarPocaoJoiaOuAdagaAfiada() {
        Mochila tesouro = gerador.gerar(3, FonteFixa.faces(1, 2, 3));
        assertEquals("Pocao de cura", tesouro.getItens().get(0).getNome());
        assertEquals("Joia fina", tesouro.getItens().get(1).getNome());
        assertEquals("Adaga afiada", tesouro.getItens().get(2).getNome());
    }

    @Test
    public void deveNomearOTesouro() {
        assertEquals("Tesouro da cidade", gerador.gerar(1, FonteFixa.faces(1)).getNome());
    }
}
