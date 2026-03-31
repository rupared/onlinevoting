# Deployment and Git Instructions

This guide provides the steps to run your **Online Voting System** locally with MySQL and how to push your project to GitHub.

## 1. Local Database Setup (MySQL)

1.  **Start MySQL**: Ensure your MySQL server (XAMPP, MySQL Workbench, etc.) is running.
2.  **Create Database**: The system will automatically create the `votingdb` for you if it doesn't already exist.
3.  **Configure Password**: Open `src/main/resources/application.properties` and replace `YOUR_PASSWORD` with your MySQL root password.

## 2. Execute the Program

You can now run the system in **two ways**:

### Option A: One-Click (Recommended)
1.  **Double-click `run_server.bat`** in your project folder.
2.  The application will start automatically.

### Option B: Maven Development Mode
1.  **Open Terminal**: Navigate to the `backend-voting` folder.
2.  **Run Application**:
    ```bash
    .\mvnw.cmd spring-boot:run
    ```

## 3. Access the Website
Open your browser and go to:
[http://localhost:8085](http://localhost:8085)

---

## 3. Push to GitHub

Since you want to push to `https://github.com/rupared/onlinevoting.git`, follow these steps in your command prompt:

1.  **Initialize Git** (if not already done):
    ```bash
    git init
    ```
2.  **Add all files**:
    ```bash
    git add .
    ```
3.  **Commit the code**:
    ```bash
    git commit -m "Initial commit: Online Voting System with Modern Frontend"
    ```
4.  **Add Remote Repository**:
    ```bash
    git remote add origin https://github.com/rupared/onlinevoting.git
    ```
5.  **Push to GitHub**:
    ```bash
    git branch -M main
    git push -u origin main
    ```

> [!NOTE]
> If you have already pushed code before, you can just use `git push`.
