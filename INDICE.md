# 📑 ÍNDICE COMPLETO DO PROJETO

## 🎯 Comece Aqui

### Novo no Projeto?

1. Leia: **[QUICKSTART.md](QUICKSTART.md)** ⏱️ 5 minutos
2. Execute: `start.bat` ou `start.sh`
3. Abra: `http://localhost:8000`

### Quer Entender a Arquitetura?

1. Leia: **[ESTRUTURA.md](ESTRUTURA.md)** 📐 20 minutos
2. Explore: `/backend-api/src/main/java`
3. Explore: `/frontend/`

### Precisa Testar a API?

1. Consulte: **[API_EXEMPLOS.json](API_EXEMPLOS.json)** 🔌
2. Use: `curl` ou Postman
3. Endpoint: `http://localhost:8080/api`

### Tem Algum Problema?

1. Leia: **[NOTAS_IMPORTANTES.md](NOTAS_IMPORTANTES.md)** ⚠️
2. Consulte seção "SOS"
3. Verifique checklist

---

## 📚 Documentação Completa

### 📖 Documentos Principais

| Arquivo                                          | Descrição                     | Tempo  | Públicoalvo     |
| ------------------------------------------------ | ----------------------------- | ------ | --------------- |
| **[README.md](README.md)**                       | Documentação oficial completa | 15 min | Todos           |
| **[QUICKSTART.md](QUICKSTART.md)**               | Guia de início rápido         | 5 min  | Iniciantes      |
| **[ESTRUTURA.md](ESTRUTURA.md)**                 | Arquitetura detalhada         | 20 min | Desenvolvedores |
| **[COMPLETO.md](COMPLETO.md)**                   | Resumo executivo              | 10 min | Gerentes        |
| **[NOTAS_IMPORTANTES.md](NOTAS_IMPORTANTES.md)** | Tips e troubleshooting        | 10 min | Todos           |
| **[API_EXEMPLOS.json](API_EXEMPLOS.json)**       | Exemplos de requisição        | 5 min  | QA/Testers      |
| **[INDICE.md](INDICE.md)**                       | Este arquivo                  | -      | Navegação       |

---

## 🗂️ Estrutura de Diretórios

```
sistema-de-atendimento-main/
│
├── 📄 Documentação
│   ├── README.md                    ← Leia primeiro
│   ├── QUICKSTART.md                ← Comece aqui
│   ├── ESTRUTURA.md                 ← Conheça a arquitetura
│   ├── COMPLETO.md                  ← Resumo do projeto
│   ├── NOTAS_IMPORTANTES.md         ← Dicas e suporte
│   ├── API_EXEMPLOS.json            ← Testes de API
│   └── INDICE.md                    ← Este arquivo
│
├── 🚀 Inicialização
│   ├── start.bat                    ← Windows (duplo clique)
│   └── start.sh                     ← Linux/Mac (chmod +x)
│
├── 🔧 Configuração
│   └── .gitignore
│
├── 💽 Backend Original (CLI)
│   └── sistema-de-atendimento-main/
│       ├── Main.java
│       ├── CentralAtendimento.java
│       ├── Chamado.java
│       ├── FilaCircular.java
│       ├── Pilha.java
│       └── Historico.java
│
├── 🌐 Backend API (Spring Boot)
│   └── backend-api/
│       ├── pom.xml                  ← Dependências Maven
│       └── src/main/
│           ├── java/com/atendimento/
│           │   ├── AtendimentoApplication.java
│           │   ├── controller/
│           │   │   └── ChamadoController.java
│           │   ├── service/
│           │   │   └── CentralAtendimentoService.java
│           │   └── model/
│           │       ├── Chamado.java
│           │       ├── FilaCircular.java
│           │       ├── Pilha.java
│           │       └── Historico.java
│           └── resources/
│               └── application.properties
│
└── 💻 Frontend Web
    └── frontend/
        ├── index.html               ← Página principal
        ├── app.js                   ← Lógica da aplicação
        ├── api.js                   ← Comunicação com API
        └── styles.css               ← Estilo e design
```

---

## 🎯 Rotas por Objetivo

### "Quero Começar Rápido"

```
QUICKSTART.md → start.bat/start.sh → Pronto!
```

### "Quero Entender o Código"

```
ESTRUTURA.md → backend-api/src → frontend/
       ↓
Lee comentários
       ↓
Explore em IDE
```

### "Quero Testar a API"

```
API_EXEMPLOS.json → curl/Postman → Teste endpoints
       ↓
Backend deve estar rodando
       ↓
Veja respostas JSON
```

### "Tenho um Problema"

```
NOTAS_IMPORTANTES.md → Checklist → Encontre solução
       ↓
Se não resolver → Consulte README.md
```

### "Quero Fazer Deploy"

```
README.md (seção Deploy) → Configurar ambiente
       ↓
Adicionar banco de dados
       ↓
Configurar CORS/Segurança
       ↓
Fazer upload para nuvem
```

---

## 📊 Mapa de Funcionalidades

### Backend (10 Endpoints)

```
POST   /chamados/criar                 ← Criar novo
GET    /chamados/abertos               ← Listar abertos
GET    /chamados/ativos                ← Listar em atendimento
GET    /chamados/historico             ← Ver histórico
GET    /chamados/por-nivel/{nivel}     ← Filtrar por urgência
POST   /chamados/realizar-atendimento  ← Iniciar atendimento
POST   /chamados/concluir/{indice}     ← Concluir atendimento
GET    /chamados/estatisticas          ← Ver estatísticas
GET    /chamados/ranking-bairros       ← Ver ranking
POST   /chamados/simular               ← Carregar teste
```

### Frontend (6 Seções)

```
🏠 Dashboard         → Visão geral
📝 Criar Chamado     → Novo formulário
📞 Gerenciar         → Atender chamados
📋 Histórico         → Ver todos
📊 Relatórios        → Análises
🧪 Simulação         → Dados teste
```

---

## 🔑 Chaves do Projeto

### Estruturas de Dados

- **FilaCircular** - FIFO (comuns)
- **Pilha** - LIFO (emergências)
- **ArrayList** - Histórico

### Padrões

- **MVC** - Separação de responsabilidades
- **REST** - API web
- **DTO** - Transferência de dados

### Tecnologias

- **Java 11** - Backend
- **Spring Boot 3.1** - Framework
- **HTML5/CSS3/JS** - Frontend
- **Maven** - Build tool

---

## ⏱️ Timeline de Uso

### Dia 1 - Instalação

```
Hora 0:00 → Instalar Java
Hora 0:10 → Instalar Maven
Hora 0:15 → Clonar projeto
Hora 0:20 → Executar start.bat
Hora 0:30 → Tudo pronto! ✅
```

### Dia 1 - Exploração

```
Hora 0:30 → Dashboard
Hora 0:35 → Executar simulação
Hora 0:40 → Criar chamado novo
Hora 0:50 → Realizar atendimento
Hora 1:00 → Ver relatórios
Hora 1:15 → Exploração completa! ✅
```

### Dia 2 - Desenvolvimento

```
Manhã → Ler ESTRUTURA.md
Tarde → Explorar código
Dia → Entender fluxo
Pronto → Modificar/estender
```

---

## 🎓 Roteiros de Aprendizado

### Iniciante

1. QUICKSTART.md
2. Usar a aplicação
3. NOTAS_IMPORTANTES.md
4. Abrir DevTools (F12)

### Intermediário

1. README.md completo
2. ESTRUTURA.md
3. Código fonte
4. Modificar endpoints

### Avançado

1. Todas as docs
2. Adicionar BD
3. Implementar autenticação
4. Deploy em produção

---

## 🆘 Procurando Algo?

### Por Arquivo

- Busque em cada pasta
- Use `Ctrl+F` em navegadores

### Por Conceito

- Fila? → `FilaCircular.java`
- Pilha? → `Pilha.java`
- API? → `ChamadoController.java`
- Frontend? → `app.js`

### Por Problema

- Não funciona? → NOTAS_IMPORTANTES.md
- Como fazer? → Arquivo correspondente
- Qual versão? → README.md

---

## 🚀 Comandos Rápidos

### Backend

```bash
cd backend-api
mvn clean install
mvn spring-boot:run
```

### Frontend

```bash
cd frontend
python -m http.server 8000
# Abra http://localhost:8000
```

### Build para Produção

```bash
mvn clean package
# Gera: backend-api/target/*.jar
```

---

## 📱 Checklist de Primeiros Passos

- [ ] Java instalado? (`java -version`)
- [ ] Maven instalado? (`mvn -version`)
- [ ] Projeto clonado?
- [ ] QUICKSTART.md lido?
- [ ] Backend rodando?
- [ ] Frontend carregando?
- [ ] Simulação funcionando?
- [ ] Dashboard atualizado?
- [ ] Criou primeiro chamado?
- [ ] Fez primeiro atendimento?

**Se todos estão marcados: SUCESSO! ✅**

---

## 💬 Convenções do Projeto

### Nomes

- Classes: `CamelCase` (ex: `CentralAtendimento`)
- Métodos: `camelCase` (ex: `cadastrarChamado`)
- Constantes: `UPPER_CASE` (ex: `TAM_DEFAULT`)

### Estrutura

- Backend: `/backend-api`
- Frontend: `/frontend`
- Doc: Raiz do projeto

### Portas

- Backend: 8080
- Frontend: 8000
- Debug: 5005

---

## 📞 Referência Rápida

| O Que?          | Onde?        | Quando? |
| --------------- | ------------ | ------- |
| Tenho erro      | NOTAS        | Sempre  |
| Quero API       | API_EXEMPLOS | Teste   |
| Entendo sistema | ESTRUTURA    | Depois  |
| Compreendo tudo | COMPLETO     | Review  |
| Começo          | QUICKSTART   | Sempre  |

---

## 🎉 Próximo Passo

**Escolha uma opção:**

1. **Quero começar AGORA** → [QUICKSTART.md](QUICKSTART.md)
2. **Quero entender PRIMEIRO** → [README.md](README.md)
3. **Tenho dúvida** → [NOTAS_IMPORTANTES.md](NOTAS_IMPORTANTES.md)
4. **Quero código** → [ESTRUTURA.md](ESTRUTURA.md)
5. **Tenho erro** → [NÃO FUNCIONA?](NOTAS_IMPORTANTES.md#-sos---não-está-funcionando)

---

**Versão:** 1.0.0
**Data:** 29 de Março de 2026
**Status:** Completo ✅

**🚀 Bom desenvolvimento!**
