package org.example.rpg.regras;

/**
 * Regras da mesa. Existe uma unica instancia por execucao, porque todo o
 * sistema precisa concordar sobre vida base, limite de ferimento e duracao
 * maxima de um combate.
 */
public final class RegrasDaCampanha {

    private static RegrasDaCampanha instancia;

    private int pontosDeVidaBase = 10;
    private double fracaoFerido = 0.5;
    private int rodadasMaximasPorCombate = 20;

    private RegrasDaCampanha() {
    }

    public static synchronized RegrasDaCampanha getInstancia() {
        if (instancia == null) {
            instancia = new RegrasDaCampanha();
        }
        return instancia;
    }

    public static synchronized void reiniciar() {
        instancia = null;
    }

    public int modificadorDeAtributo(int valor) {
        return Math.floorDiv(valor - 10, 2);
    }

    public int getPontosDeVidaBase() {
        return pontosDeVidaBase;
    }

    public void setPontosDeVidaBase(int pontosDeVidaBase) {
        if (pontosDeVidaBase <= 0) {
            throw new IllegalArgumentException("A vida base deve ser maior que zero");
        }
        this.pontosDeVidaBase = pontosDeVidaBase;
    }

    public double getFracaoFerido() {
        return fracaoFerido;
    }

    public void setFracaoFerido(double fracaoFerido) {
        if (fracaoFerido <= 0 || fracaoFerido >= 1) {
            throw new IllegalArgumentException("A fracao de ferido deve estar entre 0 e 1");
        }
        this.fracaoFerido = fracaoFerido;
    }

    public int getRodadasMaximasPorCombate() {
        return rodadasMaximasPorCombate;
    }

    public void setRodadasMaximasPorCombate(int rodadasMaximasPorCombate) {
        if (rodadasMaximasPorCombate <= 0) {
            throw new IllegalArgumentException("O limite de rodadas deve ser maior que zero");
        }
        this.rodadasMaximasPorCombate = rodadasMaximasPorCombate;
    }
}
