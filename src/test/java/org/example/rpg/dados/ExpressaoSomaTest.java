package org.example.rpg.dados;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExpressaoSomaTest {

    @Test
    public void deveSomarAsDuasExpressoes() {
        ExpressaoSoma soma = new ExpressaoSoma(new ExpressaoDado(1, 6), new ExpressaoNumero(3));
        assertEquals(7, soma.avaliar(FonteFixa.faces(4)));
    }

    @Test
    public void deveSomarOsLimites() {
        ExpressaoSoma soma = new ExpressaoSoma(new ExpressaoDado(2, 6), new ExpressaoNumero(3));
        assertEquals(5, soma.minimo());
        assertEquals(15, soma.maximo());
    }

    @Test
    public void deveDescreverComOSinalDeMais() {
        ExpressaoSoma soma = new ExpressaoSoma(new ExpressaoDado(2, 6), new ExpressaoNumero(3));
        assertEquals("2d6+3", soma.toString());
    }
}
