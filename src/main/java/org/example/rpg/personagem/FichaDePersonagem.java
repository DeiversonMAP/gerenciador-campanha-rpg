package org.example.rpg.personagem;

public final class FichaDePersonagem {

    private final String nome;
    private final ClasseDePersonagem classe;
    private final int nivel;
    private final int forca;
    private final int destreza;
    private final int constituicao;

    FichaDePersonagem(String nome, ClasseDePersonagem classe, int nivel, int forca, int destreza, int constituicao) {
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.forca = forca;
        this.destreza = destreza;
        this.constituicao = constituicao;
    }

    public String getNome() {
        return nome;
    }

    public ClasseDePersonagem getClasse() {
        return classe;
    }

    public int getNivel() {
        return nivel;
    }

    public int getForca() {
        return forca;
    }

    public int getDestreza() {
        return destreza;
    }

    public int getConstituicao() {
        return constituicao;
    }
}
