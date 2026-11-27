package org.example.rpg.diario;

/** Algo que aconteceu na mesa e merece ser registrado. */
public final class EventoDeCampanha {

    private final TipoDeEvento tipo;
    private final String descricao;

    public EventoDeCampanha(TipoDeEvento tipo, String descricao) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo do evento e obrigatorio");
        }
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descricao do evento e obrigatoria");
        }
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public TipoDeEvento getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return "[" + tipo + "] " + descricao;
    }
}
