package org.example.rpg.item;

import org.example.rpg.dados.FonteFixa;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArmaAfiadaTest {

    private final Arma adaga = new ArmaBase("Adaga", "1d4", 1, 20);

    @Test
    public void deveSomarOBonusAoDano() {
        Arma afiada = new ArmaAfiada(adaga, 2);
        assertEquals(5, afiada.rolarDano(FonteFixa.faces(3)));
    }

    @Test
    public void deveAtualizarNomeValorEDescricao() {
        Arma afiada = new ArmaAfiada(adaga, 2);
        assertEquals("Adaga afiada", afiada.getNome());
        assertEquals(120, afiada.getValor());
        assertEquals("1d4+2", afiada.getDescricaoDoDano());
        assertEquals(1, afiada.getPeso());
    }

    @Test
    public void deveRecusarBonusInvalidoOuArmaNula() {
        assertThrows(IllegalArgumentException.class, () -> new ArmaAfiada(adaga, 0));
        assertThrows(IllegalArgumentException.class, () -> new ArmaAfiada(null, 1));
    }
}
