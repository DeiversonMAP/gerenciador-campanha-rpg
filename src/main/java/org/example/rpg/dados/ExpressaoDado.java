package org.example.rpg.dados;

public class ExpressaoDado implements Expressao {

    private final int quantidade;
    private final int faces;

    public ExpressaoDado(int quantidade, int faces) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade de dados deve ser maior que zero");
        }
        if (faces <= 0) {
            throw new IllegalArgumentException("O dado deve ter ao menos uma face");
        }
        this.quantidade = quantidade;
        this.faces = faces;
    }

    @Override
    public int avaliar(FonteAleatoria fonte) {
        int total = 0;
        for (int i = 0; i < quantidade; i++) {
            total += 1 + fonte.proximoInteiro(faces);
        }
        return total;
    }

    @Override
    public int minimo() {
        return quantidade;
    }

    @Override
    public int maximo() {
        return quantidade * faces;
    }

    @Override
    public String toString() {
        return quantidade + "d" + faces;
    }
}
