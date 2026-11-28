package org.example.rpg.combate;

public class AcaoCurar implements AcaoDeCombate {

    private final Combatente curandeiro;
    private final Combatente alvo;
    private final int valor;
    private boolean executada = false;
    private int vidaAntes;
    private int recuperado;

    public AcaoCurar(Combatente curandeiro, Combatente alvo, int valor) {
        if (curandeiro == null || alvo == null) {
            throw new IllegalArgumentException("Curandeiro e alvo sao obrigatorios");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("A cura deve ser maior que zero");
        }
        this.curandeiro = curandeiro;
        this.alvo = alvo;
        this.valor = valor;
    }

    @Override
    public void executar() {
        if (executada) {
            throw new IllegalStateException("A acao ja foi executada");
        }
        vidaAntes = alvo.getPontosDeVida();
        recuperado = alvo.curar(valor);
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
            return curandeiro.getNome() + " cura " + alvo.getNome();
        }
        return curandeiro.getNome() + " curou " + alvo.getNome() + " em " + recuperado + " pontos de vida";
    }
}