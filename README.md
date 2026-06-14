FinTech Bank API
Overview

FinTech Bank API is a RESTful banking application built using Spring Boot. It provides core banking functionalities such as account management, deposits, withdrawals, money transfers, and transaction tracking. The API can be tested using Postman.

Features
Create Bank Accounts
View Account Details
Deposit Money
Withdraw Money
Transfer Funds Between Accounts
Check Account Balance
View Transaction History
RESTful API Architecture
Exception Handling
Input Validation
Tech Stack
Java 17+
Spring Boot
Spring Data JPA
Hibernate
MySQL / H2 Database
Maven
Postman
Project Structure
src
├── main
│   ├── java
│   │   ├── controller
│   │   ├── service
│   │   ├── repository
│   │   ├── entity
│   │   ├── dto
│   │   └── exception
│   └── resources
│       └── application.properties
└── test
Installation & Setup
Clone the Repository
git clone <repository-url>
cd fintech-bank-api
Configure Database

Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/fintech_bank
spring.datasource.username=root
spring.datasource.password=password

spring.jpa.hibernate.ddl-auto=update
Run the Application
mvn spring-boot:run

The application will start on:

http://localhost:8080
API Endpoints
Create Account
POST /api/accounts

Request Body:

{
  "accountHolderName": "John Doe",
  "initialBalance": 1000
}
Get Account Details
GET /api/accounts/{id}
Deposit Money
POST /api/accounts/{id}/deposit
{
  "amount": 500
}
Withdraw Money
POST /api/accounts/{id}/withdraw
{
  "amount": 200
}
Transfer Money
POST /api/accounts/transfer
{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 300
}
Get Transaction History
GET /api/accounts/{id}/transactions
Testing with Postman
Start the Spring Boot application.
Open Postman.
Import the API collection (if available).
Send requests to the endpoints.
Verify responses and status codes.
Error Handling

The API returns meaningful error messages for:

Account Not Found
Insufficient Balance
Invalid Transaction Amount
Invalid Request Data
Future Improvements
JWT Authentication
Role-Based Authorization
Account Statements (PDF)
Interest Calculation
Loan Management
Docker Deployment
Author

Shashank Kumar

License

This project is for educational and learning purposes.
