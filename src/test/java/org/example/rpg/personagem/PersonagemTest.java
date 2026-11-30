package org.example.rpg.personagem;

import org.example.rpg.combate.AlvoDaFrente;
import org.example.rpg.combate.Combatente;
import org.example.rpg.combate.CombatenteFalso;
import org.example.rpg.dados.FonteFixa;
import org.example.rpg.defesa.DefesaArmadura;
import org.example.rpg.defesa.DefesaEscudo;
import org.example.rpg.item.ArmaBase;
import org.example.rpg.item.ArmaFlamejante;
import org.example.rpg.regras.Dano;
import org.example.rpg.regras.RegrasDaCampanha;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonagemTest {

    private Personagem guerreiro;

    @BeforeEach
    public void preparar() {
        RegrasDaCampanha.reiniciar();
        // constituicao 14 => +2 por nivel; nivel 1 => 10 + 2 = 12 pontos de vida
        guerreiro = new Personagem(new FichaBuilder().nome("Thorin").classe(ClasseDePersonagem.GUERREIRO).construir());
    }

    private Dano golpe(int valor) {
        return new Dano(valor, TipoDeDano.FISICO);
    }

    @Test
    public void deveCalcularVidaPelaRegraEPelaConstituicao() {
        assertEquals(12, guerreiro.getPontosDeVidaMaximos());
        assertEquals(12, guerreiro.getPontosDeVida());
        assertEquals("saudavel", guerreiro.getEstado().getNome());
    }

    @Test
    public void vidaMaximaDeveSeguirAsRegrasDaCampanha() {
        RegrasDaCampanha.getInstancia().setPontosDeVidaBase(20);
        Personagem robusto = new Personagem(new FichaBuilder().nome("Gorim").classe(ClasseDePersonagem.GUERREIRO).construir());
        assertEquals(22, robusto.getPontosDeVidaMaximos());
        RegrasDaCampanha.reiniciar();
    }

    @Test
    public void vidaMaximaNuncaDeveSerMenorQueUm() {
        FichaDePersonagem fraco = new FichaBuilder().nome("Frag").classe(ClasseDePersonagem.MAGO).constituicao(3).nivel(10).construir();
        assertEquals(1, new Personagem(fraco).getPontosDeVidaMaximos());
    }

    @Test
    public void danoDeveDescerOEstadoEmEtapas() {
        guerreiro.receberDano(golpe(5));
        assertEquals(7, guerreiro.getPontosDeVida());
        assertEquals("saudavel", guerreiro.getEstado().getNome());

        guerreiro.receberDano(golpe(1));
        assertEquals("ferido", guerreiro.getEstado().getNome());

        guerreiro.receberDano(golpe(6));
        assertEquals(0, guerreiro.getPontosDeVida());
        assertEquals("caido", guerreiro.getEstado().getNome());
        assertFalse(guerreiro.podeAgir());

        guerreiro.receberDano(golpe(12));
        assertEquals(-12, guerreiro.getPontosDeVida());
        assertEquals("morto", guerreiro.getEstado().getNome());
    }

    @Test
    public void danoNaoDevePassarDoLimiteDeMorte() {
        int perdido = guerreiro.receberDano(golpe(100));
        assertEquals(24, perdido);
        assertEquals(-12, guerreiro.getPontosDeVida());
    }

    @Test
    public void curaDeveSubirOEstadoEDevolverOQueRecuperou() {
        guerreiro.receberDano(golpe(14));
        assertEquals("caido", guerreiro.getEstado().getNome());
        assertEquals(5, guerreiro.curar(5));
        assertEquals(3, guerreiro.getPontosDeVida());
        assertEquals("ferido", guerreiro.getEstado().getNome());
        assertEquals(9, guerreiro.curar(50));
        assertEquals(12, guerreiro.getPontosDeVida());
        assertEquals("saudavel", guerreiro.getEstado().getNome());
    }

    @Test
    public void mortoNaoDeveSerCurado() {
        guerreiro.receberDano(golpe(100));
        assertEquals(0, guerreiro.curar(10));
        assertEquals("morto", guerreiro.getEstado().getNome());
    }

    @Test
    public void deveRecusarCuraENegativaEDanoNulo() {
        assertThrows(IllegalArgumentException.class, () -> guerreiro.curar(-1));
        assertThrows(IllegalArgumentException.class, () -> guerreiro.receberDano(null));
    }

    @Test
    public void ataqueDeveSomarArmaEModificadorDeForca() {
        guerreiro.equipar(new ArmaBase("Espada longa", "1d8", 3, 150));
        // forca 14 => +2; 1d8 com face 5 => 5 + 2
        Dano dano = guerreiro.atacar(FonteFixa.faces(5));
        assertEquals(7, dano.getValor());
        assertEquals(TipoDeDano.FISICO, dano.getTipo());
    }

    @Test
    public void ataqueComArmaEncantadaDeveUsarOTipoDaArma() {
        guerreiro.equipar(new ArmaFlamejante(new ArmaBase("Espada curta", "1d6", 3, 150)));
        Dano dano = guerreiro.atacar(FonteFixa.faces(3, 2));
        assertEquals(TipoDeDano.FOGO, dano.getTipo());
        assertEquals(7, dano.getValor());
    }

    @Test
    public void feridoDeveCausarUmPontoAMenos() {
        guerreiro.equipar(new ArmaBase("Espada longa", "1d8", 3, 150));
        guerreiro.receberDano(golpe(8));
        assertEquals("ferido", guerreiro.getEstado().getNome());
        assertEquals(6, guerreiro.atacar(FonteFixa.faces(5)).getValor());
    }

    @Test
    public void caidoNaoDevePoderAtacar() {
        guerreiro.receberDano(golpe(12));
        assertThrows(IllegalStateException.class, () -> guerreiro.atacar(FonteFixa.faces(1)));
    }

    @Test
    public void defesasDevemReduzirODanoRecebido() {
        guerreiro.equiparDefesa(new DefesaEscudo(2));
        guerreiro.receberDano(golpe(5));
        assertEquals(9, guerreiro.getPontosDeVida());

        Personagem couracado = new Personagem(new FichaBuilder().nome("Brann").classe(ClasseDePersonagem.GUERREIRO).construir());
        couracado.equiparDefesa(new DefesaArmadura(10));
        assertEquals(0, couracado.receberDano(golpe(5)));
        assertEquals(12, couracado.getPontosDeVida());
    }

    @Test
    public void restaurarVidaDeveRecalcularOEstado() {
        guerreiro.receberDano(golpe(100));
        assertEquals("morto", guerreiro.getEstado().getNome());
        guerreiro.restaurarPontosDeVida(12);
        assertEquals("saudavel", guerreiro.getEstado().getNome());
        assertTrue(guerreiro.podeAgir());
    }

    @Test
    public void restaurarVidaDeveRecusarValorImpossivel() {
        assertThrows(IllegalArgumentException.class, () -> guerreiro.restaurarPontosDeVida(13));
        assertThrows(IllegalArgumentException.class, () -> guerreiro.restaurarPontosDeVida(-13));
    }

    @Test
    public void deveEscolherAlvoPelaEstrategiaConfigurada() {
        Combatente frente = new CombatenteFalso("Frente", 20, 1);
        Combatente fraco = new CombatenteFalso("Fraco", 3, 1);
        List<Combatente> inimigos = List.of(frente, fraco);
        assertSame(fraco, guerreiro.decidirAlvo(inimigos).get());
        guerreiro.definirEstrategia(new AlvoDaFrente());
        assertSame(frente, guerreiro.decidirAlvo(inimigos).get());
    }

    @Test
    public void mochilaDeveTerCapacidadeProporcionalAForca() {
        assertEquals(28, guerreiro.getMochila().getCapacidade());
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Personagem(null));
        assertThrows(IllegalArgumentException.class, () -> guerreiro.equipar(null));
        assertThrows(IllegalArgumentException.class, () -> guerreiro.definirEstrategia(null));
    }
}
