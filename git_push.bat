@echo off
set GIT="C:\Program Files\Git\cmd\git.exe"

echo Initializing git...
%GIT% init

echo Configuring git...
%GIT% config user.email "rupared@github.com"
%GIT% config user.name "rupared"

echo Adding all files...
%GIT% add .

echo Committing...
%GIT% commit -m "Initial commit: Online Voting System with Spring Boot and Modern Frontend"

echo Setting main branch...
%GIT% branch -M main

echo Adding remote...
%GIT% remote remove origin 2>nul
%GIT% remote add origin https://github.com/rupared/onlinevoting.git

echo Pushing to GitHub...
echo When prompted, enter your GitHub username and Personal Access Token as password.
%GIT% push -u origin main

echo Done!
pause
