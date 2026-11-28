package org.example.rpg.item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mochila implements Item {

    private final String nome;
    private final int capacidade;
    private final List<Item> itens = new ArrayList<>();

    public Mochila(String nome, int capacidade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da mochila e obrigatorio");
        }
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser maior que zero");
        }
        this.nome = nome;
        this.capacidade = capacidade;
    }

    public static Mochila semLimite(String nome) {
        return new Mochila(nome, Integer.MAX_VALUE);
    }

    public void adicionar(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("O item e obrigatorio");
        }
        if (item == this || (item instanceof Mochila && ((Mochila) item).contem(this))) {
            throw new IllegalArgumentException("Uma mochila nao pode guardar a si mesma");
        }
        if ((long) getPeso() + item.getPeso() > capacidade) {
            throw new IllegalStateException("A mochila " + nome + " nao aguenta mais peso");
        }
        itens.add(item);
    }

    public boolean remover(Item item) {
        return itens.remove(item);
    }

    /** Procura o item nesta mochila e dentro das mochilas aninhadas. */
    public boolean contem(Item procurado) {
        for (Item item : itens) {
            if (item == procurado) {
                return true;
            }
            if (item instanceof Mochila && ((Mochila) item).contem(procurado)) {
                return true;
            }
        }
        return false;
    }

    /** Conta os itens folha, sem contar as mochilas em si. */
    public int contarItens() {
        int total = 0;
        for (Item item : itens) {
            total += (item instanceof Mochila) ? ((Mochila) item).contarItens() : 1;
        }
        return total;
    }

    public List<Item> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public int getCapacidade() {
        return capacidade;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getPeso() {
        int total = 0;
        for (Item item : itens) {
            total += item.getPeso();
        }
        return total;
    }

    @Override
    public int getValor() {
        int total = 0;
        for (Item item : itens) {
            total += item.getValor();
        }
        return total;
    }
}
