package org.example.rpg.combate;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.regras.Dano;

import java.util.List;
import java.util.Optional;

public interface Combatente {

    String getNome();

    int getPontosDeVida();

    int getPontosDeVidaMaximos();

    boolean podeAgir();

    Dano atacar(FonteAleatoria fonte);

    int receberDano(Dano dano);

    int curar(int valor);

    void restaurarPontosDeVida(int pontos);

    default Optional<Combatente> decidirAlvo(List<Combatente> inimigos) {
        return Optional.empty();
    }
}
