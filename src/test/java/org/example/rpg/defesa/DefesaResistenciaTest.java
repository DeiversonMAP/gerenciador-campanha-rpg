package org.example.rpg.defesa;

import org.example.rpg.regras.Dano;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DefesaResistenciaTest {

    @Test
    public void deveCortarPelaMetadeOTipoResistido() {
        DefesaResistencia resistenciaAFogo = new DefesaResistencia(TipoDeDano.FOGO);
        assertEquals(new Dano(5, TipoDeDano.FOGO), resistenciaAFogo.absorver(new Dano(11, TipoDeDano.FOGO)));
    }

    @Test
    public void deveIgnorarOutrosTipos() {
        DefesaResistencia resistenciaAFogo = new DefesaResistencia(TipoDeDano.FOGO);
        assertEquals(new Dano(11, TipoDeDano.FISICO), resistenciaAFogo.absorver(new Dano(11, TipoDeDano.FISICO)));
    }

    @Test
    public void deveRecusarTipoNulo() {
        assertThrows(IllegalArgumentException.class, () -> new DefesaResistencia(null));
    }
}
