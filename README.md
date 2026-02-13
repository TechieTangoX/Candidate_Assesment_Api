# 🚀 Candidate Assessment API

A **Spring Boot RESTful backend application** for managing online candidate assessments, attempts, and results.  
Built with **clean architecture**, **DTO-based APIs**, **Swagger documentation**, and **MySQL persistence**.

---

## 📌 Features

- Create and manage assessments
- Add multiple-choice questions
- Start candidate attempts
- Submit answers and auto-calculate scores
- View results
- DTO-based APIs (no entity exposure)
- Swagger (OpenAPI) documentation
- MySQL integration
- Global exception handling

---

## 🏗️ Tech Stack

- Java 17  
- Spring Boot 3.2.x  
- Spring Web  
- Spring Data JPA  
- MySQL  
- Hibernate  
- Swagger (Springdoc OpenAPI)  
- Maven  

---

## 📂 Project Structure

- controller → REST APIs
- service → Business logic
- repository → JPA repositories
- entity → Database models
- dto → Request & Response DTOs
- exception → Global error handling
- config → Swagger configuration

---

## ⚙️ Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8+

### Database Setup

- CREATE DATABASE candidate_assessment_db;



### application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/candidate_assessment_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true



## ▶️ Run Application
- mvn clean install
- mvn spring-boot:run



## 📘 Swagger UI
- http://localhost:8080/swagger-ui/index.html



## 🔗 API Endpoints
### Assessments
  - POST /assessments

  - POST /assessments/{id}/questions

  - GET /assessments

### Attempts
- POST /attempts/start

- POST /attempts/{attemptId}/submit

### Results
- GET /results/{assessmentId}



## 🧠 Design Highlights
- DTO pattern avoids infinite JSON recursion

- Constructor injection for clean dependency management

- Global exception handling

- Swagger for API discoverability
