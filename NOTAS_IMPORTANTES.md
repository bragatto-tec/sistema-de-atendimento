# ⚠️ NOTAS IMPORTANTES E DICAS

## 🔴 Antes de Começar

### ✅ Verificações Necessárias

```bash
# 1. Verificar Java
java -version
# Esperado: java version "11" ou superior

# 2. Verificar Maven
mvn -version
# Esperado: Apache Maven 3.6+

# 3. Verificar Python (para servidor web)
python --version
# ou python3 --version
```

### 🚫 Problemas Comuns

#### 1. "Command not found: java"

**Solução:**

- Baixe Java em: https://www.oracle.com/java/technologies/javase/
- Adicione ao PATH do sistema
- Reinicie o terminal

#### 2. "Port 8080 already in use"

**Solução:**

- Mude a porta em `backend-api/src/main/resources/application.properties`

```properties
server.port=8081  # Mudou para 8081
```

- Atualize em `frontend/api.js:`

```javascript
const API_BASE_URL = "http://localhost:8081/api";
```

#### 3. "Connect ECONNREFUSED"

**Solução:**

- Verifique se backend está rodando
- Verifique firewall
- Verifique se porta está correta

#### 4. CORS Error

**Solução:**

- Está normal se ambos estão em localhost
- Se em produção, ajuste em `ChamadoController.java`:

```java
@CrossOrigin(origins = "https://seu-dominio.com")
```

---

## 💡 Dicas de Uso

### 📱 Otimizações para Mobile

O frontend é responsivo, mas para melhor experiência:

- Use navegador moderno (Chrome, Firefox, Safari, Edge)
- Em celular, role para ver todas as abas
- Tablets funcionam perfeitamente

### ⚡ Performance

- **Primeira carga:** ~3-5 segundos (normal)
- **Operações:** <500ms (esperado)
- Se lento, verifique hardware

### 🔄 Cache

- Às vezes o navegador serve página em cache
- Pressione `Ctrl+F5` ou `Cmd+Shift+R` para limpar cache

---

## 🎓 Entendendo o Fluxo

### Exemplo: Criar um Chamado

```
1. Usuário preenche form
         ↓
2. JavaScript valida dados
         ↓
3. Fetch envia POST para API
         ↓
4. Spring Controller recebe requisição
         ↓
5. Service processa (cria objeto Chamado)
         ↓
6. Estrutura escolhe: Pilha ou Fila?
   - Nível 4-5: Pilha (LIFO - emergência)
   - Nível 1-3: Fila (FIFO - comum)
         ↓
7. Histórico registra chamado
         ↓
8. Resposta JSON retorna ao frontend
         ↓
9. JavaScript atualiza página com sucesso
```

### Priority na Pilha

```
Novos chamados críticos VÃO PARA O TOPO
         ↓
Sempre atentidos PRIMEIRO
         ↓
Algoritmo LIFO = "Último é Primeiro"
```

### Ordem na Fila

```
Chamados comuns chegam no FINAL
         ↓
Atentidos por ORDEM DE CHEGADA
         ↓
Algoritmo FIFO = "Primeiro é Primeiro"
```

---

## 🧪 Dados de Teste (Simulação)

Quando você executa simulação, isso é carregado:

```
ID 101 - Tatuape - Nível 2
ID 102 - Pinheiros - Nível 5 (👈 Emergência!)
ID 103 - Bela Vista - Nível 3
ID 104 - Tucuruvi - Nível 4 (👈 Emergência!)
ID 105 - Tucuruvi - Nível 1
ID 106 - Butanta - Nível 5 (👈 Emergência!)
ID 107 - Mooca - Nível 5 (👈 Emergência!)
ID 108 - Higienopolis - Nível 4 (👈 Emergência!)
ID 109 - Higienopolis - Nível 2
ID 110 - Higienopolis - Nível 4 (👈 Emergência!)
```

Depois de simular:

- Próximo atendimento será **ID 110** (topo da pilha)
- Se encerrar 110, será **ID 108**
- Se encerrar emergências, começam os comuns

---

## 📊 Interpretando Relatórios

### Estatísticas

```
Nível 1: 2 chamados
Nível 2: 2 chamados
Nível 3: 1 chamado
Nível 4: 3 chamados
Nível 5: 2 chamados
TOTAL: 10 chamados
```

### Ranking de Bairros

```
1. Higienopolis: 3 chamados
2. Tucuruvi: 2 chamados
3. Pinheiros: 1 chamado
... e assim por diante
```

---

## 🔐 Segurança

### Atual (Desenvolvimento)

```
✅ CORS aberto: @CrossOrigin(origins = "*")
✅ Sem autenticação (proposital para teste)
✅ Sem validação de token (proposital)
```

### Para Produção, Adicionar:

```java
// 1. Spring Security
// 2. JWT tokens
// 3. HTTPS
// 4. Rate limiting
// 5. Validação de entrada robusta
```

---

## 📝 Logs e Debug

### Ver logs do Backend

```bash
# Linux/Mac
tail -f spring-boot.log

# Windows
type spring-boot.log
```

### Ativar Debug em Java

```bash
# Adicione MAVEN_OPTS
set MAVEN_OPTS=-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005

mvn spring-boot:run
```

### Console do Frontend

1. Abra DevTools: `F12` ou `Ctrl+Shift+I`
2. Vá para **Console**
3. Veja erros e logs do JavaScript

---

## 🆘 SOS - Não Está Funcionando?

### Checklist de Troubleshooting

- [ ] Backend roda? `curl http://localhost:8080/api/chamados/historico`
- [ ] Frontend carrega? Abra no navegador
- [ ] Vê erros no console? `F12` → Console
- [ ] API retorna erro 404? Confira a rota
- [ ] API retorna erro 500? Confira logs do backend
- [ ] Componentes não atualizam? Pressione `Ctrl+F5`
- [ ] Port já em uso? Mude `server.port` em properties

### Se Nada Funcionar:

1. **Restart tudo**: Feche backend e frontend
2. **Limpe intermediários**: `mvn clean`
3. **Rebuild**: `mvn install`
4. **Reabra browser**: Feche e abra nova aba

---

## 🚀 Próximos Passos Recomendados

### Curto Prazo (Hoje)

1. ✅ Execute a simulação
2. ✅ Teste criar um chamado
3. ✅ Teste realizar atendimento
4. ✅ Explore o dashboard

### Médio Prazo (Esta Semana)

1. Adicione banco de dados (H2 ou PostgreSQL)
2. Implemente autenticação básica
3. Escreva testes unitários
4. Faça deploy em staging

### Longo Prazo (Este Mês)

1. Implemente WebSockets
2. Crie mobile app
3. Adicione analytics
4. Deploy em produção

---

## 📚 Documentação Relacionada

- `README.md` - Documentação geral
- `QUICKSTART.md` - Início rápido
- `ESTRUTURA.md` - Arquitetura
- `API_EXEMPLOS.json` - Exemplos de requisição
- `COMPLETO.md` - Resumo executivo

---

## 🎯 Principais Objetivos Alcançados

✅ Transformar CLI para Web
✅ Criar API REST
✅ Implementar frontend responsivo
✅ Documentação completa
✅ Scripts de automação
✅ Exemplos de uso
✅ Sistema funcional 100%

---

## 🆗 Você Está Pronto!

Se conseguiu:

- ✅ Instalar Java e Maven
- ✅ Rodar o backend
- ✅ Abrir o frontend
- ✅ Ver a página no navegador

## **PARABÉNS! Tudo está funcionando! 🎉**

Comece a explorar o sistema e aproveite! 🚀

---

**Última Atualização:** 29 de Março de 2026
**Suporte:** Consulte o README.md para mais informações
