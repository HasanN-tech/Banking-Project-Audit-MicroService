# Banking-Project-Audit-MicroService

# Banking Project – Audit Microservice

## 📌 Project Overview

Audit Microservice is an important component of an **Enterprise Banking Management Platform** developed using Spring Boot and Microservices Architecture.

It is responsible for maintaining audit records of important banking activities performed across different microservices, including customer management, account operations, financial transactions, and loan processing.

The service uses Apache Kafka for asynchronous, event-driven communication to consume business events from other microservices and maintain a centralized record of banking activities.

MongoDB is used to store audit records, providing flexible storage for event-based and historical activity information.

The application follows a layered architecture using Spring Boot, Spring Data MongoDB, Apache Kafka, RESTful APIs, DTOs, and centralized exception handling.

## 🚀 Features

- Consume banking activity events from Kafka topics.
- Maintain centralized audit records.
- Track customer-related activities.
- Track account creation and account updates.
- Track deposit and withdrawal activities.
- Track fund transfer activities.
- Track loan application activities.
- Maintain loan approval and rejection history.
- Store event details and timestamps.
- Retrieve audit records using Audit ID.
- Retrieve audit history based on Customer ID.
- Retrieve audit records based on transaction details.
- Search and filter audit records.
- Pagination and sorting support (if implemented).
- Centralized exception handling.
- RESTful API development.
- Asynchronous event-driven communication.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Data MongoDB | Database Operations |
| MongoDB | NoSQL Database |
| Apache Kafka | Event-Driven Communication |
| Spring Kafka | Kafka Integration |
| Maven | Build and Dependency Management |
| REST API | Service Communication |
| Lombok | Boilerplate Code Reduction |
| Postman | API Testing |
| IntelliJ IDEA | Development Environment |
| Git & GitHub | Version Control |

## 🏗️ Project Architecture

The application follows a layered architecture with Kafka-based asynchronous event consumption.

```text
       Banking Microservices
                 |
                 v
           Kafka Producer
                 |
                 v
             Kafka Topics
                 |
                 v
            Audit Service
                 |
                 v
            Kafka Consumer
                 |
                 v
          Event Processing
                 |
                 v
           Audit Service
                 |
                 v
              MongoDB
                 |
                 v
           Audit Records
```

### Microservice Integration

```text
Customer Service ----\
                      \
Account Service -------> Kafka Topics
                       /       |
Transaction Service --/        |
                               v
Loan Service ----------> Audit Service
                               |
                               v
                            MongoDB
```

## 📂 Package Structure

```text
com.hasan
    |
    |-- controller
    |-- DTO
    |-- entity
    |-- repository
    |-- service
    |-- service.impl
    |-- exception
    |-- config
    |-- consumer
    |-- producer
    |-- AuditServiceApplication.java
```

*Note: Adjust the package structure according to your actual implementation.*

## 🗄️ MongoDB Configuration

The application uses MongoDB as its primary database for storing audit records and historical banking activities.

Configure the following properties in `application.properties`:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/audit_db
```

**Note:** Update the MongoDB connection URI according to your local configuration.

## 📨 Apache Kafka Integration

Apache Kafka is integrated to receive banking-related events from multiple microservices and process them asynchronously.

### Kafka Event Flow

```text
       Transaction Service
                |
                v
          Kafka Producer
                |
                v
          Transaction Topic
                |
                v
           Audit Service
                |
                v
          Kafka Consumer
                |
                v
          Event Processing
                |
                v
             MongoDB
                |
                v
           Audit History
```

### Supported Banking Events

Examples of banking events that can be maintained in the audit system:

- CUSTOMER_CREATED
- CUSTOMER_UPDATED
- ACCOUNT_CREATED
- ACCOUNT_UPDATED
- MONEY_DEPOSITED
- MONEY_WITHDRAWN
- MONEY_TRANSFERRED
- LOAN_APPLIED
- LOAN_APPROVED
- LOAN_REJECTED

*The actual supported events depend on the Kafka producers, topics, and consumers implemented in the project.*

## 📋 Audit Record Management

The Audit Service maintains historical records of important banking operations.

Example audit record:

```json
{
  "auditId": "AUDIT1001",
  "serviceName": "Transaction Service",
  "action": "MONEY_TRANSFERRED",
  "customerId": "CUST101",
  "transactionId": "TXN1001",
  "description": "Fund transfer completed successfully",
  "timestamp": "2026-12-23T10:30:00"
}
```

This helps maintain traceability of banking operations across different microservices.

## ⚙️ Prerequisites

Before running the application, ensure the following are installed:

- JDK 17 or above
- Maven
- MongoDB Server
- Apache Kafka
- IntelliJ IDEA / Eclipse
- Postman (for API testing)

## ▶️ How to Run the Project

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Navigate to the Project Directory

```bash
cd Banking-Project-Audit-MicroService
```

### Step 3: Configure MongoDB

Ensure MongoDB is running and configure the connection URI in `application.properties`.

### Step 4: Configure Kafka

Ensure your Kafka broker is running and configure the bootstrap server:

```properties
spring.kafka.bootstrap-servers=localhost:9092
```

### Step 5: Build the Application

```bash
mvn clean install
```

### Step 6: Run the Application

```bash
mvn spring-boot:run
```

The Audit Microservice will start on the configured application port.

## 🔗 API Functionalities

Depending on the implemented controllers, the service may expose:

| HTTP Method | Functionality |
|---|---|
| GET | Get Audit Record By ID |
| GET | Get All Audit Records |
| GET | Get Audit Records By Customer ID |
| GET | Get Audit Records By Service Name |
| GET | Get Audit Records By Action Type |
| GET | Search Audit Records |
| GET | Pagination and Sorting |

*Note: Update endpoint paths according to your actual controller mappings.*

## 🧪 API Testing

All REST APIs can be tested using Postman.

Test the following scenarios:

- Consuming customer-related Kafka events.
- Consuming account-related Kafka events.
- Consuming transaction-related Kafka events.
- Consuming loan-related Kafka events.
- Storing audit records in MongoDB.
- Retrieving audit records by Audit ID.
- Retrieving customer activity history.
- Searching audit records.
- Handling invalid Kafka messages.
- Verifying event processing and persistence.

## ⚠️ Exception Handling

The application implements exception handling to manage audit-related errors consistently.

Examples:

- AuditNotFoundException
- AuditProcessingException
- InvalidAuditEventException
- ResourceNotFoundException
- BusinessException
- GlobalExceptionHandler

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Developing microservices using Spring Boot.
- Integrating MongoDB using Spring Data MongoDB.
- Implementing Kafka consumers.
- Developing event-driven microservice communication.
- Consuming events from multiple banking microservices.
- Maintaining centralized audit records.
- Working with NoSQL databases.
- Implementing RESTful APIs.
- Handling asynchronous event processing.
- Implementing exception handling.
- Understanding audit tracking and traceability in banking applications.
- Managing source code using Git and GitHub.

## 👨‍💻 Developer

**Mohd Hasan**

Java Backend Developer | Spring Boot | Microservices | MySQL | MongoDB | Apache Kafka

GitHub: [Your GitHub Profile](https://github.com/)

---

⭐ If you find this project useful, feel free to star the repository!
