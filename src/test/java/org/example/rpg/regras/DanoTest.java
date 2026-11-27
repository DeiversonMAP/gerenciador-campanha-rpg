package org.example.rpg.regras;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DanoTest {

    @Test
    public void deveGuardarValorETipo() {
        Dano dano = new Dano(7, TipoDeDano.FOGO);
        assertEquals(7, dano.getValor());
        assertEquals(TipoDeDano.FOGO, dano.getTipo());
    }

    @Test
    public void deveRecusarValorNegativoOuTipoNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Dano(-1, TipoDeDano.FISICO));
        assertThrows(IllegalArgumentException.class, () -> new Dano(1, null));
    }

    @Test
    public void comValorDeveManterOTipoEImpedirNegativo() {
        Dano dano = new Dano(7, TipoDeDano.FOGO);
        assertEquals(new Dano(3, TipoDeDano.FOGO), dano.comValor(3));
        assertEquals(0, dano.comValor(-4).getValor());
    }

    @Test
    public void doisDanosIguaisDevemSerEquivalentes() {
        assertEquals(new Dano(2, TipoDeDano.VENENO), new Dano(2, TipoDeDano.VENENO));
        assertEquals(new Dano(2, TipoDeDano.VENENO).hashCode(), new Dano(2, TipoDeDano.VENENO).hashCode());
        assertFalse(new Dano(2, TipoDeDano.VENENO).equals(new Dano(2, TipoDeDano.FOGO)));
    }

    @Test
    public void deveDescreverOQueCausa() {
        assertEquals("4 de dano fisico", new Dano(4, TipoDeDano.FISICO).toString());
    }
}
