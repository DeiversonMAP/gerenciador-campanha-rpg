package org.example.rpg.personagem;

public interface EstadoDoPersonagem {

    String getNome();

    boolean podeAgir();

    int ajustarDanoCausado(int dano);

    default int receberDano(Personagem personagem, int dano) {
        return -personagem.alterarPontosDeVida(-dano);
    }

    default int curar(Personagem personagem, int valor) {
        return personagem.alterarPontosDeVida(valor);
    }

    static EstadoDoPersonagem para(int pontosDeVida, int pontosDeVidaMaximos, double fracaoFerido) {
        if (pontosDeVida <= -pontosDeVidaMaximos) {
            return EstadoMorto.INSTANCIA;
        }
        if (pontosDeVida <= 0) {
            return EstadoCaido.INSTANCIA;
        }
        if (pontosDeVida <= pontosDeVidaMaximos * fracaoFerido) {
            return EstadoFerido.INSTANCIA;
        }
        return EstadoSaudavel.INSTANCIA;
    }
}
