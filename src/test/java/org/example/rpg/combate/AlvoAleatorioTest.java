package org.example.rpg.combate;

import org.example.rpg.dados.FonteFixa;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AlvoAleatorioTest {

    @Test
    public void deveEscolherPeloSorteio() {
        Combatente a = new CombatenteFalso("A", 10, 1);
        Combatente b = new CombatenteFalso("B", 10, 1);
        Combatente c = new CombatenteFalso("C", 10, 1);
        AlvoAleatorio estrategia = new AlvoAleatorio(FonteFixa.faces(3));
        assertSame(c, estrategia.escolher(List.of(a, b, c)).get());
    }

    @Test
    public void naoDeveSortearQuemNaoPodeAgir() {
        Combatente caido = new CombatenteFalso("Caido", 10, 1);
        caido.restaurarPontosDeVida(0);
        Combatente emPe = new CombatenteFalso("Em pe", 10, 1);
        AlvoAleatorio estrategia = new AlvoAleatorio(FonteFixa.faces(1));
        assertSame(emPe, estrategia.escolher(List.of(caido, emPe)).get());
    }

    @Test
    public void deveDevolverVazioSemCandidatos() {
        AlvoAleatorio estrategia = new AlvoAleatorio(FonteFixa.faces(1));
        assertTrue(estrategia.escolher(List.of()).isEmpty());
    }

    @Test
    public void deveRecusarFonteNula() {
        assertThrows(IllegalArgumentException.class, () -> new AlvoAleatorio(null));
    }
}
