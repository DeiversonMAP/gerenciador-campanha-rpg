package org.example.rpg.defesa;

import org.example.rpg.regras.Dano;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DefesaTest {

    @Test
    public void deveAplicarOsElosNaOrdemDaCadeia() {
        Defesa escudo = new DefesaEscudo(2);
        escudo.encadear(new DefesaArmadura(3));
        // 10 fisico: escudo -> 8, armadura -> 5
        assertEquals(new Dano(5, TipoDeDano.FISICO), escudo.absorver(new Dano(10, TipoDeDano.FISICO)));
    }

    @Test
    public void aOrdemDosElosPodeMudarOResultado() {
        Defesa resistencia = new DefesaResistencia(TipoDeDano.FOGO);
        resistencia.encadear(new DefesaEscudo(3));
        // 9 fogo: metade -> 4, escudo -> 1
        assertEquals(1, resistencia.absorver(new Dano(9, TipoDeDano.FOGO)).getValor());

        Defesa escudo = new DefesaEscudo(3);
        escudo.encadear(new DefesaResistencia(TipoDeDano.FOGO));
        // 9 fogo: escudo -> 6, metade -> 3
        assertEquals(3, escudo.absorver(new Dano(9, TipoDeDano.FOGO)).getValor());
    }

    @Test
    public void devePermitirMontarACadeiaEmUmaLinha() {
        Defesa escudo = new DefesaEscudo(1);
        escudo.encadear(new DefesaArmadura(1)).encadear(new DefesaResistencia(TipoDeDano.FISICO));
        // 9 fisico: escudo -> 8, armadura -> 7, resistencia -> 3
        assertEquals(3, escudo.absorver(new Dano(9, TipoDeDano.FISICO)).getValor());
    }

    @Test
    public void deveParaQuandoODanoAcabar() {
        Defesa escudo = new DefesaEscudo(10);
        escudo.encadear(new DefesaArmadura(1));
        assertEquals(0, escudo.absorver(new Dano(4, TipoDeDano.FISICO)).getValor());
    }

    @Test
    public void deveRecusarEloInvalido() {
        Defesa escudo = new DefesaEscudo(1);
        assertThrows(IllegalArgumentException.class, () -> escudo.encadear(null));
        assertThrows(IllegalArgumentException.class, () -> escudo.encadear(escudo));
    }
}
