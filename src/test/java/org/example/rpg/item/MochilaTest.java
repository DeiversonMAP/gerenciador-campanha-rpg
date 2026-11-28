package org.example.rpg.item;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MochilaTest {

    private Mochila principal;

    @BeforeEach
    public void preparar() {
        principal = new Mochila("Mochila principal", 20);
    }

    @Test
    public void mochilaVaziaDeveTerPesoEValorZero() {
        assertEquals(0, principal.getPeso());
        assertEquals(0, principal.getValor());
        assertEquals(0, principal.contarItens());
    }

    @Test
    public void deveSomarPesoEValorDosItens() {
        principal.adicionar(new ItemSimples("Corda", 2, 5));
        principal.adicionar(new ItemSimples("Pocao", 1, 50));
        assertEquals(3, principal.getPeso());
        assertEquals(55, principal.getValor());
    }

    @Test
    public void deveSomarOConteudoDeMochilasAninhadas() {
        Mochila bolsaDeHerbalista = new Mochila("Bolsa de herbalista", 5);
        bolsaDeHerbalista.adicionar(new ItemSimples("Erva", 1, 10));
        bolsaDeHerbalista.adicionar(new ItemSimples("Raiz", 1, 8));
        principal.adicionar(bolsaDeHerbalista);
        principal.adicionar(new ItemSimples("Corda", 2, 5));

        assertEquals(4, principal.getPeso());
        assertEquals(23, principal.getValor());
        assertEquals(3, principal.contarItens());
    }

    @Test
    public void deveEncontrarItemDentroDeMochilaAninhada() {
        Mochila bolsa = new Mochila("Bolsa", 5);
        ItemSimples erva = new ItemSimples("Erva", 1, 10);
        bolsa.adicionar(erva);
        principal.adicionar(bolsa);
        assertTrue(principal.contem(erva));
        assertFalse(principal.contem(new ItemSimples("Erva", 1, 10)));
    }

    @Test
    public void deveRecusarItemQueEstoureACapacidade() {
        principal.adicionar(new ItemSimples("Bigorna", 19, 30));
        assertThrows(IllegalStateException.class, () -> principal.adicionar(new ItemSimples("Martelo", 2, 10)));
        assertEquals(1, principal.getItens().size());
    }

    @Test
    public void deveRecusarMochilaDentroDeSiMesmaOuEmCiclo() {
        Mochila bolsa = new Mochila("Bolsa", 5);
        principal.adicionar(bolsa);
        assertThrows(IllegalArgumentException.class, () -> principal.adicionar(principal));
        assertThrows(IllegalArgumentException.class, () -> bolsa.adicionar(principal));
    }

    @Test
    public void deveRemoverItem() {
        ItemSimples corda = new ItemSimples("Corda", 2, 5);
        principal.adicionar(corda);
        assertTrue(principal.remover(corda));
        assertFalse(principal.remover(corda));
        assertEquals(0, principal.getPeso());
    }

    @Test
    public void listaDeItensNaoDeveSerAlteravelPorFora() {
        assertThrows(UnsupportedOperationException.class,
                () -> principal.getItens().add(new ItemSimples("Corda", 1, 1)));
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Mochila("", 5));
        assertThrows(IllegalArgumentException.class, () -> new Mochila("Bolsa", 0));
        assertThrows(IllegalArgumentException.class, () -> principal.adicionar(null));
    }

    @Test
    public void mochilaSemLimiteDeveAceitarMuitoPeso() {
        Mochila tesouro = Mochila.semLimite("Tesouro");
        tesouro.adicionar(new ItemSimples("Estatua", 5000, 1));
        tesouro.adicionar(new ItemSimples("Outra estatua", 5000, 1));
        assertEquals(10000, tesouro.getPeso());
    }
}
