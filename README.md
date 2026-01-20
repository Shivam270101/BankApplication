# 🏦 BankApplication – CRUD Operations (Spring Boot)

## 📌 Project Overview
BankApplication is a backend-based Banking Management System developed using **Spring Boot** and **MySQL**.  
This application performs basic **CRUD (Create, Read, Update, Delete)** operations for managing bank accounts. It exposes RESTful APIs that allow users to create accounts, view account details, update balances, and delete accounts.

This project demonstrates core backend development concepts such as REST API design, database integration, and layered architecture.

---

## 🚀 Features

- Create new bank accounts  
- Fetch all accounts  
- Fetch account by ID  
- Update account details  
- Delete account  
- RESTful API implementation  
- MySQL database integration  
- Exception handling  
- Clean layered architecture (Controller → Service → Repository)

---

## 🛠 Tech Stack

- **Backend:** Java, Spring Boot  
- **Database:** MySQL  
- **ORM:** Spring Data JPA (Hibernate)  
- **API Testing:** Postman  
- **Build Tool:** Maven  
- **Server:** Embedded Tomcat  

---

## 📂 Project Structure

BankApplication
│
├── controller
├── service
├── repository
├── model
├── dto
├── exception
└── BankApplication.java


---

## ⚙️ Setup Instructions

### Step 1: Clone Repository

```bash
git clone https://github.com/yourusername/BankApplication.git
Step 2: Configure Database
Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/bankingapp
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
Step 3: Run Application
Using IDE or terminal:

mvn spring-boot:run
Server will start on:

http://localhost:8080
🔗 API Endpoints
➕ Create Account
POST /api/accounts
📥 Get All Accounts
GET /api/accounts
🔍 Get Account By ID
GET /api/accounts/{id}
✏ Update Account
PUT /api/accounts/{id}
❌ Delete Account
DELETE /api/accounts/{id}
🧪 Testing
All APIs are tested using Postman.

📈 Learning Outcomes
Hands-on experience with Spring Boot REST APIs

Database integration using JPA & Hibernate

MVC layered architecture

CRUD operations implementation

API testing and debugging

Real-world backend development workflow

