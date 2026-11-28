package org.example.rpg.combate;

import org.example.rpg.dados.FonteAleatoria;
import org.example.rpg.diario.EventoDeCampanha;
import org.example.rpg.diario.PublicadorDeEventos;
import org.example.rpg.diario.TipoDeEvento;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Combate {

    private final FonteAleatoria fonte;
    private final PublicadorDeEventos eventos;
    private final HistoricoDeAcoes historico = new HistoricoDeAcoes();
    private final Map<Combatente, Lado> participantes = new LinkedHashMap<>();
    private int indiceDoTurno = 0;
    private int rodada = 1;

    public Combate(FonteAleatoria fonte, PublicadorDeEventos eventos) {
        if (fonte == null || eventos == null) {
            throw new IllegalArgumentException("Fonte aleatoria e publicador de eventos sao obrigatorios");
        }
        this.fonte = fonte;
        this.eventos = eventos;
    }

    public void adicionar(Combatente combatente, Lado lado) {
        if (combatente == null || lado == null) {
            throw new IllegalArgumentException("Combatente e lado sao obrigatorios");
        }
        if (participantes.containsKey(combatente)) {
            throw new IllegalArgumentException(combatente.getNome() + " ja esta no combate");
        }
        participantes.put(combatente, lado);
    }

    public Combatente getTurnoAtual() {
        if (participantes.isEmpty()) {
            throw new IllegalStateException("Nao ha combatentes no combate");
        }
        return new ArrayList<>(participantes.keySet()).get(indiceDoTurno);
    }

    public void avancarTurno() {
        if (encerrado()) {
            return;
        }
        List<Combatente> ordem = new ArrayList<>(participantes.keySet());
        for (int tentativas = 0; tentativas < ordem.size(); tentativas++) {
            indiceDoTurno++;
            if (indiceDoTurno >= ordem.size()) {
                indiceDoTurno = 0;
                rodada++;
            }
            if (ordem.get(indiceDoTurno).podeAgir()) {
                return;
            }
        }
    }

    public void atacar(Combatente atacante, Combatente alvo) {
        validarVezDe(atacante);
        Lado ladoDoAtacante = participantes.get(atacante);
        Lado ladoDoAlvo = participantes.get(alvo);
        if (ladoDoAlvo == null) {
            throw new IllegalArgumentException("O alvo nao participa deste combate");
        }
        if (ladoDoAlvo == ladoDoAtacante) {
            throw new IllegalArgumentException(atacante.getNome() + " nao pode atacar um aliado");
        }
        if (!alvo.podeAgir()) {
            throw new IllegalArgumentException(alvo.getNome() + " ja esta fora de combate");
        }
        AcaoAtacar acao = new AcaoAtacar(atacante, alvo, fonte);
        historico.executar(acao);
        publicar(acao.getDescricao());
        if (!alvo.podeAgir()) {
            publicar(alvo.getNome() + " foi derrotado");
        }
    }

    public void curar(Combatente curandeiro, Combatente alvo, int valor) {
        validarVezDe(curandeiro);
        Lado ladoDoAlvo = participantes.get(alvo);
        if (ladoDoAlvo == null) {
            throw new IllegalArgumentException("O alvo nao participa deste combate");
        }
        if (ladoDoAlvo != participantes.get(curandeiro)) {
            throw new IllegalArgumentException(curandeiro.getNome() + " so pode curar aliados");
        }
        AcaoCurar acao = new AcaoCurar(curandeiro, alvo, valor);
        historico.executar(acao);
        publicar(acao.getDescricao());
    }

    public boolean executarTurnoAutomatico() {
        Combatente atual = getTurnoAtual();
        if (!atual.podeAgir()) {
            return false;
        }
        Optional<Combatente> alvo = atual.decidirAlvo(combatentesAtivos(participantes.get(atual).oposto()));
        if (alvo.isEmpty()) {
            return false;
        }
        atacar(atual, alvo.get());
        return true;
    }

    public boolean desfazerUltimaAcao() {
        Optional<AcaoDeCombate> ultima = historico.ultima();
        if (ultima.isEmpty()) {
            return false;
        }
        String descricao = ultima.get().getDescricao();
        historico.desfazerUltima();
        publicar("Acao desfeita: " + descricao);
        return true;
    }

    public Optional<Lado> vencedor() {
        if (combatentesDo(Lado.HEROIS).isEmpty() || combatentesDo(Lado.MONSTROS).isEmpty()) {
            return Optional.empty();
        }
        if (combatentesAtivos(Lado.HEROIS).isEmpty()) {
            return Optional.of(Lado.MONSTROS);
        }
        if (combatentesAtivos(Lado.MONSTROS).isEmpty()) {
            return Optional.of(Lado.HEROIS);
        }
        return Optional.empty();
    }

    public boolean encerrado() {
        return vencedor().isPresent();
    }

    public int getRodada() {
        return rodada;
    }

    public int quantidadeDeAcoes() {
        return historico.tamanho();
    }

    public List<Combatente> combatentesDo(Lado lado) {
        List<Combatente> resultado = new ArrayList<>();
        for (Map.Entry<Combatente, Lado> par : participantes.entrySet()) {
            if (par.getValue() == lado) {
                resultado.add(par.getKey());
            }
        }
        return resultado;
    }

    private List<Combatente> combatentesAtivos(Lado lado) {
        List<Combatente> ativos = new ArrayList<>();
        for (Combatente combatente : combatentesDo(lado)) {
            if (combatente.podeAgir()) {
                ativos.add(combatente);
            }
        }
        return ativos;
    }

    private void validarVezDe(Combatente quem) {
        if (encerrado()) {
            throw new IllegalStateException("O combate ja terminou");
        }
        if (quem == null || !participantes.containsKey(quem)) {
            throw new IllegalArgumentException("Quem age precisa participar do combate");
        }
        if (quem != getTurnoAtual()) {
            throw new IllegalStateException("Nao e o turno de " + quem.getNome());
        }
        if (!quem.podeAgir()) {
            throw new IllegalStateException(quem.getNome() + " nao pode agir");
        }
    }

    private void publicar(String descricao) {
        eventos.publicar(new EventoDeCampanha(TipoDeEvento.COMBATE, descricao));
    }
}