@echo off
REM Script para iniciar rapidamente o Sistema de Atendimento

echo.
echo ============================================
echo  Sistema de Atendimento de Emergencia
echo  Iniciador Automático
echo ============================================
echo.

REM Verificar se Java está instalado
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERRO: Java nao esta instalado!
    echo Baixe em: https://www.oracle.com/br/java/technologies/javase/
    pause
    exit /b 1
)

REM Verificar se Maven está instalado
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERRO: Maven nao esta instalado!
    echo Baixe em: https://maven.apache.org/
    pause
    exit /b 1
)

echo [OK] Java e Maven encontrados

REM Iniciar o Backend
echo.
echo Iniciando BACKEND (Spring Boot)...
echo Aguarde alguns segundos...
echo.

cd backend-api
start cmd /k "mvn clean spring-boot:run"

timeout /t 3 /nobreak

REM Iniciar o Frontend
echo.
echo Iniciando FRONTEND...
echo.

cd ..\frontend
start http://localhost:8000
python -m http.server 8000

echo.
echo ============================================
echo  Aplicacao iniciada!
echo  Frontend: http://localhost:8000
echo  Backend: http://localhost:8080/api
echo ============================================
echo.

pause
