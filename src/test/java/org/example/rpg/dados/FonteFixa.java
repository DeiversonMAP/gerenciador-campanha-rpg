package org.example.rpg.dados;


public class FonteFixa implements FonteAleatoria {

    private final int[] valores;
    private int posicao = 0;

    private FonteFixa(int[] valores) {
        this.valores = valores;
    }

    /** Cria uma fonte que faz cada dado cair exatamente nas faces informadas. */
    public static FonteFixa faces(int... faces) {
        int[] valores = new int[faces.length];
        for (int i = 0; i < faces.length; i++) {
            valores[i] = faces[i] - 1;
        }
        return new FonteFixa(valores);
    }

    @Override
    public int proximoInteiro(int limite) {
        int valor = valores[posicao % valores.length];
        posicao++;
        if (valor >= limite) {
            throw new IllegalStateException("Valor " + valor + " fora do limite " + limite);
        }
        return valor;
    }
}
