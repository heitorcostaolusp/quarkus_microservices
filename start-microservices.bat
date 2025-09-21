@echo off
echo Iniciando sistema de microsserviços...

echo Limpando portas em uso...
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8080') do taskkill /f /pid %%a >nul 2>&1
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8083') do taskkill /f /pid %%a >nul 2>&1
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8084') do taskkill /f /pid %%a >nul 2>&1
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8085') do taskkill /f /pid %%a >nul 2>&1
timeout /t 2 >nul

echo.
echo Iniciando microsserviço de Aluno (porta 8083)...
start "Aluno Service" cmd /k "cd aluno && mvn quarkus:dev"

echo Aguardando microsserviço de Aluno inicializar...
timeout /t 15

echo.
echo Iniciando microsserviço de Professor (porta 8084)...
start "Professor Service" cmd /k "cd professor && mvn quarkus:dev"

echo Aguardando microsserviço de Professor inicializar...
timeout /t 15

echo.
echo Iniciando microsserviço de Turma (porta 8085)...
start "Turma Service" cmd /k "cd turma && mvn quarkus:dev"

echo Aguardando microsserviço de Turma inicializar...
timeout /t 15

echo.
echo Iniciando Gateway (porta 8080)...
start "Gateway" cmd /k "cd gateway && mvn quarkus:dev"

echo.
echo Todos os microsserviços foram iniciados!
echo.
echo URLs dos serviços:
echo - Gateway: http://localhost:8080
echo - Aluno: http://localhost:8083
echo - Professor: http://localhost:8084
echo - Turma: http://localhost:8085
echo.
echo Swagger UI do Gateway: http://localhost:8080/q/swagger-ui
pause