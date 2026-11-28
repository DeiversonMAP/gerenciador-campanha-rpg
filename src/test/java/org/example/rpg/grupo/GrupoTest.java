package org.example.rpg.grupo;

import org.example.rpg.personagem.ClasseDePersonagem;
import org.example.rpg.personagem.FichaBuilder;
import org.example.rpg.personagem.Personagem;
import org.example.rpg.regras.Dano;
import org.example.rpg.regras.RegrasDaCampanha;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GrupoTest {

    private Grupo grupo;
    private Personagem thorin;
    private Personagem lia;

    private Personagem heroi(String nome, ClasseDePersonagem classe) {
        return new Personagem(new FichaBuilder().nome(nome).classe(classe).construir());
    }

    @BeforeEach
    public void preparar() {
        RegrasDaCampanha.reiniciar();
        grupo = new Grupo();
        thorin = heroi("Thorin", ClasseDePersonagem.GUERREIRO);
        lia = heroi("Lia", ClasseDePersonagem.MAGO);
        grupo.adicionar(thorin);
        grupo.adicionar(lia);
    }

    @Test
    public void deveRecusarMembroRepetidoOuNulo() {
        assertThrows(IllegalArgumentException.class, () -> grupo.adicionar(heroi("Thorin", ClasseDePersonagem.LADINO)));
        assertThrows(IllegalArgumentException.class, () -> grupo.adicionar(null));
    }

    @Test
    public void membrosAtivosNaoDevemIncluirQuemCaiu() {
        lia.receberDano(new Dano(100, TipoDeDano.FISICO));
        assertEquals(1, grupo.membrosAtivos().size());
        assertTrue(grupo.temMembroAtivo());
        thorin.receberDano(new Dano(100, TipoDeDano.FISICO));
        assertFalse(grupo.temMembroAtivo());
    }

    @Test
    public void naoDeveAlterarAListaDeMembrosPorFora() {
        assertThrows(UnsupportedOperationException.class, () -> grupo.getMembros().add(lia));
    }

    @Test
    public void restaurarDeveVoltarAVidaDoMomentoDoSave() {
        PontoDeSalvamento antes = grupo.salvar("Antes da masmorra");
        thorin.receberDano(new Dano(7, TipoDeDano.FISICO));
        lia.receberDano(new Dano(100, TipoDeDano.FISICO));
        assertEquals("morto", lia.getEstado().getNome());

        grupo.restaurar(antes);
        assertEquals(thorin.getPontosDeVidaMaximos(), thorin.getPontosDeVida());
        assertEquals(lia.getPontosDeVidaMaximos(), lia.getPontosDeVida());
        assertEquals("saudavel", lia.getEstado().getNome());
    }

    @Test
    public void saveNaoDeveMudarDepoisQueOJogoContinua() {
        thorin.receberDano(new Dano(3, TipoDeDano.FISICO));
        PontoDeSalvamento ponto = grupo.salvar("Meio da aventura");
        thorin.receberDano(new Dano(5, TipoDeDano.FISICO));
        grupo.restaurar(ponto);
        assertEquals(thorin.getPontosDeVidaMaximos() - 3, thorin.getPontosDeVida());
    }

    @Test
    public void restaurarDeveSerTudoOuNada() {
        PontoDeSalvamento antes = grupo.salvar("So com dois");
        Personagem novo = heroi("Rik", ClasseDePersonagem.LADINO);
        grupo.adicionar(novo);
        thorin.receberDano(new Dano(4, TipoDeDano.FISICO));
        int vidaDoThorin = thorin.getPontosDeVida();

        assertThrows(IllegalStateException.class, () -> grupo.restaurar(antes));
        assertEquals(vidaDoThorin, thorin.getPontosDeVida());
    }

    @Test
    public void deveRecusarRotuloVazioOuSaveNulo() {
        assertThrows(IllegalArgumentException.class, () -> grupo.salvar(" "));
        assertThrows(IllegalArgumentException.class, () -> grupo.restaurar(null));
    }
}
