@echo off
cd /d "%~dp0"
if not exist out mkdir out
if exist sources-win.txt del sources-win.txt
for /r src\main\java %%f in (*.java) do echo %%f>> sources-win.txt
javac -encoding UTF-8 -d out @sources-win.txt
if errorlevel 1 pause & exit /b 1
java -cp out com.shoestore.Main
del sources-win.txt
