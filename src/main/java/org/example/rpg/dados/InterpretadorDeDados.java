package org.example.rpg.dados;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class InterpretadorDeDados {

    private static final int MAXIMO_DE_DADOS = 100;
    private static final Pattern DADO = Pattern.compile("(\\d*)d(\\d+)");
    private static final Pattern NUMERO = Pattern.compile("\\d+");

    public Expressao interpretar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("A expressao de dados esta vazia");
        }
        String limpo = texto.replace(" ", "").toLowerCase();
        if (limpo.startsWith("-")) {
            throw new IllegalArgumentException("A expressao nao pode comecar com sinal negativo: " + texto);
        }
        Expressao resultado = null;
        for (String parte : limpo.split("(?=[+-])")) {
            boolean subtrai = parte.startsWith("-");
            String corpo = (subtrai || parte.startsWith("+")) ? parte.substring(1) : parte;
            Expressao termo = interpretarTermo(corpo, texto);
            if (resultado == null) {
                resultado = termo;
            } else if (subtrai) {
                resultado = new ExpressaoSubtracao(resultado, termo);
            } else {
                resultado = new ExpressaoSoma(resultado, termo);
            }
        }
        return resultado;
    }

    private Expressao interpretarTermo(String corpo, String original) {
        Matcher dado = DADO.matcher(corpo);
        if (dado.matches()) {
            int quantidade = dado.group(1).isEmpty() ? 1 : lerInteiro(dado.group(1), original);
            int faces = lerInteiro(dado.group(2), original);
            if (quantidade > MAXIMO_DE_DADOS) {
                throw new IllegalArgumentException("Dados demais na expressao: " + original);
            }
            return new ExpressaoDado(quantidade, faces);
        }
        if (NUMERO.matcher(corpo).matches()) {
            return new ExpressaoNumero(lerInteiro(corpo, original));
        }
        throw new IllegalArgumentException("Expressao de dados invalida: " + original);
    }

    private int lerInteiro(String digitos, String original) {
        try {
            return Integer.parseInt(digitos);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Numero grande demais na expressao: " + original);
        }
    }
}
