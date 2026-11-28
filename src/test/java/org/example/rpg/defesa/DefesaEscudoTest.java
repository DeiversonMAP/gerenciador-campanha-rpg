package org.example.rpg.defesa;

import org.example.rpg.regras.Dano;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DefesaEscudoTest {

    @Test
    public void deveBloquearDanoDeQualquerTipo() {
        DefesaEscudo escudo = new DefesaEscudo(2);
        assertEquals(new Dano(3, TipoDeDano.FISICO), escudo.absorver(new Dano(5, TipoDeDano.FISICO)));
        assertEquals(new Dano(3, TipoDeDano.FOGO), escudo.absorver(new Dano(5, TipoDeDano.FOGO)));
    }

    @Test
    public void naoDeveGerarDanoNegativo() {
        DefesaEscudo escudo = new DefesaEscudo(10);
        assertEquals(0, escudo.absorver(new Dano(4, TipoDeDano.FISICO)).getValor());
    }

    @Test
    public void deveRecusarBloqueioInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new DefesaEscudo(0));
    }
}
