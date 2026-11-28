package org.example.rpg.monstro;

import org.example.rpg.combate.AlvoMaisFraco;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CatalogoDeMonstrosTest {

    private CatalogoDeMonstros catalogo;

    @BeforeEach
    public void preparar() {
        catalogo = new CatalogoDeMonstros();
    }

    @Test
    public void mesmaEspecieDeveDevolverMesmaInstancia() {
        assertSame(catalogo.obter("goblin"), catalogo.obter("goblin"));
        assertSame(catalogo.obter("goblin"), catalogo.obter("  GOBLIN "));
        assertEquals(1, catalogo.totalDeTiposCriados());
    }

    @Test
    public void especiesDiferentesDevemSerInstanciasDiferentes() {
        assertNotSame(catalogo.obter("goblin"), catalogo.obter("orc"));
        assertEquals(2, catalogo.totalDeTiposCriados());
    }

    @Test
    public void muitosMonstrosDevemCompartilharUmUnicoTipo() {
        Monstro primeiro = new Monstro("Goblin 1", catalogo.obter("goblin"), new AlvoMaisFraco());
        Monstro segundo = new Monstro("Goblin 2", catalogo.obter("goblin"), new AlvoMaisFraco());
        assertSame(primeiro.getTipo(), segundo.getTipo());
        assertEquals(1, catalogo.totalDeTiposCriados());
    }

    @Test
    public void deveConhecerAsEspeciesDoBestiario() {
        assertEquals(7, catalogo.obter("goblin").getPontosDeVida());
        assertEquals(10, catalogo.obter("esqueleto").getPontosDeVida());
        assertEquals(15, catalogo.obter("orc").getPontosDeVida());
        assertEquals(TipoDeDano.FOGO, catalogo.obter("dragao").getTipoDeDano());
    }

    @Test
    public void deveRecusarEspecieDesconhecidaOuVazia() {
        assertThrows(IllegalArgumentException.class, () -> catalogo.obter("beholder"));
        assertThrows(IllegalArgumentException.class, () -> catalogo.obter(null));
        assertEquals(0, catalogo.totalDeTiposCriados());
    }
}
