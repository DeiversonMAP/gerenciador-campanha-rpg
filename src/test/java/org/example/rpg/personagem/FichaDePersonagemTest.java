package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FichaDePersonagemTest {

    @Test
    public void deveExporOsDadosRecebidos() {
        FichaDePersonagem ficha = new FichaDePersonagem("Rik", ClasseDePersonagem.LADINO, 2, 10, 15, 11);
        assertEquals("Rik", ficha.getNome());
        assertEquals(ClasseDePersonagem.LADINO, ficha.getClasse());
        assertEquals(2, ficha.getNivel());
        assertEquals(15, ficha.getDestreza());
    }
}
