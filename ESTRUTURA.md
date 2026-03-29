# 📁 Estrutura Completa do Projeto

## 🎯 Visão Geral

O projeto foi desenvolvido em **3 camadas principais**:

1. **Backend Console** - Versão CLI original (mantida como referência)
2. **Backend API REST** - Versão moderna com Spring Boot
3. **Frontend Web** - Interface responsiva em HTML/CSS/JavaScript

---

## 📂 Estrutura de Arquivos Detalhada

### 📁 Raiz do Projeto

```
sistema-de-atendimento-main/
├── README.md                    # Documentação principal do projeto
├── QUICKSTART.md                # Guia de início rápido
├── ESTRUTURA.md                 # Este arquivo
├── API_EXEMPLOS.json            # Exemplos de requisições à API
├── .gitignore                   # Configurações Git
├── start.bat                    # Script de inicialização (Windows)
└── start.sh                     # Script de inicialização (Linux/Mac)
```

---

### 📁 Backend Original (CLI Console)

```
sistema-de-atendimento-main/
└── sistema-de-atendimento-main/
    ├── Main.java                # Menu principal (CLI)
    ├── CentralAtendimento.java  # Lógica principal de negócios
    ├── Chamado.java             # Classe que representa um chamado
    ├── FilaCircular.java        # Estrutura Fila Circular (FIFO)
    ├── Pilha.java               # Estrutura Pilha (LIFO)
    └── Historico.java           # Gerenciador de histórico
```

**Descrição:**

- Versão original desenvolvida em linha de comando
- Usa `Scanner` para entrada de usuário
- Mantida como referência educacional

---

### 📁 Backend API REST (Spring Boot)

```
backend-api/
├── pom.xml                      # Configuração Maven e dependências
├── src/
│   ├── main/
│   │   ├── java/com/atendimento/
│   │   │   ├── AtendimentoApplication.java
│   │   │   │   └── Classe principal da aplicação Spring Boot
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   └── ChamadoController.java
│   │   │   │       └── REST endpoints para operações de chamados
│   │   │   │
│   │   │   ├── service/
│   │   │   │   └── CentralAtendimentoService.java
│   │   │   │       └── Lógica de negócios (reutiliza estrutura original)
│   │   │   │
│   │   │   └── model/
│   │   │       ├── Chamado.java
│   │   │       ├── FilaCircular.java
│   │   │       ├── Pilha.java
│   │   │       └── Historico.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │           └── Configurações do Spring Boot
│   │
│   └── test/
│       └── (testes unitários - a adicionar)
```

**Componentes Principais:**

- **AtendimentoApplication.java**
  - Classe principal com `@SpringBootApplication`
  - Inicia a aplicação Spring Boot
- **ChamadoController.java**
  - Rest controller com endpoints
  - Anotações: `@RestController`, `@CrossOrigin`
  - Mapeia requisições HTTP para métodos
- **CentralAtendimentoService.java**
  - Implementa toda lógica de negócios
  - Reutiliza as estruturas de dados originais
  - Classes internas para DTOs

- **Models**
  - Classes reutilizadas do backend original
  - Adicionado método `getAll()` em List Container para compatibilidade

---

### 📁 Frontend Web

```
frontend/
├── index.html                   # Página HTML principal
│   └── Estrutura semântica com seções
│   └── Links para CSS e JS
│
├── styles.css                   # Estilização completa
│   ├── Variáveis CSS (cores, fontes)
│   ├── Layout responsivo (Grid, Flexbox)
│   ├── Componentes (cards, botões, tabelas)
│   ├── Temas por nível de urgência
│   └── Media queries para mobile
│
├── app.js                       # Lógica da aplicação
│   ├── Navegação entre seções
│   ├── Manipulação do DOM
│   ├── Eventos de formulários
│   ├── Atualização de interfaces
│   └── Tratamento de erros
│
└── api.js                       # Camada de comunicação com backend
    ├── Configuração de URL base
    ├── Função genérica de requisição
    ├── Métodos para cada endpoint
    └── Tratamento de respostas
```

**Funcionalidades:**

1. **Dashboard (index.html - seção dashboard)**
   - Exibe estatísticas gerais
   - Lista próximos chamados
   - Mostra atendimentos em andamento

2. **Criar Chamado (index.html - seção criar-chamado)**
   - Formulário com validação
   - Seletor visual de urgência
   - Feedback de sucesso/erro

3. **Gerenciar Atendimento (index.html - seção atendimento)**
   - Iniciar próximo atendimento
   - Concluir atendimento específico
   - Lista de atendimentos ativos

4. **Histórico (index.html - seção historico)**
   - Tabela com todos os chamados
   - Busca/filtro por ID ou bairro
   - Codificação por status

5. **Relatórios (index.html - seção relatorios)**
   - Estatísticas por nível
   - Ranking de bairros
   - Busca por nível de urgência

6. **Simulação (index.html - seção simulacao)**
   - Carrega dados de teste
   - 10 chamados pré-definidos

---

## 🔄 Fluxo de Dados

```
Frontend (HTML/CSS/JS)
    ↓
Fetch API (JSON)
    ↓
Backend API (Spring Boot)
    ↓
CentralAtendimentoService
    ↓
Estruturas de Dados
    ↓
Resposta JSON
    ↓
Atualiza UI
```

---

## 📊 Estruturas de Dados Utilizadas

### Fila Circular (Chamados Comuns)

- **Localização:** `model/FilaCircular.java`
- **Implementação:** Array com ponteiros (inicio, fim)
- **FIFO**: First In, First Out
- **Capacidade:** 30 items max
- **Métodos:**
  - `enqueue(T e)` - Adiciona no final
  - `dequeue()` - Remove do início
  - `front()` - Consulta próximo sem remover

### Pilha (Emergências)

- **Localização:** `model/Pilha.java`
- **Implementação:** Array com ponteiro (topoPilha)
- **LIFO**: Last In, First Out
- **Capacidade:** 30 items max
- **Métodos:**
  - `push(T e)` - Adiciona no topo
  - `pop()` - Remove do topo
  - `topo()` - Consulta topo sem remover

### ArrayList (Histórico)

- **Localização:** `model/Historico.java`
- **Implementação:** Dinâmica
- **Crescimento:** Ilimitado
- **Métodos:**
  - `registrarChamado()` - Adiciona chamado
  - `atualizarStatusPorId()` - Atualiza status
  - `getChamados()` - Retorna lista

---

## 🚀 Endpoints REST

### Estrutura de Resposta

```json
{
  "mensagem": "Sucesso: Chamado cadastrado com sucesso. ID: 1001",
  "sucesso": true,
  "dados": {}
}
```

### Listagem Completa

- `POST /chamados/criar` - Novo chamado
- `GET /chamados/abertos` - Chamados não atendidos
- `GET /chamados/ativos` - Em atendimento
- `GET /chamados/historico` - Histórico completo
- `GET /chamados/por-nivel/{nivel}` - Por urgência
- `POST /chamados/realizar-atendimento` - Iniciar atendimento
- `POST /chamados/concluir/{indice}` - Concluir
- `GET /chamados/estatisticas` - Contagem por nível
- `GET /chamados/ranking-bairros` - Ranking
- `POST /chamados/simular` - Dados de teste

---

## 🛠️ Tecnologias Utilizadas

### Backend

- **Java 11+**
- **Spring Boot 3.1**
- **Maven 3.6+**

### Frontend

- **HTML5** (semântica)
- **CSS3** (Grid, Flexbox, gradientes)
- **JavaScript ES6** (Fetch API, async/await)

### Padrões

- **REST** (API design)
- **MVC** (Model-View-Controller)
- **DTO** (Data Transfer Object)

---

## 📝 Configurações

### application.properties

```properties
spring.application.name=sistema-atendimento-api
server.port=8080
server.servlet.context-path=/api
```

### pom.xml - Dependências

- `spring-boot-starter-web` - REST API
- `spring-boot-starter-test` - Testes
- `lombok` - Reduz boilerplate

---

## 🎓 Conceitos Educacionais

Este projeto demonstra:

1. **Estruturas de Dados**
   - Filas circulares
   - Pilhas
   - ArrayLists

2. **Padrões de Arquitetura**
   - MVC
   - Three-tier architecture

3. **APIs REST**
   - Endpoints semânticos
   - Tratamento de erros
   - CORS

4. **Frontend Moderno**
   - DOM manipulation
   - Fetch API
   - Responsividade

5. **Boas Práticas**
   - Separação de responsabilidades
   - Tratamento de exceções
   - Validação de entrada

---

## 📦 Como Estender

### Adicionar Novo Endpoint

1. Método em `CentralAtendimentoService`
2. Mapear em `ChamadoController` com `@PostMapping` ou `@GetMapping`
3. Criar formulário/botão em `index.html`
4. Adicionar função em `app.js`
5. Adicionar método em `api.js`

### Adicionar Validação

- Backend: Adicionar em `ChamadoController`
- Frontend: Validar em `app.js` antes de enviar

### Persistência (Banco de Dados)

- Adicionar Spring Data JPA
- Criar repository interfaces
- Substituir ArrayList por banco

---

## 🔗 Referências Rápidas

| Arquivo                          | Função        | Modificar para            |
| -------------------------------- | ------------- | ------------------------- |
| `ChamadoController.java`         | Endpoints     | Adicionar novos endpoints |
| `CentralAtendimentoService.java` | Lógica        | Algoritmos diferentes     |
| `index.html`                     | Layout        | Novo design               |
| `styles.css`                     | Design        | Tema diferente            |
| `app.js`                         | Comportamento | Novos eventos             |
| `api.js`                         | Comunicação   | Mudar endpoint            |

---

**Desenvolvido com foco em educação e demonstração de conceitos!** 🎓
