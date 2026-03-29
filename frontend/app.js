// App.js - Lógica da aplicação frontend

// Elementos DOM
const navBtns = document.querySelectorAll('.nav-btn');
const sections = document.querySelectorAll('.section');

// Event Listeners para Navegação
navBtns.forEach(btn => {
    btn.addEventListener('click', (e) => {
        navBtns.forEach(b => b.classList.remove('active'));
        sections.forEach(s => s.classList.remove('active'));

        e.target.classList.add('active');
        const sectionId = e.target.getAttribute('data-section');
        document.getElementById(sectionId).classList.add('active');
    });
});

// ==================== DASHBOARD ====================
async function atualizarChamadosAbertos() {
    try {
        const dados = await obterChamadosAbertosAPI();
        document.getElementById('total-abertos').textContent = dados.total;

        const container = document.getElementById('proximos-chamados');
        if (dados.chamados.length === 0) {
            container.innerHTML = '<p class="empty-message">Nenhum chamado aberto</p>';
        } else {
            container.innerHTML = dados.chamados.map((chamado, idx) => `
                <div class="chamado-item nivel-${chamado.nivelUrgencia}">
                    <div class="chamado-header">
                        <span class="chamado-id">ID: ${chamado.id}</span>
                        <span class="urgencia-badge nivel-${chamado.nivelUrgencia}">Nível ${chamado.nivelUrgencia}</span>
                    </div>
                    <div class="chamado-body">
                        <p><strong>Bairro:</strong> ${chamado.bairro}</p>
                        <p><strong>Descrição:</strong> ${chamado.descricao}</p>
                        <p><strong>Status:</strong> ${chamado.status}</p>
                    </div>
                </div>
            `).join('');
        }
    } catch (erro) {
        mostrarErro('Erro ao carregar chamados abertos', erro);
    }
}

async function atualizarAtendimentosAtivos() {
    try {
        const dados = await obterAtendimentosAtivosAPI();
        document.getElementById('total-ativos').textContent = dados.total;

        const container = document.getElementById('em-atendimento');
        if (dados.chamados.length === 0) {
            container.innerHTML = '<p class="empty-message">Nenhum atendimento em andamento</p>';
        } else {
            container.innerHTML = dados.chamados.map((chamado, idx) => `
                <div class="chamado-item nivel-${chamado.nivelUrgencia}">
                    <div class="chamado-header">
                        <span class="chamado-id">ID: ${chamado.id}</span>
                        <span class="urgencia-badge nivel-${chamado.nivelUrgencia}">Nível ${chamado.nivelUrgencia}</span>
                    </div>
                    <div class="chamado-body">
                        <p><strong>Bairro:</strong> ${chamado.bairro}</p>
                        <p><strong>Status:</strong> ${chamado.status}</p>
                    </div>
                </div>
            `).join('');
        }
    } catch (erro) {
        mostrarErro('Erro ao carregar atendimentos ativos', erro);
    }
}

async function atualizarHistorico() {
    try {
        const dados = await obterHistoricoCompletoAPI();
        document.getElementById('total-historico').textContent = dados.total;
    } catch (erro) {
        mostrarErro('Erro ao carregar histórico', erro);
    }
}

// ==================== CRIAR CHAMADO ====================
async function criarChamado(event) {
    event.preventDefault();

    const id = document.getElementById('id').value;
    const bairro = document.getElementById('bairro').value;
    const descricao = document.getElementById('descricao').value;
    const nivelUrgencia = document.querySelector('input[name="nivelUrgencia"]:checked').value;

    try {
        const resultado = await criarChamadoAPI(parseInt(id), bairro, descricao, parseInt(nivelUrgencia));

        const elemento = document.getElementById('resultado-chamado');
        if (resultado.sucesso) {
            elemento.className = 'resultado-message sucesso';
            elemento.textContent = resultado.mensagem;
            document.getElementById('form-chamado').reset();
            atualizarChamadosAbertos();
        } else {
            elemento.className = 'resultado-message erro';
            elemento.textContent = resultado.mensagem;
        }
    } catch (erro) {
        mostrarErro('Erro ao criar chamado', erro);
    }
}

// ==================== ATENDIMENTO ====================
async function realizarAtendimento() {
    try {
        const resultado = await realizarAtendimentoAPI();

        const elemento = document.getElementById('resultado-atendimento');
        if (resultado.sucesso) {
            elemento.className = 'resultado-message sucesso';
            elemento.textContent = resultado.mensagem;
            atualizarAtendimentosAtivos();
            carregarAtendimentosParaConcluir();
        } else {
            elemento.className = 'resultado-message erro';
            elemento.textContent = resultado.mensagem;
        }
    } catch (erro) {
        mostrarErro('Erro ao realizar atendimento', erro);
    }
}

async function carregarAtendimentosParaConcluir() {
    try {
        const dados = await obterAtendimentosAtivosAPI();

        const container = document.getElementById('atendimentos-lista');
        if (dados.chamados.length === 0) {
            container.innerHTML = '<p class="empty-message">Nenhum atendimento em andamento</p>';
        } else {
            container.innerHTML = dados.chamados.map((chamado, idx) => `
                <div class="chamado-item nivel-${chamado.nivelUrgencia}">
                    <div class="chamado-header">
                        <span class="chamado-id">ID: ${chamado.id} (Índice: ${idx})</span>
                        <span class="urgencia-badge nivel-${chamado.nivelUrgencia}">Nível ${chamado.nivelUrgencia}</span>
                    </div>
                    <div class="chamado-body">
                        <p><strong>Bairro:</strong> ${chamado.bairro}</p>
                        <p><strong>Descrição:</strong> ${chamado.descricao}</p>
                    </div>
                </div>
            `).join('');
        }

        // Atualizar select
        const select = document.getElementById('indice-concluir');
        select.innerHTML = '<option value="">-- Selecione um atendimento --</option>';
        dados.chamados.forEach((chamado, idx) => {
            const option = document.createElement('option');
            option.value = idx;
            option.textContent = `ID ${chamado.id} - ${chamado.bairro}`;
            select.appendChild(option);
        });
    } catch (erro) {
        mostrarErro('Erro ao carregar atendimentos', erro);
    }
}

async function concluirSelecionado() {
    const indice = document.getElementById('indice-concluir').value;
    if (indice === '') {
        alert('Selecione um atendimento para concluir');
        return;
    }

    try {
        const resultado = await concluirAtendimentoAPI(parseInt(indice));

        const elemento = document.getElementById('resultado-conclusao');
        if (resultado.sucesso) {
            elemento.className = 'resultado-message sucesso';
            elemento.textContent = resultado.mensagem;
            carregarAtendimentosParaConcluir();
            atualizarAtendimentosAtivos();
        } else {
            elemento.className = 'resultado-message erro';
            elemento.textContent = resultado.mensagem;
        }
    } catch (erro) {
        mostrarErro('Erro ao concluir atendimento', erro);
    }
}

// ==================== HISTÓRICO ====================
async function carregarHistoricoCompleto() {
    try {
        const dados = await obterHistoricoCompletoAPI();
        exibirHistorico(dados.chamados);
    } catch (erro) {
        mostrarErro('Erro ao carregar histórico', erro);
    }
}

function exibirHistorico(chamados) {
    const container = document.getElementById('historico-lista');

    if (chamados.length === 0) {
        container.innerHTML = '<p class="empty-message">Nenhum chamado no histórico</p>';
    } else {
        container.innerHTML = `
            <table class="chamados-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Bairro</th>
                        <th>Descrição</th>
                        <th>Nível</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    ${chamados.map(chamado => `
                        <tr class="status-${chamado.status.toLowerCase().replace('_', '-')}">
                            <td>${chamado.id}</td>
                            <td>${chamado.bairro}</td>
                            <td>${chamado.descricao}</td>
                            <td><span class="urgencia-badge nivel-${chamado.nivelUrgencia}">Nível ${chamado.nivelUrgencia}</span></td>
                            <td>${chamado.status}</td>
                        </tr>
                    `).join('')}
                </tbody>
            </table>
        `;
    }
}

function filtrarHistorico() {
    const filtro = document.getElementById('busca-historico').value.toLowerCase();
    const rows = document.querySelectorAll('#historico-lista table tbody tr');

    rows.forEach(row => {
        const id = row.cells[0].textContent.toLowerCase();
        const bairro = row.cells[1].textContent.toLowerCase();

        if (id.includes(filtro) || bairro.includes(filtro)) {
            row.style.display = '';
        } else {
            row.style.display = 'none';
        }
    });
}

// ==================== RELATÓRIOS ====================
async function carregarEstatisticas() {
    try {
        const dados = await obterEstatisticasAPI();

        document.getElementById('stat-nivel1').textContent = dados.nivel1;
        document.getElementById('stat-nivel2').textContent = dados.nivel2;
        document.getElementById('stat-nivel3').textContent = dados.nivel3;
        document.getElementById('stat-nivel4').textContent = dados.nivel4;
        document.getElementById('stat-nivel5').textContent = dados.nivel5;
    } catch (erro) {
        mostrarErro('Erro ao carregar estatísticas', erro);
    }
}

async function carregarRankingBairros() {
    try {
        const dados = await obterRankingBairrosAPI();

        const container = document.getElementById('ranking-bairros');
        if (dados.ranking.length === 0) {
            container.innerHTML = '<p class="empty-message">Nenhum dado de ranking</p>';
        } else {
            container.innerHTML = `
                <table class="ranking-table">
                    <thead>
                        <tr>
                            <th>Posição</th>
                            <th>Bairro</th>
                            <th>Total de Chamados</th>
                        </tr>
                    </thead>
                    <tbody>
                        ${dados.ranking.map(item => `
                            <tr>
                                <td class="posicao">${item.posicao}</td>
                                <td>${item.bairro}</td>
                                <td class="total">${item.totalChamados}</td>
                            </tr>
                        `).join('')}
                    </tbody>
                </table>
            `;
        }
    } catch (erro) {
        mostrarErro('Erro ao carregar ranking de bairros', erro);
    }
}

async function buscarPorNivel() {
    const nivel = document.getElementById('filtro-nivel').value;
    if (nivel === '') {
        alert('Selecione um nível de urgência');
        return;
    }

    try {
        const dados = await obterChamadosPorNivelAPI(parseInt(nivel));

        const container = document.getElementById('resultado-busca-nivel');
        if (dados.chamados.length === 0) {
            container.innerHTML = '<p class="empty-message">Nenhum chamado encontrado para este nível</p>';
        } else {
            container.innerHTML = `
                <p style="margin-bottom: 15px;"><strong>Total encontrado: ${dados.total}</strong></p>
                <table class="chamados-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Bairro</th>
                            <th>Descrição</th>
                            <th>Nível</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        ${dados.chamados.map(chamado => `
                            <tr>
                                <td>${chamado.id}</td>
                                <td>${chamado.bairro}</td>
                                <td>${chamado.descricao}</td>
                                <td><span class="urgencia-badge nivel-${chamado.nivelUrgencia}">Nível ${chamado.nivelUrgencia}</span></td>
                                <td>${chamado.status}</td>
                            </tr>
                        `).join('')}
                    </tbody>
                </table>
            `;
        }
    } catch (erro) {
        mostrarErro('Erro ao buscar chamados por nível', erro);
    }
}

// ==================== SIMULAÇÃO ====================
async function executarSimulacao() {
    try {
        const resultado = await simularCadastroAPI();

        const elemento = document.getElementById('resultado-simulacao');
        elemento.className = 'resultado-message sucesso';
        elemento.textContent = resultado.mensagem;

        setTimeout(() => {
            atualizarChamadosAbertos();
            atualizarHistorico();
        }, 500);
    } catch (erro) {
        mostrarErro('Erro ao executar simulação', erro);
    }
}

// ==================== UTILITÁRIOS ====================
function mostrarErro(titulo, erro) {
    console.error(titulo, erro);
    alert(titulo + '\n\nVerifique o console para mais detalhes.');
}

// Inicializar ao carregar a página
document.addEventListener('DOMContentLoaded', () => {
    atualizarChamadosAbertos();
    atualizarAtendimentosAtivos();
    atualizarHistorico();
});
