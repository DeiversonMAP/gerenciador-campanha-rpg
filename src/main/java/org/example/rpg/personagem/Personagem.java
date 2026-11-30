package org.example.rpg.personagem;

import org.example.rpg.combate.AlvoMaisFraco;
import org.example.rpg.combate.Combatente;
import org.example.rpg.combate.EstrategiaDeAlvo;
import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.defesa.Defesa;
import org.example.rpg.item.Arma;
import org.example.rpg.item.ArmaBase;
import org.example.rpg.item.Mochila;
import org.example.rpg.regras.Dano;
import org.example.rpg.regras.RegrasDaCampanha;

import java.util.List;
import java.util.Optional;

public class Personagem implements Combatente {

    private static final int CAPACIDADE_POR_PONTO_DE_FORCA = 2;

    private final FichaDePersonagem ficha;
    private final Mochila mochila;
    private final int pontosDeVidaMaximos;
    private int pontosDeVida;
    private EstadoDoPersonagem estado;
    private Arma arma = new ArmaBase("Punhos", "1d2", 0, 0);
    private Defesa defesa;
    private EstrategiaDeAlvo estrategia = new AlvoMaisFraco();

    public Personagem(FichaDePersonagem ficha) {
        if (ficha == null) {
            throw new IllegalArgumentException("A ficha e obrigatoria");
        }
        RegrasDaCampanha regras = RegrasDaCampanha.getInstancia();
        this.ficha = ficha;
        this.pontosDeVidaMaximos = Math.max(1,
                regras.getPontosDeVidaBase()
                        + regras.modificadorDeAtributo(ficha.getConstituicao()) * ficha.getNivel());
        this.pontosDeVida = pontosDeVidaMaximos;
        this.estado = EstadoSaudavel.INSTANCIA;
        this.mochila = new Mochila("Mochila de " + ficha.getNome(), ficha.getForca() * CAPACIDADE_POR_PONTO_DE_FORCA);
    }

    @Override
    public String getNome() {
        return ficha.getNome();
    }

    @Override
    public int getPontosDeVida() {
        return pontosDeVida;
    }

    @Override
    public int getPontosDeVidaMaximos() {
        return pontosDeVidaMaximos;
    }

    @Override
    public boolean podeAgir() {
        return estado.podeAgir();
    }

    @Override
    public Dano atacar(FonteAleatoria fonte) {
        if (!podeAgir()) {
            throw new IllegalStateException(getNome() + " esta " + estado.getNome() + " e nao pode atacar");
        }
        int bonusDeForca = RegrasDaCampanha.getInstancia().modificadorDeAtributo(ficha.getForca());
        int bruto = arma.rolarDano(fonte) + bonusDeForca;
        int ajustado = estado.ajustarDanoCausado(Math.max(0, bruto));
        return new Dano(ajustado, arma.getTipoDeDano());
    }

    @Override
    public int receberDano(Dano dano) {
        if (dano == null) {
            throw new IllegalArgumentException("O dano e obrigatorio");
        }
        Dano aposDefesas = defesa == null ? dano : defesa.absorver(dano);
        return estado.receberDano(this, aposDefesas.getValor());
    }

    @Override
    public int curar(int valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("A cura nao pode ser negativa");
        }
        return estado.curar(this, valor);
    }

    @Override
    public void restaurarPontosDeVida(int pontos) {
        if (pontos < -pontosDeVidaMaximos || pontos > pontosDeVidaMaximos) {
            throw new IllegalArgumentException("Pontos de vida fora do intervalo possivel");
        }
        this.pontosDeVida = pontos;
        reavaliarEstado();
    }

    @Override
    public Optional<Combatente> decidirAlvo(List<Combatente> inimigos) {
        return estrategia.escolher(inimigos);
    }

    int alterarPontosDeVida(int variacao) {
        int antes = pontosDeVida;
        pontosDeVida = Math.max(-pontosDeVidaMaximos, Math.min(pontosDeVidaMaximos, pontosDeVida + variacao));
        reavaliarEstado();
        return pontosDeVida - antes;
    }

    private void reavaliarEstado() {
        this.estado = EstadoDoPersonagem.para(
                pontosDeVida, pontosDeVidaMaximos, RegrasDaCampanha.getInstancia().getFracaoFerido());
    }

    public void equipar(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("A arma e obrigatoria");
        }
        this.arma = arma;
    }

    public void equiparDefesa(Defesa defesa) {
        this.defesa = defesa;
    }

    public void definirEstrategia(EstrategiaDeAlvo estrategia) {
        if (estrategia == null) {
            throw new IllegalArgumentException("A estrategia e obrigatoria");
        }
        this.estrategia = estrategia;
    }

    public FichaDePersonagem getFicha() {
        return ficha;
    }

    public Mochila getMochila() {
        return mochila;
    }

    public Arma getArma() {
        return arma;
    }

    public EstadoDoPersonagem getEstado() {
        return estado;
    }
}
