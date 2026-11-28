package org.example.rpg.tesouro;

import org.example.rpg.dados.FonteFixa;
import org.example.rpg.item.Mochila;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GeradorDeTesouroDeMasmorraTest {

    private final GeradorDeTesouroDeMasmorra gerador = new GeradorDeTesouroDeMasmorra();

    @Test
    public void deveGerarMoedaGemaOuEspadaFlamejante() {
        Mochila tesouro = gerador.gerar(3, FonteFixa.faces(1, 2, 3));
        assertEquals("Moeda antiga", tesouro.getItens().get(0).getNome());
        assertEquals("Espada curta flamejante", tesouro.getItens().get(1).getNome());
        assertEquals("Gema bruta", tesouro.getItens().get(2).getNome());
    }

    @Test
    public void tesouroDeveSomarOValorDosItens() {
        Mochila tesouro = gerador.gerar(3, FonteFixa.faces(1, 2, 3));
        assertEquals(20 + 250 + 200, tesouro.getValor());
    }

    @Test
    public void deveNomearOTesouro() {
        assertEquals("Tesouro da masmorra", gerador.gerar(1, FonteFixa.faces(1)).getNome());
    }
}
