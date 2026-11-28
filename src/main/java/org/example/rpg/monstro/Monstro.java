package org.example.rpg.monstro;

import org.example.rpg.combate.Combatente;
import org.example.rpg.combate.EstrategiaDeAlvo;
import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.regras.Dano;

import java.util.List;
import java.util.Optional;

public class Monstro implements Combatente {

    private final String nome;
    private final TipoDeMonstro tipo;
    private final EstrategiaDeAlvo estrategia;
    private int pontosDeVida;

    public Monstro(String nome, TipoDeMonstro tipo, EstrategiaDeAlvo estrategia) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do monstro e obrigatorio");
        }
        if (tipo == null || estrategia == null) {
            throw new IllegalArgumentException("Tipo e estrategia do monstro sao obrigatorios");
        }
        this.nome = nome;
        this.tipo = tipo;
        this.estrategia = estrategia;
        this.pontosDeVida = tipo.getPontosDeVida();
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getPontosDeVida() {
        return pontosDeVida;
    }

    @Override
    public int getPontosDeVidaMaximos() {
        return tipo.getPontosDeVida();
    }

    @Override
    public boolean podeAgir() {
        return pontosDeVida > 0;
    }

    @Override
    public Dano atacar(FonteAleatoria fonte) {
        if (!podeAgir()) {
            throw new IllegalStateException(nome + " foi derrotado e nao pode atacar");
        }
        return new Dano(tipo.rolarDano(fonte), tipo.getTipoDeDano());
    }

    @Override
    public int receberDano(Dano dano) {
        if (dano == null) {
            throw new IllegalArgumentException("O dano e obrigatorio");
        }
        int perdido = Math.min(pontosDeVida, dano.getValor());
        pontosDeVida -= perdido;
        return perdido;
    }

    @Override
    public int curar(int valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("A cura nao pode ser negativa");
        }
        int recuperado = Math.min(getPontosDeVidaMaximos() - pontosDeVida, valor);
        pontosDeVida += recuperado;
        return recuperado;
    }

    @Override
    public void restaurarPontosDeVida(int pontos) {
        if (pontos < 0 || pontos > getPontosDeVidaMaximos()) {
            throw new IllegalArgumentException("Pontos de vida fora do intervalo possivel");
        }
        this.pontosDeVida = pontos;
    }

    @Override
    public Optional<Combatente> decidirAlvo(List<Combatente> inimigos) {
        return estrategia.escolher(inimigos);
    }

    public TipoDeMonstro getTipo() {
        return tipo;
    }

    public int getExperiencia() {
        return tipo.getExperiencia();
    }
}