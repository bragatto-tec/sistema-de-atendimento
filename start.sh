#!/bin/bash

# Script para iniciar rapidamente o Sistema de Atendimento (Linux/Mac)

echo ""
echo "============================================"
echo "  Sistema de Atendimento de Emergencia"
echo "  Iniciador Automático"
echo "============================================"
echo ""

# Verificar se Java está instalado
if ! command -v java &> /dev/null; then
    echo "ERRO: Java não está instalado!"
    echo "Baixe em: https://www.oracle.com/java/technologies/javase/"
    exit 1
fi

# Verificar se Maven está instalado
if ! command -v mvn &> /dev/null; then
    echo "ERRO: Maven não está instalado!"
    echo "Baixe em: https://maven.apache.org/"
    exit 1
fi

echo "[OK] Java e Maven encontrados"

# Iniciar o Backend
echo ""
echo "Iniciando BACKEND (Spring Boot)..."
echo "Aguarde alguns segundos..."
echo ""

cd backend-api
mvn clean spring-boot:run &
BACKEND_PID=$!

sleep 3

# Iniciar o Frontend
echo ""
echo "Iniciando FRONTEND..."
echo ""

cd ../frontend

# Detectar o navegador padrão
if command -v xdg-open &> /dev/null; then
    xdg-open http://localhost:8000 &
elif command -v open &> /dev/null; then
    open http://localhost:8000 &
fi

python3 -m http.server 8000 || python -m SimpleHTTPServer 8000

echo ""
echo "============================================"
echo "  Aplicação iniciada!"
echo "  Frontend: http://localhost:8000"
echo "  Backend: http://localhost:8080/api"
echo "============================================"
echo ""

# Manter os processos rodando
wait $BACKEND_PID
