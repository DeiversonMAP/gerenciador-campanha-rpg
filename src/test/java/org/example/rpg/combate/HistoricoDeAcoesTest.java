package org.example.rpg.combate;

import org.example.rpg.dados.FonteFixa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HistoricoDeAcoesTest {

    private HistoricoDeAcoes historico;
    private Combatente heroi;
    private Combatente alvo;

    @BeforeEach
    public void preparar() {
        historico = new HistoricoDeAcoes();
        heroi = new CombatenteFalso("Thorin", 12, 3);
        alvo = new CombatenteFalso("Orc", 15, 1);
    }

    @Test
    public void deveExecutarERegistrarAAcao() {
        historico.executar(new AcaoAtacar(heroi, alvo, FonteFixa.faces(1)));
        assertEquals(12, alvo.getPontosDeVida());
        assertEquals(1, historico.tamanho());
        assertTrue(historico.ultima().isPresent());
    }

    @Test
    public void deveDesfazerDeTrasParaFrente() {
        historico.executar(new AcaoAtacar(heroi, alvo, FonteFixa.faces(1)));
        historico.executar(new AcaoAtacar(heroi, alvo, FonteFixa.faces(1)));
        assertEquals(9, alvo.getPontosDeVida());

        assertTrue(historico.desfazerUltima());
        assertEquals(12, alvo.getPontosDeVida());
        assertTrue(historico.desfazerUltima());
        assertEquals(15, alvo.getPontosDeVida());
        assertEquals(0, historico.tamanho());
    }

    @Test
    public void desfazerSemHistoricoNaoDeveFazerNada() {
        assertFalse(historico.desfazerUltima());
        assertTrue(historico.ultima().isEmpty());
    }

    @Test
    public void deveRecusarAcaoNula() {
        assertThrows(IllegalArgumentException.class, () -> historico.executar(null));
    }
}
