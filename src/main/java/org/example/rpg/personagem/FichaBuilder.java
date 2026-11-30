package org.example.rpg.personagem;

public class FichaBuilder {

    private static final int ATRIBUTO_MINIMO = 3;
    private static final int ATRIBUTO_MAXIMO = 20;
    private static final int NIVEL_MAXIMO = 20;

    private String nome;
    private ClasseDePersonagem classe;
    private int nivel = 1;
    private Integer forca;
    private Integer destreza;
    private Integer constituicao;

    public FichaBuilder nome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do personagem e obrigatorio");
        }
        this.nome = nome.trim();
        return this;
    }

    public FichaBuilder classe(ClasseDePersonagem classe) {
        if (classe == null) {
            throw new IllegalArgumentException("A classe do personagem e obrigatoria");
        }
        this.classe = classe;
        return this;
    }

    public FichaBuilder nivel(int nivel) {
        if (nivel < 1 || nivel > NIVEL_MAXIMO) {
            throw new IllegalArgumentException("O nivel deve ficar entre 1 e " + NIVEL_MAXIMO);
        }
        this.nivel = nivel;
        return this;
    }

    public FichaBuilder forca(int forca) {
        this.forca = validarAtributo("forca", forca);
        return this;
    }

    public FichaBuilder destreza(int destreza) {
        this.destreza = validarAtributo("destreza", destreza);
        return this;
    }

    public FichaBuilder constituicao(int constituicao) {
        this.constituicao = validarAtributo("constituicao", constituicao);
        return this;
    }

    public FichaDePersonagem construir() {
        if (nome == null) {
            throw new IllegalStateException("Falta informar o nome do personagem");
        }
        if (classe == null) {
            throw new IllegalStateException("Falta informar a classe do personagem");
        }
        return new FichaDePersonagem(
                nome,
                classe,
                nivel,
                forca != null ? forca : classe.getForcaInicial(),
                destreza != null ? destreza : classe.getDestrezaInicial(),
                constituicao != null ? constituicao : classe.getConstituicaoInicial());
    }

    private int validarAtributo(String atributo, int valor) {
        if (valor < ATRIBUTO_MINIMO || valor > ATRIBUTO_MAXIMO) {
            throw new IllegalArgumentException(
                    "A " + atributo + " deve ficar entre " + ATRIBUTO_MINIMO + " e " + ATRIBUTO_MAXIMO);
        }
        return valor;
    }
}
