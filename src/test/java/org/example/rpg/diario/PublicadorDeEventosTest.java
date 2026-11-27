package org.example.rpg.diario;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PublicadorDeEventosTest {

    private PublicadorDeEventos publicador;
    private EventoDeCampanha evento;

    @BeforeEach
    public void preparar() {
        publicador = new PublicadorDeEventos();
        evento = new EventoDeCampanha(TipoDeEvento.SESSAO, "Sessao iniciada");
    }

    @Test
    public void deveAvisarTodosOsOuvintes() {
        List<EventoDeCampanha> recebidosA = new ArrayList<>();
        List<EventoDeCampanha> recebidosB = new ArrayList<>();
        publicador.registrar(recebidosA::add);
        publicador.registrar(recebidosB::add);
        publicador.publicar(evento);
        assertEquals(1, recebidosA.size());
        assertEquals(1, recebidosB.size());
    }

    @Test
    public void naoDeveRegistrarOMesmoOuvinteDuasVezes() {
        DiarioDaCampanha diario = new DiarioDaCampanha();
        publicador.registrar(diario);
        publicador.registrar(diario);
        publicador.publicar(evento);
        assertEquals(1, publicador.quantidadeDeOuvintes());
        assertEquals(1, diario.quantidade());
    }

    @Test
    public void ouvinteRemovidoNaoDeveMaisReceber() {
        DiarioDaCampanha diario = new DiarioDaCampanha();
        publicador.registrar(diario);
        publicador.remover(diario);
        publicador.publicar(evento);
        assertEquals(0, diario.quantidade());
    }

    @Test
    public void ouvinteDevePoderSeRemoverDuranteOAviso() {
        DiarioDaCampanha diario = new DiarioDaCampanha();
        OuvinteDeEventos[] umaVez = new OuvinteDeEventos[1];
        umaVez[0] = e -> publicador.remover(umaVez[0]);
        publicador.registrar(umaVez[0]);
        publicador.registrar(diario);
        publicador.publicar(evento);
        assertEquals(1, diario.quantidade());
        assertEquals(1, publicador.quantidadeDeOuvintes());
    }

    @Test
    public void deveRecusarDadosNulos() {
        assertThrows(IllegalArgumentException.class, () -> publicador.registrar(null));
        assertThrows(IllegalArgumentException.class, () -> publicador.publicar(null));
    }
}
