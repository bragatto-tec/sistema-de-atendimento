package com.atendimento.service;

import java.util.ArrayList;

import com.atendimento.model.Chamado;
import com.atendimento.model.FilaCircular;
import com.atendimento.model.Historico;
import com.atendimento.model.Pilha;

public class CentralAtendimentoService {
    private final FilaCircular<Chamado> filaComum;
    private final Pilha<Chamado> pilhaEmergencia;
    private final ArrayList<Chamado> atendimentosAtivos;
    private final Historico historico;

    public CentralAtendimentoService() {
        this.filaComum = new FilaCircular<>(30);
        this.pilhaEmergencia = new Pilha<>(30);
        this.atendimentosAtivos = new ArrayList<>();
        this.historico = new Historico();
    }

    public String cadastrarChamado(int id, String bairro, String descricao, int nivelUrgencia) {
        if (nivelUrgencia < 1 || nivelUrgencia > 5) {
            return "Erro: Nivel de urgencia invalido. Informe um valor entre 1 e 5.";
        }

        ArrayList<Chamado> chamados = historico.getChamados();
        for (int i = 0; i < chamados.size(); i++) {
            if (chamados.get(i).getId() == id) {
                return "Erro: ja existe um chamado com o ID " + id + ". Informe outro ID.";
            }
        }

        if (nivelUrgencia >= 4 && pilhaEmergencia.isFull()) {
            return "Erro: A Pilha de Emergencia atingiu a sua capacidade maxima (30).";
        }
        if (nivelUrgencia < 4 && filaComum.isFull()) {
            return "Erro: A Fila Comum atingiu a sua capacidade maxima (30).";
        }

        char nivelUrgenciaChar = Integer.toString(nivelUrgencia).charAt(0);
        Chamado chamado = new Chamado(id, bairro, descricao, nivelUrgenciaChar, Chamado.Status.ABERTO);

        historico.registrarChamado(chamado);

        try {
            if (nivelUrgencia >= 4) {
                pilhaEmergencia.push(chamado);
            } else {
                filaComum.enqueue(chamado);
            }
            return "Sucesso: Chamado cadastrado com sucesso. ID: " + id;
        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }
    }

    public String realizarAtendimento() {
        Chamado chamado;

        try {
            Chamado proximaEmergencia = proximoEmergenciaSemRemover();
            Chamado proximoComum = proximoComumSemRemover();

            if (proximaEmergencia != null) {
                chamado = pilhaEmergencia.pop();
            } else if (proximoComum != null) {
                chamado = filaComum.dequeue();
            } else {
                return "Erro: Nao ha chamados para atendimento.";
            }
        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }

        atendimentosAtivos.add(chamado);
        historico.atualizarStatusPorId(chamado.getId(), Chamado.Status.EM_ATENDIMENTO);
        return "Sucesso: Atendimento iniciado para o chamado " + chamado.getId() + ".";
    }

    public String concluirAtendimento(int indiceEscolhido) {
        if (atendimentosAtivos.isEmpty()) {
            return "Erro: Lista de atendimentos ativa vazia.";
        }

        if (indiceEscolhido < 0 || indiceEscolhido >= atendimentosAtivos.size()) {
            return "Erro: Indice invalido.";
        }

        Chamado chamado = atendimentosAtivos.remove(indiceEscolhido);
        historico.atualizarStatusPorId(chamado.getId(), Chamado.Status.FINALIZADO);
        return "Sucesso: Atendimento concluido para o chamado ID " + chamado.getId() + ".";
    }

    public ArrayList<Chamado> obterChamadosAbertos() {
        ArrayList<Chamado> chamadosAbertos = new ArrayList<>();
        chamadosAbertos.addAll(pilhaEmergencia.getAll());
        chamadosAbertos.addAll(filaComum.getAll());
        return chamadosAbertos;
    }

    public ArrayList<Chamado> obterAtendimentosAtivos() {
        return atendimentosAtivos;
    }

    public ArrayList<Chamado> obterHistoricoCompleto() {
        return historico.getChamados();
    }

    public EstatisticaNivm obterEstatisticaNiveis() {
        ArrayList<Chamado> chamados = historico.getChamados();
        EstatisticaNivm stats = new EstatisticaNivm();

        for (int i = 0; i < chamados.size(); i++) {
            char nivel = chamados.get(i).getNivelUrgencia();
            switch (nivel) {
                case '1':
                    stats.nivel1++;
                    break;
                case '2':
                    stats.nivel2++;
                    break;
                case '3':
                    stats.nivel3++;
                    break;
                case '4':
                    stats.nivel4++;
                    break;
                case '5':
                    stats.nivel5++;
                    break;
                default:
                    // Ignora valores inesperados de nivel.
                    break;
            }
        }

        return stats;
    }

    public ArrayList<Chamado> obterChamadosPorNivel(int nivelBusca) {
        ArrayList<Chamado> chamados = historico.getChamados();
        ArrayList<Chamado> resultado = new ArrayList<>();

        char nivelBuscaChar = Integer.toString(nivelBusca).charAt(0);

        for (int i = 0; i < chamados.size(); i++) {
            Chamado c = chamados.get(i);
            if (c.getNivelUrgencia() == nivelBuscaChar) {
                resultado.add(c);
            }
        }

        return resultado;
    }

    public ArrayList<RankingBairro> rankearBairros() {
        ArrayList<Chamado> lista = historico.getChamados();
        ArrayList<String> rankNomes = new ArrayList<>();
        ArrayList<Integer> rankNum = new ArrayList<>();

        for (int i = 0; i < lista.size(); i++) {
            String bairroAtual = lista.get(i).getBairro();
            int indice = rankNomes.indexOf(bairroAtual);

            if (indice != -1) {
                int qtdAtual = rankNum.get(indice);
                rankNum.set(indice, qtdAtual + 1);
            } else {
                rankNomes.add(bairroAtual);
                rankNum.add(1);
            }
        }

        // Ordena o ranking de forma decrescente (bubble sort)
        for (int i = 0; i < rankNum.size(); i++) {
            for (int j = 0; j < rankNum.size() - 1 - i; j++) {
                if (rankNum.get(j) < rankNum.get(j + 1)) {
                    int aux = rankNum.get(j);
                    rankNum.set(j, rankNum.get(j + 1));
                    rankNum.set(j + 1, aux);

                    String auxNome = rankNomes.get(j);
                    rankNomes.set(j, rankNomes.get(j + 1));
                    rankNomes.set(j + 1, auxNome);
                }
            }
        }

        ArrayList<RankingBairro> resultado = new ArrayList<>();
        for (int i = 0; i < rankNomes.size(); i++) {
            resultado.add(new RankingBairro(i + 1, rankNomes.get(i), rankNum.get(i)));
        }

        return resultado;
    }

    public void simularCadastro() {
        cadastrarChamado(101, "Tatuape", "Comum", 2);
        cadastrarChamado(102, "Pinheiros", "Emergencia", 5);
        cadastrarChamado(103, "Bela Vista", "Comum", 3);
        cadastrarChamado(104, "Tucuruvi", "Emergencia", 4);
        cadastrarChamado(105, "Tucuruvi", "Comum", 1);
        cadastrarChamado(106, "Butanta", "Emergencia", 5);
        cadastrarChamado(107, "Mooca", "Emergencia", 5);
        cadastrarChamado(108, "Higienopolis", "Emergencia", 4);
        cadastrarChamado(109, "Higienopolis", "Comum", 2);
        cadastrarChamado(110, "Higienopolis", "Emergencia", 4);
    }

    private Chamado proximoEmergenciaSemRemover() throws Exception {
        if (pilhaEmergencia.isEmpty()) {
            return null;
        }
        return pilhaEmergencia.topo();
    }

    private Chamado proximoComumSemRemover() throws Exception {
        if (filaComum.isEmpty()) {
            return null;
        }
        return filaComum.front();
    }

    // Classes internas para DTOs
    public static class EstatisticaNivm {
        public int nivel1 = 0;
        public int nivel2 = 0;
        public int nivel3 = 0;
        public int nivel4 = 0;
        public int nivel5 = 0;
    }

    public static class RankingBairro {
        public int posicao;
        public String bairro;
        public int totalChamados;

        public RankingBairro(int posicao, String bairro, int totalChamados) {
            this.posicao = posicao;
            this.bairro = bairro;
            this.totalChamados = totalChamados;
        }
    }
}
