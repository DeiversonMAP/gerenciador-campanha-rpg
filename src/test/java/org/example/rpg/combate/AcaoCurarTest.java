package org.example.rpg.combate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AcaoCurarTest {

    private Combatente clerigo;
    private Combatente ferido;

    @BeforeEach
    public void preparar() {
        clerigo = new CombatenteFalso("Lia", 10, 1);
        ferido = new CombatenteFalso("Thorin", 12, 1);
        ferido.restaurarPontosDeVida(4);
    }

    @Test
    public void executarDeveCurarOAlvo() {
        new AcaoCurar(clerigo, ferido, 5).executar();
        assertEquals(9, ferido.getPontosDeVida());
    }

    @Test
    public void desfazerDeveVoltarAVidaDeAntes() {
        AcaoCurar acao = new AcaoCurar(clerigo, ferido, 5);
        acao.executar();
        acao.desfazer();
        assertEquals(4, ferido.getPontosDeVida());
    }

    @Test
    public void descricaoDeveInformarQuantoRecuperou() {
        AcaoCurar acao = new AcaoCurar(clerigo, ferido, 50);
        assertEquals("Lia cura Thorin", acao.getDescricao());
        acao.executar();
        assertEquals("Lia curou Thorin em 8 pontos de vida", acao.getDescricao());
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new AcaoCurar(clerigo, ferido, 0));
        assertThrows(IllegalArgumentException.class, () -> new AcaoCurar(null, ferido, 1));
        assertThrows(IllegalArgumentException.class, () -> new AcaoCurar(clerigo, null, 1));
    }

    @Test
    public void naoDevePermitirExecutarDuasVezesNemDesfazerSemExecutar() {
        AcaoCurar acao = new AcaoCurar(clerigo, ferido, 1);
        assertThrows(IllegalStateException.class, () -> acao.desfazer());
        acao.executar();
        assertThrows(IllegalStateException.class, () -> acao.executar());
    }
}
