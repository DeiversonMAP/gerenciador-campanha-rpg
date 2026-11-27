package org.example.rpg.diario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Ouvinte que escreve cada evento como uma linha do diario, na ordem em que aconteceram. */
public class DiarioDaCampanha implements OuvinteDeEventos {

    private final List<EventoDeCampanha> eventos = new ArrayList<>();

    @Override
    public void aoOcorrer(EventoDeCampanha evento) {
        eventos.add(evento);
    }

    public List<String> getEntradas() {
        List<String> entradas = new ArrayList<>();
        for (int i = 0; i < eventos.size(); i++) {
            entradas.add((i + 1) + ". " + eventos.get(i));
        }
        return Collections.unmodifiableList(entradas);
    }

    public List<EventoDeCampanha> eventosDoTipo(TipoDeEvento tipo) {
        List<EventoDeCampanha> filtrados = new ArrayList<>();
        for (EventoDeCampanha evento : eventos) {
            if (evento.getTipo() == tipo) {
                filtrados.add(evento);
            }
        }
        return filtrados;
    }

    public int quantidade() {
        return eventos.size();
    }
}
