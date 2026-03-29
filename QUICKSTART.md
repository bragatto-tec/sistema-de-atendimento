# ⚡ GUIA RÁPIDO - Sistema de Atendimento de Emergência

## 🚀 Começar Agora em 3 Passos

### Passo 1: Iniciar o Backend

```bash
cd backend-api
mvn spring-boot:run
```

Aguarde até ver: `Application started successfully`

### Passo 2: Abrir o Frontend

**Opção A - Direto do Navegador:**

```
Abra: frontend/index.html
```

**Opção B - Com Servidor Local (Recomendado):**

```bash
cd frontend
python -m http.server 8000
```

### Passo 3: Acessar a Aplicação

```
http://localhost:8000 (ou a porta que configurou)
```

---

## 📋 Checklist Rápido

- [ ] Java JDK 11+ instalado? → `java -version`
- [ ] Maven instalado? → `mvn -version`
- [ ] Backend rodando na porta 8080?
- [ ] Frontend acessível?

---

## 🧪 Teste Imediato

1. Abra a aplicação web
2. Vá para **"Simulação"**
3. Clique em **"Executar Simulação"**
4. Veja os dados carregarem no **"Dashboard"**

---

## 💡 Dicas

- Use a **"Simulação"** para carregar dados de teste
- Clique em **"Atualizar"** para sincronizar dados
- Nível 4-5 = Emergência (vai para Pilha)
- Nível 1-3 = Comum (vai para Fila)

---

## 🆘 Erros Comuns

| Erro                 | Solução                          |
| -------------------- | -------------------------------- |
| "Connection refused" | Backend não está rodando         |
| CORS error           | Verifique URL em `api.js`        |
| Page not found       | Verifique a porta (8000 ou 8080) |
| Maven errors         | Rode `mvn clean install`         |

---

## 📍 Portas

- **Backend API**: http://localhost:8080/api
- **Frontend**: http://localhost:8000 (ou a porta configurada)

---

**Pronto para começar? 🎉**
