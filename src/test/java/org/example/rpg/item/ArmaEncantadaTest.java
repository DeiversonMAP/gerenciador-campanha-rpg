package org.example.rpg.item;

import org.example.rpg.dados.FonteFixa;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArmaEncantadaTest {

    /** Encantamento vazio, so para provar que a base repassa tudo para a arma original. */
    private static class SemEfeito extends ArmaEncantada {
        SemEfeito(Arma arma) {
            super(arma);
        }
    }

    @Test
    public void deveRepassarTudoParaAArmaOriginal() {
        Arma original = new ArmaBase("Machado", "1d8", 4, 80);
        Arma envolvida = new SemEfeito(original);
        assertEquals(original.getNome(), envolvida.getNome());
        assertEquals(original.getPeso(), envolvida.getPeso());
        assertEquals(original.getValor(), envolvida.getValor());
        assertEquals(original.getTipoDeDano(), envolvida.getTipoDeDano());
        assertEquals(original.getDescricaoDoDano(), envolvida.getDescricaoDoDano());
        assertEquals(5, envolvida.rolarDano(FonteFixa.faces(5)));
    }

    @Test
    public void deveRecusarArmaNula() {
        assertThrows(IllegalArgumentException.class, () -> new SemEfeito(null));
    }
}
