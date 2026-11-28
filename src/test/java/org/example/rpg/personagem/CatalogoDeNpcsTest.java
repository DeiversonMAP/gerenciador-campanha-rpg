package org.example.rpg.personagem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CatalogoDeNpcsTest {

    private CatalogoDeNpcs catalogo;

    @BeforeEach
    public void preparar() {
        catalogo = new CatalogoDeNpcs();
        catalogo.registrar("guarda", new Npc("Guarda", "Guarda da cidade", List.of("Alto la!")));
    }

    @Test
    public void deveCriarCopiasComONomeEscolhido() {
        Npc tomas = catalogo.criar("guarda", "Tomas");
        Npc bruna = catalogo.criar("guarda", "Bruna");
        assertEquals("Tomas", tomas.getNome());
        assertEquals("Bruna", bruna.getNome());
        assertEquals("Guarda da cidade", tomas.getOcupacao());
        assertNotSame(tomas, bruna);
    }

    @Test
    public void alterarUmaCopiaNaoDeveAfetarAsProximas() {
        catalogo.criar("guarda", "Tomas").adicionarFala("Nova fala");
        assertEquals(1, catalogo.criar("guarda", "Bruna").getFalas().size());
    }

    @Test
    public void alterarOModeloOriginalDepoisNaoDeveAfetarOCatalogo() {
        Npc modelo = new Npc("Taverneiro", "Dono da taverna", List.of("O que vai ser?"));
        catalogo.registrar("taverneiro", modelo);
        modelo.adicionarFala("Fala depois do registro");
        assertEquals(1, catalogo.criar("taverneiro", "Gus").getFalas().size());
    }

    @Test
    public void chaveDeveIgnorarCaixaEEspacos() {
        assertTrue(catalogo.possui("  GUARDA "));
        assertEquals("Tomas", catalogo.criar("Guarda", "Tomas").getNome());
    }

    @Test
    public void deveRecusarModeloInexistenteOuInvalido() {
        assertThrows(IllegalArgumentException.class, () -> catalogo.criar("bardo", "Liro"));
        assertThrows(IllegalArgumentException.class, () -> catalogo.registrar("x", null));
        assertThrows(IllegalArgumentException.class, () -> catalogo.registrar(" ", new Npc("A", "B", List.of())));
        assertFalse(catalogo.possui("bardo"));
    }
}
