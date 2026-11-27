package org.example.rpg.diario;

import java.util.ArrayList;
import java.util.List;

public class PublicadorDeEventos {

    private final List<OuvinteDeEventos> ouvintes = new ArrayList<>();

    public void registrar(OuvinteDeEventos ouvinte) {
        if (ouvinte == null) {
            throw new IllegalArgumentException("O ouvinte e obrigatorio");
        }
        if (!ouvintes.contains(ouvinte)) {
            ouvintes.add(ouvinte);
        }
    }

    public void remover(OuvinteDeEventos ouvinte) {
        ouvintes.remove(ouvinte);
    }

    public void publicar(EventoDeCampanha evento) {
        if (evento == null) {
            throw new IllegalArgumentException("O evento e obrigatorio");
        }
        // percorre uma copia para que um ouvinte possa se remover durante o aviso
        for (OuvinteDeEventos ouvinte : new ArrayList<>(ouvintes)) {
            ouvinte.aoOcorrer(evento);
        }
    }

    public int quantidadeDeOuvintes() {
        return ouvintes.size();
    }
}
