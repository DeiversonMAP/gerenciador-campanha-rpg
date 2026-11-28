package org.example.rpg.item;

import org.example.rpg.dados.FonteFixa;
import org.example.rpg.regras.TipoDeDano;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArmaFlamejanteTest {

    private final Arma espada = new ArmaBase("Espada curta", "1d6", 3, 150);

    @Test
    public void deveSomarUmD4DeFogoAoDano() {
        Arma flamejante = new ArmaFlamejante(espada);
        assertEquals(7, flamejante.rolarDano(FonteFixa.faces(4, 3)));
    }

    @Test
    public void deveTrocarOTipoDeDanoParaFogo() {
        assertEquals(TipoDeDano.FOGO, new ArmaFlamejante(espada).getTipoDeDano());
        assertEquals(TipoDeDano.FISICO, espada.getTipoDeDano());
    }

    @Test
    public void deveAtualizarNomeValorEDescricao() {
        Arma flamejante = new ArmaFlamejante(espada);
        assertEquals("Espada curta flamejante", flamejante.getNome());
        assertEquals(250, flamejante.getValor());
        assertEquals("1d6+1d4", flamejante.getDescricaoDoDano());
    }

    @Test
    public void deveAceitarEncantamentosEmCamadas() {
        Arma lendaria = new ArmaFlamejante(new ArmaAfiada(espada, 1));
        assertEquals("Espada curta afiada flamejante", lendaria.getNome());
        assertEquals(300, lendaria.getValor());
        assertEquals(8, lendaria.rolarDano(FonteFixa.faces(5, 2)));
        assertEquals(TipoDeDano.FOGO, lendaria.getTipoDeDano());
    }
}
