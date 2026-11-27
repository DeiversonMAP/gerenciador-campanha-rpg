package org.example.rpg.dados;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExpressaoNumeroTest {

    @Test
    public void deveAvaliarParaOProprioValor() {
        ExpressaoNumero numero = new ExpressaoNumero(3);
        assertEquals(3, numero.avaliar(FonteFixa.faces(1)));
        assertEquals(3, numero.minimo());
        assertEquals(3, numero.maximo());
    }
}
