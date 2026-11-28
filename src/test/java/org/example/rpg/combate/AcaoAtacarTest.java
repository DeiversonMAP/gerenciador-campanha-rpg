package org.example.rpg.combate;

import org.example.rpg.dados.FonteFixa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AcaoAtacarTest {

    private Combatente heroi;
    private Combatente alvo;
    private AcaoAtacar acao;

    @BeforeEach
    public void preparar() {
        heroi = new CombatenteFalso("Thorin", 12, 5);
        alvo = new CombatenteFalso("Goblin", 7, 1);
        acao = new AcaoAtacar(heroi, alvo, FonteFixa.faces(1));
    }

    @Test
    public void executarDeveAplicarODano() {
        acao.executar();
        assertEquals(2, alvo.getPontosDeVida());
        assertEquals(5, acao.getDanoCausado());
    }

    @Test
    public void desfazerDeveRestaurarAVidaAnterior() {
        acao.executar();
        acao.desfazer();
        assertEquals(7, alvo.getPontosDeVida());
    }

    @Test
    public void deveDescreverAntesEDepoisDeExecutar() {
        assertEquals("Thorin ataca Goblin", acao.getDescricao());
        acao.executar();
        assertEquals("Thorin atacou Goblin e causou 5 de dano", acao.getDescricao());
    }

    @Test
    public void naoDevePermitirExecutarDuasVezesNemDesfazerSemExecutar() {
        assertThrows(IllegalStateException.class, () -> acao.desfazer());
        acao.executar();
        assertThrows(IllegalStateException.class, () -> acao.executar());
    }

    @Test
    public void devePermitirExecutarDeNovoDepoisDeDesfazer() {
        acao.executar();
        acao.desfazer();
        acao.executar();
        assertEquals(2, alvo.getPontosDeVida());
    }

    @Test
    public void deveRecusarArgumentosNulos() {
        assertThrows(IllegalArgumentException.class, () -> new AcaoAtacar(null, alvo, FonteFixa.faces(1)));
        assertThrows(IllegalArgumentException.class, () -> new AcaoAtacar(heroi, null, FonteFixa.faces(1)));
        assertThrows(IllegalArgumentException.class, () -> new AcaoAtacar(heroi, alvo, null));
    }
}
