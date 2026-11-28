package org.example.rpg.item;

public class ItemSimples implements Item {

    private final String nome;
    private final int peso;
    private final int valor;

    public ItemSimples(String nome, int peso, int valor) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do item e obrigatorio");
        }
        if (peso < 0 || valor < 0) {
            throw new IllegalArgumentException("Peso e valor nao podem ser negativos");
        }
        this.nome = nome;
        this.peso = peso;
        this.valor = valor;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getPeso() {
        return peso;
    }

    @Override
    public int getValor() {
        return valor;
    }
}
