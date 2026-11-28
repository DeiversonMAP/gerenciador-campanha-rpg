package org.example.rpg.monstro;

import org.example.rpg.dados.FonteFixa;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TipoDeMonstroTest {

    @Test
    public void deveExporOsDadosDaEspecie() {
        TipoDeMonstro orc = new TipoDeMonstro("Orc", 15, "1d8+2", TipoDeDano.FISICO, 50);
        assertEquals("Orc", orc.getNome());
        assertEquals(15, orc.getPontosDeVida());
        assertEquals(TipoDeDano.FISICO, orc.getTipoDeDano());
        assertEquals(50, orc.getExperiencia());
    }

    @Test
    public void deveRolarODanoDaEspecie() {
        TipoDeMonstro orc = new TipoDeMonstro("Orc", 15, "1d8+2", TipoDeDano.FISICO, 50);
        assertEquals(8, orc.rolarDano(FonteFixa.faces(6)));
    }

    @Test
    public void deveRecusarExpressaoDeDanoInvalida() {
        assertThrows(IllegalArgumentException.class,
                () -> new TipoDeMonstro("Orc", 15, "forte", TipoDeDano.FISICO, 50));
    }
}
