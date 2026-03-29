// Configuração da API
const API_BASE_URL = 'http://localhost:8080/api';

// Funções de requisição à API
async function fazerRequisicao(metodo, endpoint, dados = null) {
    try {
        const opcoes = {
            method: metodo,
            headers: {
                'Content-Type': 'application/json',
            }
        };

        if (dados) {
            opcoes.body = JSON.stringify(dados);
        }

        const resposta = await fetch(`${API_BASE_URL}${endpoint}`, opcoes);

        if (!resposta.ok) {
            throw new Error(`Erro na requisição: ${resposta.status}`);
        }

        return await resposta.json();
    } catch (erro) {
        console.error('Erro na requisição:', erro);
        throw erro;
    }
}

// Chamado
async function criarChamadoAPI(id, bairro, descricao, nivelUrgencia) {
    return await fazerRequisicao('POST', '/chamados/criar', {
        id,
        bairro,
        descricao,
        nivelUrgencia
    });
}

async function obterChamadosAbertosAPI() {
    return await fazerRequisicao('GET', '/chamados/abertos');
}

async function obterAtendimentosAtivosAPI() {
    return await fazerRequisicao('GET', '/chamados/ativos');
}

async function obterHistoricoCompletoAPI() {
    return await fazerRequisicao('GET', '/chamados/historico');
}

async function obterChamadosPorNivelAPI(nivel) {
    return await fazerRequisicao('GET', `/chamados/por-nivel/${nivel}`);
}

async function realizarAtendimentoAPI() {
    return await fazerRequisicao('POST', '/chamados/realizar-atendimento');
}

async function concluirAtendimentoAPI(indice) {
    return await fazerRequisicao('POST', `/chamados/concluir/${indice}`);
}

async function obterEstatisticasAPI() {
    return await fazerRequisicao('GET', '/chamados/estatisticas');
}

async function obterRankingBairrosAPI() {
    return await fazerRequisicao('GET', '/chamados/ranking-bairros');
}

async function simularCadastroAPI() {
    return await fazerRequisicao('POST', '/chamados/simular');
}
