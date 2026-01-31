# BillFlow - SaaS Billing & Subscription Management Backend

## Overview
BillFlow is a production-grade backend system for managing SaaS subscriptions, billing, and payments. Structurally designed with Spring Boot 3.3 and MongoDB, it features Role-Based Access Control (RBAC), JWT Authentication, Razorpay Integration, and Admin Analytics.

## Tech Stack
- **Backend:** Spring Boot 3.3 (Java 17)
- **Database:** MongoDB
- **Security:** Spring Security + JWT
- **Payments:** Razorpay
- **Documentation:** Swagger / OpenAPI
- **Rate Limiting:** Bucket4j
- **Utilities:** Lombok

## Architecture
The project follows a strict layered architecture:
```
com.billflow
├── config/       # Security, Swagger, Web Config
├── controller/   # REST Controllers
├── service/      # Business Logic
├── repository/   # Data Access Layer
├── model/        # MongoDB Documents
├── dto/          # Data Transfer Objects
├── exception/    # Global Exception Handling
└── util/         # Utility Classes (JWT)
```

## Features
1.  **Authentication**: Register, Login, Refresh Token (JWT). Roles: ADMIN, MERCHANT, CUSTOMER.
2.  **Merchants**: Profile management.
3.  **Plans**: Create and list subscription plans (Monthly/Yearly).
4.  **Subscriptions**: Subscribe to plans, cancel, auto-renewal tracking.
5.  **Payments**: Razorpay integration (Create Order -> Verify Signature).
6.  **Invoices**: Auto-generation of PDF invoices upon payment.
7.  **Analytics**: Revenue, MRR, Churn Rate calculation using MongoDB Aggregation.
8.  **Rate Limiting**: Per-user rate limiting based on subscription status.

## Setup & Run

### Prerequisites
- Java 17+
- Maven
- MongoDB (running locally on port 27017)
- Razorpay Account (for keys)

### Environment Variables
Create a `.env` file in the root based on `.env.example`:
```
JWT_SECRET=your_super_secret_key
RAZORPAY_KEY=rzp_test_xyz
RAZORPAY_SECRET=your_secret
MONGO_URI=mongodb://localhost:27017/billflow
MAIL_USER=mock@gmail.com
MAIL_PASS=mock
```

### Build & Run
```bash
./mvnw clean install
./mvnw spring-boot:run
```

### API Documentation
Swagger UI is available at: `http://localhost:8080/swagger-ui.html`
