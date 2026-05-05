# 🧠 Quiz Application

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange"/>
  <img src="https://img.shields.io/badge/SpringBoot-3-green"/>
  <img src="https://img.shields.io/badge/REST-API-blue"/>
  <img src="https://img.shields.io/badge/MySQL-Database-blue"/>
  <img src="https://img.shields.io/badge/Maven-Build-red"/>
</p>

---

## 🚀 Overview

The **Quiz Application** is a backend-driven system that allows users to attempt quizzes, submit answers, and get scores. It is designed to demonstrate RESTful API development and database interaction using Spring Boot.

---

## 🎯 Features

* 📝 Create and manage quiz questions
* 🎯 Attempt quizzes
* 📊 Automatic score calculation
* 📂 Store questions and answers in database
* 🔍 REST APIs for quiz operations

---

## 🏗️ Architecture Diagram

<p align="center">
  <img src="images/quiz-architecture.png" width="800"/>
</p>

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven

---

## 📂 Project Structure

```id="8p1kz3"
src/main/java
│
├── controller      # REST controllers
├── service         # Business logic
├── repository      # JPA repositories
├── entity          # Quiz & Question entities
└── config          # Configuration
```

---

## 🔄 Application Flow

Client → Controller → Service → Repository → Database → Response

---

## ▶️ How to Run

1. Clone the repository

```bash id="t7v3m9"
git clone https://github.com/Abhisek-Git-01/<your-repo-name>.git
```

2. Configure database in `application.properties`

3. Run the application

```bash id="m2n6x8"
mvn spring-boot:run
```

4. Test APIs using Postman

---

## 📌 Sample API Endpoints

| Method | Endpoint     | Description       |
| ------ | ------------ | ----------------- |
| GET    | /questions   | Get all questions |
| POST   | /questions   | Add new question  |
| GET    | /quiz/{id}   | Get quiz by ID    |
| POST   | /quiz/submit | Submit quiz       |

---

## 📊 Future Enhancements

* 👤 User authentication (login/signup)
* 📈 Leaderboard system
* 🎨 Frontend integration (Angular)
* ⏱️ Timer-based quizzes

---

## 🎯 Learning Outcome

* Built REST APIs using Spring Boot
* Implemented quiz logic and scoring system
* Worked with database persistence
* Understood layered architecture

---

## 🤝 Contributing

Feel free to fork this repository and contribute.

---

## ⭐ Acknowledgement

This project is developed as part of learning backend development and API design.

---
