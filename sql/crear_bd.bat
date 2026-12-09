@echo off
chcp 65001 >nul
REM Ejecuta gimnasio_db.sql con el cliente de MariaDB/MySQL instalado.
cd /d "%~dp0"
set "MYSQL=mysql"
for /d %%M in ("C:\Program Files\MariaDB*" "C:\Program Files\MySQL\MySQL Server*") do if exist "%%~M\bin\mysql.exe" set "MYSQL=%%~M\bin\mysql.exe"
echo ============================================================
echo  Crear la base de datos gimnasio_db
echo  Cliente: %MYSQL%
echo ============================================================
echo Escribe la clave del usuario root de MariaDB y presiona Enter
echo (si root no tiene clave, solo presiona Enter).
"%MYSQL%" -u root -p --default-character-set=utf8mb4 < gimnasio_db.sql
if errorlevel 1 (
  echo.
  echo *** ERROR: no se pudo ejecutar gimnasio_db.sql ***
) else (
  echo.
  echo OK: base de datos creada. Probando el usuario de la aplicacion...
  "%MYSQL%" -u gimnasio_app -pGimnasio2026 -e "USE gimnasio_db; SHOW TABLES; SELECT COUNT(*) AS socios FROM socio;"
)
echo.
pause
