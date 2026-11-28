package org.example.rpg.item;

import org.example.rpg.dados.Expressao;
import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.dados.InterpretadorDeDados;
import org.example.rpg.regras.TipoDeDano;

public class ArmaBase implements Arma {

    private final String nome;
    private final Expressao dano;
    private final int peso;
    private final int valor;

    public ArmaBase(String nome, String expressaoDeDano, int peso, int valor) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da arma e obrigatorio");
        }
        if (peso < 0 || valor < 0) {
            throw new IllegalArgumentException("Peso e valor nao podem ser negativos");
        }
        this.nome = nome;
        this.dano = new InterpretadorDeDados().interpretar(expressaoDeDano);
        this.peso = peso;
        this.valor = valor;
    }

    @Override
    public int rolarDano(FonteAleatoria fonte) {
        return Math.max(0, dano.avaliar(fonte));
    }

    @Override
    public TipoDeDano getTipoDeDano() {
        return TipoDeDano.FISICO;
    }

    @Override
    public String getDescricaoDoDano() {
        return dano.toString();
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getPeso() {
        return peso;
    }

    @Override
    public int getValor() {
        return valor;
    }
}
