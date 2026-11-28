package org.example.rpg.combate;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.regras.Dano;

public class AcaoAtacar implements AcaoDeCombate {

    private final Combatente atacante;
    private final Combatente alvo;
    private final FonteAleatoria fonte;
    private boolean executada = false;
    private int vidaAntes;
    private int danoCausado;

    public AcaoAtacar(Combatente atacante, Combatente alvo, FonteAleatoria fonte) {
        if (atacante == null || alvo == null || fonte == null) {
            throw new IllegalArgumentException("Atacante, alvo e fonte aleatoria sao obrigatorios");
        }
        this.atacante = atacante;
        this.alvo = alvo;
        this.fonte = fonte;
    }

    @Override
    public void executar() {
        if (executada) {
            throw new IllegalStateException("A acao ja foi executada");
        }
        vidaAntes = alvo.getPontosDeVida();
        Dano dano = atacante.atacar(fonte);
        danoCausado = alvo.receberDano(dano);
        executada = true;
    }

    @Override
    public void desfazer() {
        if (!executada) {
            throw new IllegalStateException("A acao ainda nao foi executada");
        }
        alvo.restaurarPontosDeVida(vidaAntes);
        executada = false;
    }

    @Override
    public String getDescricao() {
        if (!executada) {
            return atacante.getNome() + " ataca " + alvo.getNome();
        }
        return atacante.getNome() + " atacou " + alvo.getNome() + " e causou " + danoCausado + " de dano";
    }

    public int getDanoCausado() {
        return danoCausado;
    }
}