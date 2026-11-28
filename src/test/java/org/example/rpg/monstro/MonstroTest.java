package org.example.rpg.monstro;

import org.example.rpg.combate.AlvoDaFrente;
import org.example.rpg.combate.AlvoMaisFraco;
import org.example.rpg.combate.Combatente;
import org.example.rpg.combate.CombatenteFalso;
import org.example.rpg.dados.FonteFixa;
import org.example.rpg.regras.Dano;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MonstroTest {

    private CatalogoDeMonstros catalogo;
    private Monstro goblin;

    @BeforeEach
    public void preparar() {
        catalogo = new CatalogoDeMonstros();
        goblin = new Monstro("Goblin 1", catalogo.obter("goblin"), new AlvoMaisFraco());
    }

    @Test
    public void deveNascerComAVidaDaEspecie() {
        assertEquals("Goblin 1", goblin.getNome());
        assertEquals(7, goblin.getPontosDeVida());
        assertEquals(7, goblin.getPontosDeVidaMaximos());
        assertTrue(goblin.podeAgir());
        assertEquals(25, goblin.getExperiencia());
    }

    @Test
    public void deveAtacarComODanoDaEspecie() {
        Dano dano = goblin.atacar(FonteFixa.faces(4));
        assertEquals(4, dano.getValor());
        assertEquals(TipoDeDano.FISICO, dano.getTipo());
    }

    @Test
    public void danoDeveReduzirAVidaSemPassarDeZero() {
        assertEquals(3, goblin.receberDano(new Dano(3, TipoDeDano.FISICO)));
        assertEquals(4, goblin.getPontosDeVida());
        assertEquals(4, goblin.receberDano(new Dano(20, TipoDeDano.FISICO)));
        assertEquals(0, goblin.getPontosDeVida());
        assertFalse(goblin.podeAgir());
    }

    @Test
    public void monstroDerrotadoNaoDeveAtacar() {
        goblin.receberDano(new Dano(7, TipoDeDano.FISICO));
        assertThrows(IllegalStateException.class, () -> goblin.atacar(FonteFixa.faces(1)));
    }

    @Test
    public void curaNaoDevePassarDaVidaMaxima() {
        goblin.receberDano(new Dano(2, TipoDeDano.FISICO));
        assertEquals(2, goblin.curar(10));
        assertEquals(7, goblin.getPontosDeVida());
    }

    @Test
    public void restaurarDeveVoltarAVidaAnterior() {
        goblin.receberDano(new Dano(7, TipoDeDano.FISICO));
        goblin.restaurarPontosDeVida(5);
        assertEquals(5, goblin.getPontosDeVida());
        assertTrue(goblin.podeAgir());
    }

    @Test
    public void deveEscolherAlvoPelaEstrategiaRecebida() {
        Combatente frente = new CombatenteFalso("Frente", 20, 1);
        Combatente fraco = new CombatenteFalso("Fraco", 3, 1);
        Monstro covarde = new Monstro("Goblin 2", catalogo.obter("goblin"), new AlvoMaisFraco());
        Monstro bruto = new Monstro("Orc 1", catalogo.obter("orc"), new AlvoDaFrente());
        assertSame(fraco, covarde.decidirAlvo(List.of(frente, fraco)).get());
        assertSame(frente, bruto.decidirAlvo(List.of(frente, fraco)).get());
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Monstro(" ", catalogo.obter("orc"), new AlvoMaisFraco()));
        assertThrows(IllegalArgumentException.class, () -> new Monstro("Orc", null, new AlvoMaisFraco()));
        assertThrows(IllegalArgumentException.class, () -> new Monstro("Orc", catalogo.obter("orc"), null));
        assertThrows(IllegalArgumentException.class, () -> goblin.restaurarPontosDeVida(8));
        assertThrows(IllegalArgumentException.class, () -> goblin.curar(-1));
        assertThrows(IllegalArgumentException.class, () -> goblin.receberDano(null));
    }
}
