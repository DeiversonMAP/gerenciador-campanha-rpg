package org.example.rpg.dados;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExpressaoSubtracaoTest {

    @Test
    public void deveSubtrairADireitaDaEsquerda() {
        ExpressaoSubtracao conta = new ExpressaoSubtracao(new ExpressaoDado(1, 8), new ExpressaoNumero(2));
        assertEquals(4, conta.avaliar(FonteFixa.faces(6)));
    }

    @Test
    public void deveCalcularLimitesCruzados() {
        ExpressaoSubtracao conta = new ExpressaoSubtracao(new ExpressaoDado(1, 8), new ExpressaoDado(1, 4));
        assertEquals(-3, conta.minimo());
        assertEquals(7, conta.maximo());
    }

    @Test
    public void deveDescreverComOSinalDeMenos() {
        ExpressaoSubtracao conta = new ExpressaoSubtracao(new ExpressaoDado(1, 8), new ExpressaoNumero(2));
        assertEquals("1d8-2", conta.toString());
    }
}
