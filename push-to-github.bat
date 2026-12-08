@echo off
cd /d "%~dp0"
set REPO=https://github.com/mohamedmahmoudmarie/Object-Oriented-Database-Project.git
(
echo === git init / add / commit ===
git init
git config user.name >nul 2>&1 || git config user.name "Mohamed Mahmoud Marie Ali"
git config user.email >nul 2>&1 || git config user.email "mohamedmahmoudmarie@users.noreply.github.com"
git add .
git commit -m "Update README: team, groups, supervisor and TAs"
git log --oneline
echo === git branch / remote / push ===
git branch -M main
git remote remove origin >nul 2>&1
git remote add origin %REPO%
git push -u origin main
echo EXIT CODE: %ERRORLEVEL%
) > push-log.txt 2>&1
type push-log.txt
echo.
echo Done.
timeout /t 15
