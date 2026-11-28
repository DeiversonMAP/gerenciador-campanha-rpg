package org.example.rpg.monstro;

import org.example.rpg.dados.Expressao;
import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.dados.InterpretadorDeDados;
import org.example.rpg.regras.TipoDeDano;

public final class TipoDeMonstro {

    private final String nome;
    private final int pontosDeVida;
    private final Expressao dano;
    private final TipoDeDano tipoDeDano;
    private final int experiencia;

    TipoDeMonstro(String nome, int pontosDeVida, String expressaoDeDano, TipoDeDano tipoDeDano, int experiencia) {
        this.nome = nome;
        this.pontosDeVida = pontosDeVida;
        this.dano = new InterpretadorDeDados().interpretar(expressaoDeDano);
        this.tipoDeDano = tipoDeDano;
        this.experiencia = experiencia;
    }

    public int rolarDano(FonteAleatoria fonte) {
        return Math.max(0, dano.avaliar(fonte));
    }

    public String getNome() {
        return nome;
    }

    public int getPontosDeVida() {
        return pontosDeVida;
    }

    public TipoDeDano getTipoDeDano() {
        return tipoDeDano;
    }

    public int getExperiencia() {
        return experiencia;
    }
}
