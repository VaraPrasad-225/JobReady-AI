# JobReady AI 🚀

**JobReady AI** is a beginner-friendly career preparation web application designed to help freshers prepare for IT jobs.

It provides tools for building resumes, practicing interview questions, taking mock quizzes, and tracking learning progress.

## ✨ Features

- **User Registration & Login** – Create an account and log in.
- **Resume Builder** – Enter personal, educational, and technical details, preview your resume, and save or print it as PDF.
- **Interview Questions** – Practice Java, SQL, and HR interview questions with answers.
- **Mock Quiz** – Take randomized quizzes and receive instant feedback and scores.
- **Progress Tracking** – View quiz history, scores, and resume status.

## 🛠️ Technologies Used

**Frontend**
- HTML5
- CSS3
- JavaScript (ES6)

**Backend**
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs
- Maven

**Database**
- MySQL 8

**Tools**
- VS Code
- Git & GitHub
- MySQL Workbench / MySQL CLI

## 📁 Project Structure

```text
JobReady-AI/
│
├── assets/
│   └── css/
│       └── style.css
│
├── jobready-springboot/
│   └── jobready-backend/
│
├── index.html
├── login.html
├── register.html
├── dashboard.html
├── resume.html
├── questions.html
├── quiz.html
├── progress.html
└── README.md
```

## ⚙️ How to Run the Project

### 1. Prerequisites

Install:
- JDK 21
- MySQL 8
- VS Code
- Git

### 2. Clone the Repository

```bash
git clone https://github.com/VaraPrasad-225/JobReady-AI.git
```

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE jobready_ai;
```

Check the database configuration in `application.properties`.

Set your MySQL password using the `DB_PASSWORD` environment variable.

### 4. Run the Backend

Open the backend folder in the terminal:

```bash
cd jobready-springboot/jobready-backend
```

Run:

```bash
.\mvnw.cmd spring-boot:run
```

Backend runs at:

```text
http://localhost:8081
```

### 5. Run the Frontend

1. Open the project folder in VS Code.
2. Install the Live Server extension if needed.
3. Right-click `index.html`.
4. Select **Open with Live Server**.

## 🔗 API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/health` | Check backend status |
| POST | `/api/login` | User login |
| POST | `/api/quiz/{userId}` | Save quiz result |
| GET | `/api/quiz/{userId}` | Get quiz history |
| POST | `/api/resumes/{userId}` | Save resume |
| GET | `/api/resumes/{userId}` | Get saved resume |

## 👨‍💻 Developer

**Vara Prasad Madduri**

- GitHub: [VaraPrasad-225](https://github.com/VaraPrasad-225)
- Project Repository: [JobReady AI](https://github.com/VaraPrasad-225/JobReady-AI)

---

*JobReady AI – Prepare Today, Succeed Tomorrow!*
