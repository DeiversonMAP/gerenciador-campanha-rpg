package org.example.rpg.dados;

public class ExpressaoNumero implements Expressao {

    private final int valor;

    public ExpressaoNumero(int valor) {
        this.valor = valor;
    }

    @Override
    public int avaliar(FonteAleatoria fonte) {
        return valor;
    }

    @Override
    public int minimo() {
        return valor;
    }

    @Override
    public int maximo() {
        return valor;
    }

    @Override
    public String toString() {
        return String.valueOf(valor);
    }
}
