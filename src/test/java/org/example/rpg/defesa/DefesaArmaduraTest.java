package org.example.rpg.defesa;

import org.example.rpg.regras.Dano;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DefesaArmaduraTest {

    @Test
    public void deveReduzirDanoFisico() {
        DefesaArmadura armadura = new DefesaArmadura(3);
        assertEquals(new Dano(4, TipoDeDano.FISICO), armadura.absorver(new Dano(7, TipoDeDano.FISICO)));
    }

    @Test
    public void naoDeveReduzirFogoNemVeneno() {
        DefesaArmadura armadura = new DefesaArmadura(3);
        assertEquals(new Dano(7, TipoDeDano.FOGO), armadura.absorver(new Dano(7, TipoDeDano.FOGO)));
        assertEquals(new Dano(7, TipoDeDano.VENENO), armadura.absorver(new Dano(7, TipoDeDano.VENENO)));
    }

    @Test
    public void deveRecusarReducaoInvalida() {
        assertThrows(IllegalArgumentException.class, () -> new DefesaArmadura(-1));
    }
}
