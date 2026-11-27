package org.example.rpg.dados;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FonteComSementeTest {

    @Test
    public void deveGerarValoresDentroDoLimite() {
        FonteComSemente fonte = new FonteComSemente(42L);
        for (int i = 0; i < 200; i++) {
            int valor = fonte.proximoInteiro(6);
            assertTrue(valor >= 0 && valor < 6);
        }
    }

    @Test
    public void mesmaSementeDeveGerarMesmaSequencia() {
        FonteComSemente a = new FonteComSemente(7L);
        FonteComSemente b = new FonteComSemente(7L);
        for (int i = 0; i < 20; i++) {
            assertEquals(a.proximoInteiro(20), b.proximoInteiro(20));
        }
    }

    @Test
    public void deveRecusarLimiteInvalido() {
        FonteComSemente fonte = new FonteComSemente(1L);
        assertThrows(IllegalArgumentException.class, () -> fonte.proximoInteiro(0));
    }
}
