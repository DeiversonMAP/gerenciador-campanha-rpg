package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;

public class EstadoMortoTest {

    private Personagem criarPersonagemMorto() {
        Personagem p = new Personagem(new FichaBuilder().nome("Boromir").classe(ClasseDePersonagem.GUERREIRO).construir());
        p.restaurarPontosDeVida(-p.getPontosDeVidaMaximos());
        return p;
    }

    @Test
    public void naoDeveAgirNemCausarDano() {
        assertFalse(EstadoMorto.INSTANCIA.podeAgir());
        assertEquals(0, EstadoMorto.INSTANCIA.ajustarDanoCausado(9));
        assertEquals("morto", EstadoMorto.INSTANCIA.getNome());
    }

    @Test
    public void naoDeveReagirADanoNemACura() {
        Personagem morto = criarPersonagemMorto();
        assertSame(EstadoMorto.INSTANCIA, morto.getEstado());
        assertEquals(0, EstadoMorto.INSTANCIA.receberDano(morto, 5));
        assertEquals(0, EstadoMorto.INSTANCIA.curar(morto, 5));
        assertEquals(-morto.getPontosDeVidaMaximos(), morto.getPontosDeVida());
    }
}
