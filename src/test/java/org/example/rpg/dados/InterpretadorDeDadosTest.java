package org.example.rpg.dados;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InterpretadorDeDadosTest {

    private InterpretadorDeDados interpretador;

    @BeforeEach
    public void preparar() {
        interpretador = new InterpretadorDeDados();
    }

    @Test
    public void deveInterpretarDadoComBonus() {
        Expressao expressao = interpretador.interpretar("2d6+3");
        assertEquals(12, expressao.avaliar(FonteFixa.faces(4, 5)));
        assertEquals(5, expressao.minimo());
        assertEquals(15, expressao.maximo());
    }

    @Test
    public void deveAssumirUmDadoQuandoNaoHaQuantidade() {
        Expressao expressao = interpretador.interpretar("d20");
        assertEquals(17, expressao.avaliar(FonteFixa.faces(17)));
    }

    @Test
    public void deveInterpretarVariosTermosEIgnorarEspacos() {
        Expressao expressao = interpretador.interpretar("1d8 + 1d4 - 1");
        assertEquals(8, expressao.avaliar(FonteFixa.faces(5, 4)));
        assertEquals("1d8+1d4-1", expressao.toString());
    }

    @Test
    public void deveAceitarLetraMaiuscula() {
        assertEquals(3, interpretador.interpretar("1D6").avaliar(FonteFixa.faces(3)));
    }

    @Test
    public void deveInterpretarNumeroSozinho() {
        assertEquals(5, interpretador.interpretar("5").avaliar(FonteFixa.faces(1)));
    }

    @Test
    public void deveRecusarTextoVazioOuNulo() {
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar(""));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar(null));
    }

    @Test
    public void deveRecusarSintaxeInvalida() {
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("2d"));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("2d6+"));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("2d6++3"));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("espada"));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("-1d4"));
    }

    @Test
    public void deveRecusarDadoSemFacesOuDadosDemais() {
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("1d0"));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("0d6"));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("101d6"));
        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("99999999999d6"));
    }
}
