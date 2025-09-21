@echo off
echo Parando todos os microsserviços...

echo Matando processos nas portas 8080, 8083-8086...
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8080') do taskkill /f /pid %%a >nul 2>&1
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8083') do taskkill /f /pid %%a >nul 2>&1
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8084') do taskkill /f /pid %%a >nul 2>&1
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8085') do taskkill /f /pid %%a >nul 2>&1
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8086') do taskkill /f /pid %%a >nul 2>&1

echo Matando processos Java/Maven...
taskkill /f /im java.exe >nul 2>&1
taskkill /f /im mvn.cmd >nul 2>&1

timeout /t 3

echo Todos os serviços foram parados!
pause