# Expense Tracker API

A simple Spring Boot REST API built to practice Java fundamentals and backend development basics.

This project focuses on understanding how a backend application is structured, including controllers, services, validation, and global error handling.

## Features
- Create transactions (income / expense)
- Retrieve all transactions
- Input validation using Spring Validation
- Global exception handling with consistent JSON responses
- In-memory data storage (no database)

## Tech Stack
- Java 17
- Spring Boot 3
- Spring Web
- Spring Validation
- Gradle

## API Example

### Create Transaction
```bash
curl -X POST http://localhost:8080/transactions \
  -H "Content-Type: application/json" \
  -d '{"type":"EXPENSE","amount":12000,"date":"2026-01-13","memo":"Lunch"}'
```
