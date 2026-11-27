package org.example.rpg.dados;

public class ExpressaoSoma implements Expressao {

    private final Expressao esquerda;
    private final Expressao direita;

    public ExpressaoSoma(Expressao esquerda, Expressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public int avaliar(FonteAleatoria fonte) {
        return esquerda.avaliar(fonte) + direita.avaliar(fonte);
    }

    @Override
    public int minimo() {
        return esquerda.minimo() + direita.minimo();
    }

    @Override
    public int maximo() {
        return esquerda.maximo() + direita.maximo();
    }

    @Override
    public String toString() {
        return esquerda + "+" + direita;
    }
}
