package org.example.rpg.regras;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RegrasDaCampanhaTest {

    @BeforeEach
    public void isolar() {
        RegrasDaCampanha.reiniciar();
    }

    @Test
    public void deveDevolverSempreAMesmaInstancia() {
        assertSame(RegrasDaCampanha.getInstancia(), RegrasDaCampanha.getInstancia());
    }

    @Test
    public void deveTerValoresPadrao() {
        RegrasDaCampanha regras = RegrasDaCampanha.getInstancia();
        assertEquals(10, regras.getPontosDeVidaBase());
        assertEquals(0.5, regras.getFracaoFerido());
        assertEquals(20, regras.getRodadasMaximasPorCombate());
    }

    @Test
    public void alteracaoDeveSerVistaPorQuemPedirDepois() {
        RegrasDaCampanha.getInstancia().setPontosDeVidaBase(30);
        assertEquals(30, RegrasDaCampanha.getInstancia().getPontosDeVidaBase());
        RegrasDaCampanha.reiniciar();
    }

    @Test
    public void reiniciarDeveVoltarAosValoresPadrao() {
        RegrasDaCampanha.getInstancia().setRodadasMaximasPorCombate(3);
        RegrasDaCampanha.reiniciar();
        assertEquals(20, RegrasDaCampanha.getInstancia().getRodadasMaximasPorCombate());
    }

    @Test
    public void deveRecusarValoresInvalidos() {
        RegrasDaCampanha regras = RegrasDaCampanha.getInstancia();
        assertThrows(IllegalArgumentException.class, () -> regras.setPontosDeVidaBase(0));
        assertThrows(IllegalArgumentException.class, () -> regras.setFracaoFerido(1));
        assertThrows(IllegalArgumentException.class, () -> regras.setFracaoFerido(0));
        assertThrows(IllegalArgumentException.class, () -> regras.setRodadasMaximasPorCombate(0));
    }

    @Test
    public void deveCalcularModificadorDeAtributo() {
        RegrasDaCampanha regras = RegrasDaCampanha.getInstancia();
        assertEquals(0, regras.modificadorDeAtributo(10));
        assertEquals(2, regras.modificadorDeAtributo(14));
        assertEquals(-1, regras.modificadorDeAtributo(8));
        assertEquals(-1, regras.modificadorDeAtributo(9));
    }
}
