package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClasseDePersonagemTest {

    @Test
    public void guerreiroDeveSerForteEResistente() {
        assertEquals(14, ClasseDePersonagem.GUERREIRO.getForcaInicial());
        assertEquals(14, ClasseDePersonagem.GUERREIRO.getConstituicaoInicial());
    }

    @Test
    public void ladinoDeveSerAgil() {
        assertEquals(14, ClasseDePersonagem.LADINO.getDestrezaInicial());
    }

    @Test
    public void magoDeveTerPoucaForca() {
        assertEquals(8, ClasseDePersonagem.MAGO.getForcaInicial());
    }
}
