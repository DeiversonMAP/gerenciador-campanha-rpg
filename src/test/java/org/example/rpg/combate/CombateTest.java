package org.example.rpg.combate;

import org.example.rpg.dados.FonteFixa;
import org.example.rpg.diario.DiarioDaCampanha;
import org.example.rpg.diario.PublicadorDeEventos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CombateTest {

    private Combate combate;
    private DiarioDaCampanha diario;
    private CombatenteFalso thorin;
    private CombatenteFalso lia;
    private CombatenteFalso goblin;

    @BeforeEach
    public void preparar() {
        PublicadorDeEventos eventos = new PublicadorDeEventos();
        diario = new DiarioDaCampanha();
        eventos.registrar(diario);
        combate = new Combate(FonteFixa.faces(1), eventos);
        thorin = new CombatenteFalso("Thorin", 12, 4);
        lia = new CombatenteFalso("Lia", 8, 2);
        goblin = new CombatenteFalso("Goblin", 7, 3);
        combate.adicionar(thorin, Lado.HEROIS);
        combate.adicionar(goblin, Lado.MONSTROS);
        combate.adicionar(lia, Lado.HEROIS);
    }

    @Test
    public void turnoDeveComecarPeloPrimeiroQueEntrou() {
        assertSame(thorin, combate.getTurnoAtual());
        assertEquals(1, combate.getRodada());
    }

    @Test
    public void deveAvancarOsTurnosNaOrdemEContarRodadas() {
        combate.avancarTurno();
        assertSame(goblin, combate.getTurnoAtual());
        combate.avancarTurno();
        assertSame(lia, combate.getTurnoAtual());
        combate.avancarTurno();
        assertSame(thorin, combate.getTurnoAtual());
        assertEquals(2, combate.getRodada());
    }

    @Test
    public void devePularOsQueNaoPodemAgir() {
        lia.restaurarPontosDeVida(0);
        combate.avancarTurno();
        combate.avancarTurno();
        assertSame(thorin, combate.getTurnoAtual());
    }

    @Test
    public void ataqueDeveAplicarDanoEAvisarODiario() {
        combate.atacar(thorin, goblin);
        assertEquals(3, goblin.getPontosDeVida());
        assertEquals(1, diario.quantidade());
        assertEquals("1. [COMBATE] Thorin atacou Goblin e causou 4 de dano", diario.getEntradas().get(0));
    }

    @Test
    public void deveAnunciarQuemFoiDerrotado() {
        goblin.restaurarPontosDeVida(2);
        combate.atacar(thorin, goblin);
        assertEquals(2, diario.quantidade());
        assertEquals("2. [COMBATE] Goblin foi derrotado", diario.getEntradas().get(1));
    }

    @Test
    public void naoDevePermitirAtacarForaDoTurno() {
        assertThrows(IllegalStateException.class, () -> combate.atacar(lia, goblin));
        assertEquals(7, goblin.getPontosDeVida());
    }

    @Test
    public void naoDevePermitirAtacarAliadoNemAlvoDeFora() {
        assertThrows(IllegalArgumentException.class, () -> combate.atacar(thorin, lia));
        assertThrows(IllegalArgumentException.class,
                () -> combate.atacar(thorin, new CombatenteFalso("Estranho", 5, 1)));
    }

    @Test
    public void naoDevePermitirAtacarQuemJaCaiu() {
        combate.adicionar(new CombatenteFalso("Orc", 15, 2), Lado.MONSTROS);
        goblin.restaurarPontosDeVida(0);
        assertThrows(IllegalArgumentException.class, () -> combate.atacar(thorin, goblin));
    }

    @Test
    public void curaDeveFuncionarSoEntreAliados() {
        thorin.restaurarPontosDeVida(5);
        combate.curar(thorin, thorin, 3);
        assertEquals(8, thorin.getPontosDeVida());
        assertThrows(IllegalArgumentException.class, () -> combate.curar(thorin, goblin, 3));
    }

    @Test
    public void desfazerDeveRestaurarAVidaERegistrarNoDiario() {
        combate.atacar(thorin, goblin);
        assertTrue(combate.desfazerUltimaAcao());
        assertEquals(7, goblin.getPontosDeVida());
        assertEquals("2. [COMBATE] Acao desfeita: Thorin atacou Goblin e causou 4 de dano",
                diario.getEntradas().get(1));
        assertFalse(combate.desfazerUltimaAcao());
    }

    @Test
    public void desfazerNaoDeveVoltarOTurno() {
        combate.atacar(thorin, goblin);
        combate.avancarTurno();
        combate.desfazerUltimaAcao();
        assertSame(goblin, combate.getTurnoAtual());
    }

    @Test
    public void heroisDevemVencerQuandoOsMonstrosCaem() {
        assertTrue(combate.vencedor().isEmpty());
        goblin.restaurarPontosDeVida(0);
        assertEquals(Lado.HEROIS, combate.vencedor().get());
        assertTrue(combate.encerrado());
    }

    @Test
    public void monstrosDevemVencerQuandoOsHeroisCaem() {
        thorin.restaurarPontosDeVida(0);
        lia.restaurarPontosDeVida(0);
        assertEquals(Lado.MONSTROS, combate.vencedor().get());
    }

    @Test
    public void combateEncerradoNaoDevePermitirNovasAcoes() {
        goblin.restaurarPontosDeVida(0);
        assertThrows(IllegalStateException.class, () -> combate.atacar(thorin, goblin));
    }

    @Test
    public void semDoisLadosNaoHaVencedor() {
        Combate vazio = new Combate(FonteFixa.faces(1), new PublicadorDeEventos());
        vazio.adicionar(thorin, Lado.HEROIS);
        assertTrue(vazio.vencedor().isEmpty());
        assertFalse(vazio.encerrado());
    }

    @Test
    public void turnoAutomaticoNaoDeveFuncionarParaQuemNaoDecideSozinho() {
        assertFalse(combate.executarTurnoAutomatico());
        assertEquals(0, combate.quantidadeDeAcoes());
    }

    @Test
    public void turnoAutomaticoDeveUsarAEstrategiaDeQuemEstaNaVez() {
        CombatenteComEstrategia lobo = new CombatenteComEstrategia("Lobo", 9, 2, new AlvoMaisFraco());
        combate.adicionar(lobo, Lado.MONSTROS);
        combate.avancarTurno();
        combate.avancarTurno();
        combate.avancarTurno();
        assertSame(lobo, combate.getTurnoAtual());
        assertTrue(combate.executarTurnoAutomatico());
        // Lia (8 pv) e a mais fraca entre os herois
        assertEquals(6, lia.getPontosDeVida());
        assertEquals(12, thorin.getPontosDeVida());
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Combate(null, new PublicadorDeEventos()));
        assertThrows(IllegalArgumentException.class, () -> new Combate(FonteFixa.faces(1), null));
        assertThrows(IllegalArgumentException.class, () -> combate.adicionar(thorin, Lado.HEROIS));
        assertThrows(IllegalArgumentException.class, () -> combate.adicionar(null, Lado.HEROIS));
        assertThrows(IllegalStateException.class,
                () -> new Combate(FonteFixa.faces(1), new PublicadorDeEventos()).getTurnoAtual());
    }

    /** Combatente de teste que escolhe alvo sozinho, como um monstro. */
    private static class CombatenteComEstrategia extends CombatenteFalso {
        private final EstrategiaDeAlvo estrategia;

        CombatenteComEstrategia(String nome, int vida, int dano, EstrategiaDeAlvo estrategia) {
            super(nome, vida, dano);
            this.estrategia = estrategia;
        }

        @Override
        public java.util.Optional<Combatente> decidirAlvo(java.util.List<Combatente> inimigos) {
            return estrategia.escolher(inimigos);
        }
    }
}
