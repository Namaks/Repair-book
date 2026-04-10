@echo off
chcp 65001 > nul
title Сервисный центр - Приём оборудования
echo Запуск приложения...
echo Пожалуйста, подождите...
start javaw -jar RepairBook-1.0-SNAPSHOT.jar
timeout /t 3 /nobreak >nul
start http://localhost:8080
exit