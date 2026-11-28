package org.example.rpg.combate;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.regras.Dano;
import org.example.rpg.regras.TipoDeDano;

/** Apoio para os testes: combatente simples, sem regras, com vida e dano fixos. */
public class CombatenteFalso implements Combatente {

    private final String nome;
    private final int vidaMaxima;
    private final int danoFixo;
    private int vida;

    public CombatenteFalso(String nome, int vida, int danoFixo) {
        this.nome = nome;
        this.vidaMaxima = vida;
        this.vida = vida;
        this.danoFixo = danoFixo;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getPontosDeVida() {
        return vida;
    }

    @Override
    public int getPontosDeVidaMaximos() {
        return vidaMaxima;
    }

    @Override
    public boolean podeAgir() {
        return vida > 0;
    }

    @Override
    public Dano atacar(FonteAleatoria fonte) {
        return new Dano(danoFixo, TipoDeDano.FISICO);
    }

    @Override
    public int receberDano(Dano dano) {
        int perdido = Math.min(vida, dano.getValor());
        vida -= perdido;
        return perdido;
    }

    @Override
    public int curar(int valor) {
        int recuperado = Math.min(vidaMaxima - vida, valor);
        vida += recuperado;
        return recuperado;
    }

    @Override
    public void restaurarPontosDeVida(int pontos) {
        vida = pontos;
    }
}
