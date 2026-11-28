package org.example.rpg.combate;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AlvoMaisFracoTest {

    @Test
    public void deveEscolherQuemTemMenosVida() {
        Combatente forte = new CombatenteFalso("Forte", 20, 1);
        Combatente fraco = new CombatenteFalso("Fraco", 5, 1);
        List<Combatente> alvos = List.of(forte, fraco);
        assertSame(fraco, new AlvoMaisFraco().escolher(alvos).get());
    }

    @Test
    public void deveDesempatarPeloPrimeiroDaLista() {
        Combatente a = new CombatenteFalso("A", 8, 1);
        Combatente b = new CombatenteFalso("B", 8, 1);
        assertSame(a, new AlvoMaisFraco().escolher(List.of(a, b)).get());
    }

    @Test
    public void deveIgnorarQuemNaoPodeAgir() {
        Combatente caido = new CombatenteFalso("Caido", 5, 1);
        caido.restaurarPontosDeVida(0);
        Combatente emPe = new CombatenteFalso("Em pe", 15, 1);
        assertSame(emPe, new AlvoMaisFraco().escolher(List.of(caido, emPe)).get());
    }

    @Test
    public void deveDevolverVazioQuandoNaoHaAlvo() {
        assertTrue(new AlvoMaisFraco().escolher(new ArrayList<>()).isEmpty());
    }
}
