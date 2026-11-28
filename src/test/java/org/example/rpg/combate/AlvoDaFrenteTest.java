package org.example.rpg.combate;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AlvoDaFrenteTest {

    @Test
    public void deveEscolherOPrimeiroQuePodeAgir() {
        Combatente primeiro = new CombatenteFalso("Primeiro", 10, 1);
        Combatente segundo = new CombatenteFalso("Segundo", 3, 1);
        assertSame(primeiro, new AlvoDaFrente().escolher(List.of(primeiro, segundo)).get());
    }

    @Test
    public void devePularQuemJaCaiu() {
        Combatente caido = new CombatenteFalso("Caido", 10, 1);
        caido.restaurarPontosDeVida(0);
        Combatente segundo = new CombatenteFalso("Segundo", 3, 1);
        assertSame(segundo, new AlvoDaFrente().escolher(List.of(caido, segundo)).get());
    }

    @Test
    public void deveDevolverVazioQuandoTodosCairam() {
        Combatente caido = new CombatenteFalso("Caido", 10, 1);
        caido.restaurarPontosDeVida(0);
        assertTrue(new AlvoDaFrente().escolher(List.of(caido)).isEmpty());
    }
}
