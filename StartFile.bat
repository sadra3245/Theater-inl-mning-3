@echo off
cd theater
start "Server" cmd /k "mvn spring-boot:run"
timeout /t 8 >nul
start "" "http://localhost:8080/h2-console"
start "" "http://localhost:8080/bootstrap"