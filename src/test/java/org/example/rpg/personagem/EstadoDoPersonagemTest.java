package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

public class EstadoDoPersonagemTest {

    @Test
    public void deveEscolherOEstadoPelaVida() {
        assertSame(EstadoSaudavel.INSTANCIA, EstadoDoPersonagem.para(12, 12, 0.5));
        assertSame(EstadoSaudavel.INSTANCIA, EstadoDoPersonagem.para(7, 12, 0.5));
        assertSame(EstadoFerido.INSTANCIA, EstadoDoPersonagem.para(6, 12, 0.5));
        assertSame(EstadoFerido.INSTANCIA, EstadoDoPersonagem.para(1, 12, 0.5));
        assertSame(EstadoCaido.INSTANCIA, EstadoDoPersonagem.para(0, 12, 0.5));
        assertSame(EstadoCaido.INSTANCIA, EstadoDoPersonagem.para(-11, 12, 0.5));
        assertSame(EstadoMorto.INSTANCIA, EstadoDoPersonagem.para(-12, 12, 0.5));
    }
}
