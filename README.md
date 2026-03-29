# 🚨 Sistema de Atendimento de Emergência Urbana

Um sistema completo de gestão de chamados de emergência com interface web moderna e API REST em Java/Spring Boot.

## 📋 Características

- ✅ **Cadastro de Chamados**: Criar novos chamados de emergência
- ✅ **Priorização Automática**: Sistema LIFO para emergências e FIFO para chamados comuns
- ✅ **Gerenciamento de Atendimento**: Iniciar e concluir atendimentos
- ✅ **Histórico Completo**: Rastreamento de todos os chamados
- ✅ **Relatórios e Análises**: Estatísticas por nível de urgência e ranking de bairros
- ✅ **Interface Web Responsiva**: Dashboard interativo com suporte a mobile
- ✅ **API REST**: Endpoints completamente documentados

## 🏗️ Arquitetura

### Backend

- **Linguagem**: Java 11+
- **Framework**: Spring Boot 3.1
- **Estrutura de Dados**:
  - Fila Circular (chamados comuns)
  - Pilha (chamados de emergência)
  - ArrayList (histórico)

### Frontend

- **HTML5** com layout responsivo
- **CSS3** com design moderno e gradientes
- **JavaScript** com Fetch API para comunicação com backend

## 📦 Estrutura do Projeto

```
sistema-de-atendimento-main/
├── sistema-de-atendimento-main/          # Backend original (CLI)
│   ├── Main.java
│   ├── CentralAtendimento.java
│   ├── Chamado.java
│   ├── FilaCircular.java
│   ├── Pilha.java
│   └── Historico.java
│
├── backend-api/                          # Backend REST (Spring Boot)
│   ├── pom.xml
│   └── src/main/java/com/atendimento/
│       ├── AtendimentoApplication.java
│       ├── controller/
│       │   └── ChamadoController.java
│       ├── service/
│       │   └── CentralAtendimentoService.java
│       └── model/
│           ├── Chamado.java
│           ├── FilaCircular.java
│           ├── Pilha.java
│           └── Historico.java
│
└── frontend/                             # Interface Web
    ├── index.html
    ├── app.js
    ├── api.js
    └── styles.css
```

## 🚀 Instalação e Execução

### Pré-requisitos

- **Java JDK 11 ou superior**
- **Maven 3.6+**
- **Navegador moderno** (Chrome, Firefox, Edge, Safari)

### 1️⃣ Compilar e Executar o Backend

```bash
# Navegue para o diretório do backend
cd backend-api

# Compile e execute com Maven
mvn clean install
mvn spring-boot:run

# Ou se preferir, compile e execute via JAR
mvn clean package
java -jar target/sistema-atendimento-api-1.0.0.jar
```

O servidor estará disponível em: `http://localhost:8080/api`

### 2️⃣ Abrir o Frontend

```bash
# Opção 1: Abrir o arquivo HTML diretamente no navegador
# Navegue até a pasta frontend e abra index.html no navegador

# Opção 2: Usar um servidor web local (recomendado)
cd frontend

# Se tiver Python 3 instalado:
python -m http.server 8000

# Se tiver Python 2:
python -m SimpleHTTPServer 8000

# Se tiver Node.js com http-server:
npx http-server
```

Acesse: `http://localhost:8000` (ajuste a porta conforme necessário)

## 📡 Endpoints da API

### Chamados

| Método | Endpoint                             | Descrição                  |
| ------ | ------------------------------------ | -------------------------- |
| POST   | `/api/chamados/criar`                | Criar novo chamado         |
| GET    | `/api/chamados/abertos`              | Listar chamados abertos    |
| GET    | `/api/chamados/ativos`               | Listar atendimentos ativos |
| GET    | `/api/chamados/historico`            | Obter histórico completo   |
| GET    | `/api/chamados/por-nivel/{nivel}`    | Buscar por nível           |
| POST   | `/api/chamados/realizar-atendimento` | Iniciar atendimento        |
| POST   | `/api/chamados/concluir/{indice}`    | Concluir atendimento       |
| GET    | `/api/chamados/estatisticas`         | Obter estatísticas         |
| GET    | `/api/chamados/ranking-bairros`      | Ranking de bairros         |
| POST   | `/api/chamados/simular`              | Executar simulação         |

## 🎯 Como Usar

### 📝 Criar um Chamado

1. Clique na aba **"Criar Chamado"**
2. Preencha os dados:
   - **ID**: Identificador único
   - **Bairro**: Local do incidente
   - **Descrição**: Detalhe do problema
   - **Nível de Urgência**: De 1 (baixo) a 5 (crítico)
3. Clique em "Cadastrar Chamado"

### 📞 Realizar Atendimento

1. Vá até **"Gerenciar Atendimento"**
2. Clique em **"Realizar Atendimento"** (prioriza emergências)
3. O chamado será movido para "Em Atendimento"

### ✅ Concluir Atendimento

1. Em **"Gerenciar Atendimento"**
2. Selecione um atendimento ativo
3. Clique em **"Concluir Atendimento"**

### 📊 Ver Relatórios

1. Clique em **"Relatórios"**
2. Visualize:
   - **Estatísticas** por nível de urgência
   - **Ranking de bairros** com mais chamados
   - **Busca por nível** de urgência

### 🧪 Executar Simulação

1. Vá até **"Simulação"**
2. Clique em **"Executar Simulação"**
3. 10 chamados de teste serão criados automaticamente

## 🔍 Níveis de Urgência

| Nível | Cor         | Tipo       | Estrutura |
| ----- | ----------- | ---------- | --------- |
| 1     | 🔵 Azul     | Baixo      | Fila      |
| 2     | 🟡 Amarelo  | Médio      | Fila      |
| 3     | 🟠 Laranja  | Alto       | Fila      |
| 4     | 🔴 Vermelho | Emergência | Pilha     |
| 5     | ⚫ Preto    | Crítico    | Pilha     |

## 🏗️ Detalhes da Implementação

### Estrutura de Dados Utilizada

**Fila Circular (Chamados Comuns - Níveis 1-3)**

- Implementa FIFO (First In, First Out)
- Mantem ordem de chegada
- Capacidade máxima: 30 itens

**Pilha (Emergências - Níveis 4-5)**

- Implementa LIFO (Last In, First Out)
- Prioriza último caso crítico recebido
- Capacidade máxima: 30 itens

**ArrayList (Histórico)**

- Mantém registro de todos os chamados
- Permite rastreamento completo
- Sem limite de capacidade

## 🐛 Troubleshooting

### Erro: "Connection refused" / API não responde

1. Verifique se o backend está rodando
2. Confirme que está na porta 8080
3. Verifique o firewall

### Erro: CORS (Cross-Origin)

A API está configurada com CORS permitindo:

- `@CrossOrigin(origins = "*")`

Se necessário, ajuste em `ChamadoController.java`

### Frontend não conecta ao backend

1. Verifique a URL em `api.js`: `const API_BASE_URL = 'http://localhost:8080/api'`
2. Se o backend está em outra porta, atualize esta constante

## 📝 Notas de Desenvolvimento

- O sistema foi desenvolvido com foco em didática
- Estruturas de dados implementadas manualmente (sem Collections avançadas)
- API REST segue padrões RESTful
- Frontend é vanilla JavaScript (sem frameworks)

## 🤝 Contribuições

Este é um projeto educacional. Sinta-se livre para estudar, modificar e melhorar!

## 📄 Licença

Código aberto para fins educacionais.

---

**Desenvolvido com ❤️ para demonstrar sistema de atendimento de emergência urbana**
