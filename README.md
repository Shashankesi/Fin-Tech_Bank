# 🏦 FinTech Bank API

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)

## 📖 Overview
**FinTech Bank API** is a robust, secure, and fully functional RESTful banking backend application built with **Spring Boot**. It is designed to handle core banking operations efficiently, providing seamless endpoints for account management, deposits, withdrawals, and inter-account money transfers. 

## ✨ Key Features
* 🆕 **Create Bank Accounts:** Register and initialize new user bank accounts.
* 👤 **View Account Details:** Fetch comprehensive information about specific accounts.
* 💵 **Deposit Money:** Securely add funds to an existing account.
* 🏧 **Withdraw Money:** Process withdrawals with strict insufficient-balance validations.
* 🔄 **Transfer Funds:** Seamlessly move money between different bank accounts.
* 💰 **Check Balance:** Instantly retrieve current account balances.
* 📜 **Transaction History:** Keep a detailed, immutable log of all account activities.
* 🛡️ **Global Exception Handling:** Clean, informative error messages for bad requests or missing data.
* ✅ **Input Validation:** Ensures data integrity for all incoming API requests.

## 🛠️ Tech Stack
* **Core Language:** Java 17+ ☕
* **Framework:** Spring Boot 🍃
* **Data Access & ORM:** Spring Data JPA, Hibernate 🗄️
* **Database:** MySQL (Production) / H2 Database (Testing) 🐬
* **Build Tool:** Maven 🏗️
* **API Testing:** Postman 🚀

## 📂 Project Structure
```text
📦 Fin-Tech_Bank
 ┣ 📂 src/main/java/com/fintech/bank
 ┃ ┣ 📂 controller    # REST API Endpoints
 ┃ ┣ 📂 dto           # Data Transfer Objects for API requests/responses
 ┃ ┣ 📂 entity        # JPA Database Entities
 ┃ ┣ 📂 exception     # Custom Exception Handling
 ┃ ┣ 📂 repository    # Spring Data JPA Interfaces
 ┃ ┗ 📂 service       # Core Business Logic
 ┣ 📂 src/main/resources
 ┃ ┣ 📜 application.properties  # Database and App Configuration
 ┗ 📜 pom.xml         # Maven Dependencies
🚀 Getting Started
Prerequisites
Make sure you have the following installed on your machine:

Java 17+

Maven

MySQL (If not using the in-memory H2 database)

Installation & Setup
Clone the repository:

Bash
git clone [https://github.com/Shashankesi/Fin-Tech_Bank.git](https://github.com/Shashankesi/Fin-Tech_Bank.git)
Navigate to the project directory:

Bash
cd Fin-Tech_Bank
Configure the database:
Update your application.properties file in src/main/resources/ with your MySQL credentials (if applicable).

Build and Run the application:

Bash
mvn spring-boot:run
Test the API:
Open Postman and hit the endpoints at http://localhost:8080/api/...

Developed with ❤️ by Shashank Kumar
