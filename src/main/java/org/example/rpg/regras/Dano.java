package org.example.rpg.regras;

import java.util.Objects;

/** Dano ja calculado: um valor e o tipo (fisico, fogo...), imutavel. */
public final class Dano {

    private final int valor;
    private final TipoDeDano tipo;

    public Dano(int valor, TipoDeDano tipo) {
        if (valor < 0) {
            throw new IllegalArgumentException("O dano nao pode ser negativo");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo de dano e obrigatorio");
        }
        this.valor = valor;
        this.tipo = tipo;
    }

    public int getValor() {
        return valor;
    }

    public TipoDeDano getTipo() {
        return tipo;
    }

    /** Devolve um novo dano do mesmo tipo com outro valor. */
    public Dano comValor(int novoValor) {
        return new Dano(Math.max(0, novoValor), tipo);
    }

    @Override
    public boolean equals(Object outro) {
        if (this == outro) {
            return true;
        }
        if (!(outro instanceof Dano)) {
            return false;
        }
        Dano dano = (Dano) outro;
        return valor == dano.valor && tipo == dano.tipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, tipo);
    }

    @Override
    public String toString() {
        return valor + " de dano " + tipo.name().toLowerCase();
    }
}
