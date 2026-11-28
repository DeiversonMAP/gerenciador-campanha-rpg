package org.example.rpg.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FichaBuilderTest {

    @Test
    public void deveMontarFichaCompleta() {
        FichaDePersonagem ficha = new FichaBuilder()
                .nome("Thorin")
                .classe(ClasseDePersonagem.GUERREIRO)
                .nivel(3)
                .forca(16)
                .destreza(11)
                .constituicao(15)
                .construir();
        assertEquals("Thorin", ficha.getNome());
        assertEquals(ClasseDePersonagem.GUERREIRO, ficha.getClasse());
        assertEquals(3, ficha.getNivel());
        assertEquals(16, ficha.getForca());
        assertEquals(11, ficha.getDestreza());
        assertEquals(15, ficha.getConstituicao());
    }

    @Test
    public void atributosNaoInformadosDevemUsarOsDaClasse() {
        FichaDePersonagem ficha = new FichaBuilder().nome("Lia").classe(ClasseDePersonagem.MAGO).construir();
        assertEquals(1, ficha.getNivel());
        assertEquals(8, ficha.getForca());
        assertEquals(12, ficha.getDestreza());
        assertEquals(10, ficha.getConstituicao());
    }

    @Test
    public void ordemDasChamadasNaoDeveImportar() {
        FichaDePersonagem ficha = new FichaBuilder()
                .forca(18)
                .classe(ClasseDePersonagem.MAGO)
                .nome("Lia")
                .construir();
        assertEquals(18, ficha.getForca());
        assertEquals(12, ficha.getDestreza());
    }

    @Test
    public void deveRecusarFichaSemNomeOuSemClasse() {
        assertThrows(IllegalStateException.class,
                () -> new FichaBuilder().classe(ClasseDePersonagem.LADINO).construir());
        assertThrows(IllegalStateException.class,
                () -> new FichaBuilder().nome("Rik").construir());
    }

    @Test
    public void deveRecusarValoresForaDosLimites() {
        assertThrows(IllegalArgumentException.class, () -> new FichaBuilder().nome(" "));
        assertThrows(IllegalArgumentException.class, () -> new FichaBuilder().classe(null));
        assertThrows(IllegalArgumentException.class, () -> new FichaBuilder().nivel(0));
        assertThrows(IllegalArgumentException.class, () -> new FichaBuilder().nivel(21));
        assertThrows(IllegalArgumentException.class, () -> new FichaBuilder().forca(2));
        assertThrows(IllegalArgumentException.class, () -> new FichaBuilder().destreza(21));
        assertThrows(IllegalArgumentException.class, () -> new FichaBuilder().constituicao(0));
    }

    @Test
    public void deveAparaOEspacoDoNome() {
        FichaDePersonagem ficha = new FichaBuilder().nome("  Rik ").classe(ClasseDePersonagem.LADINO).construir();
        assertEquals("Rik", ficha.getNome());
    }
}
