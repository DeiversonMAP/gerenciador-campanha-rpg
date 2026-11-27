package org.example.rpg.dados;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FonteFixaTest {

    @Test
    public void deveDevolverAsFacesNaOrdemInformada() {
        FonteFixa fonte = FonteFixa.faces(6, 1, 3);
        assertEquals(5, fonte.proximoInteiro(6));
        assertEquals(0, fonte.proximoInteiro(6));
        assertEquals(2, fonte.proximoInteiro(6));
    }

    @Test
    public void deveRecomecarQuandoASequenciaAcabar() {
        FonteFixa fonte = FonteFixa.faces(2);
        assertEquals(1, fonte.proximoInteiro(6));
        assertEquals(1, fonte.proximoInteiro(6));
    }

    @Test
    public void deveRecusarFaceMaiorQueODado() {
        FonteFixa fonte = FonteFixa.faces(20);
        assertThrows(IllegalStateException.class, () -> fonte.proximoInteiro(6));
    }
}
