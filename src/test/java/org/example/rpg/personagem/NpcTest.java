package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NpcTest {

    private Npc criarGuarda() {
        return new Npc("Guarda", "Guarda da cidade", List.of("Alto la!", "Circulando."));
    }

    @Test
    public void deveGuardarOsDados() {
        Npc guarda = criarGuarda();
        assertEquals("Guarda", guarda.getNome());
        assertEquals("Guarda da cidade", guarda.getOcupacao());
        assertEquals(2, guarda.getFalas().size());
    }

    @Test
    public void cloneDeveTerOsMesmosDadosMasSerOutroObjeto() {
        Npc original = criarGuarda();
        Npc copia = original.clonar();
        assertNotSame(original, copia);
        assertEquals(original.getNome(), copia.getNome());
        assertEquals(original.getOcupacao(), copia.getOcupacao());
        assertEquals(original.getFalas(), copia.getFalas());
    }

    @Test
    public void cloneDeveSerIndependenteDoOriginal() {
        Npc original = criarGuarda();
        Npc copia = original.clonar();
        copia.renomear("Tomas");
        copia.adicionarFala("Documentos, por favor.");
        assertEquals("Guarda", original.getNome());
        assertEquals(2, original.getFalas().size());
        assertEquals(3, copia.getFalas().size());
    }

    @Test
    public void naoDeveAlterarAsFalasPorFora() {
        assertThrows(UnsupportedOperationException.class, () -> criarGuarda().getFalas().add("x"));
    }

    @Test
    public void deveRecusarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Npc(" ", "Guarda", List.of()));
        assertThrows(IllegalArgumentException.class, () -> new Npc("Tomas", "", List.of()));
        assertThrows(IllegalArgumentException.class, () -> criarGuarda().adicionarFala(" "));
    }
}
