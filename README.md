# Fullstack Backend

A RESTful backend application built with **Spring Boot 3.3.2** and **Java 17**, featuring JPA/Hibernate for database operations and support for both MySQL (production) and H2 (development) databases.

## 🚀 Tech Stack

- **Java 17**
- **Spring Boot 3.3.2**
  - Spring Web (REST API)
  - Spring Data JPA
  - Spring Boot DevTools
- **MySQL** (Production)
- **H2 Database** (Development)
- **Maven** (Build Tool)

## 📋 Features

- RESTful API endpoints
- Database abstraction with JPA/Hibernate
- Profile-based configuration (dev/prod)
- H2 console for development
- Health check endpoint

## 🛠️ Setup & Installation

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL (for production profile)

### Clone Repository
```bash
git clone <your-repo-url>
cd fullstack-backend
```

### Run with Development Profile (H2 Database)
```bash
./mvnw spring-boot:run -P dev
```

Or using the JAR:
```bash
./mvnw clean package -P dev -DskipTests
java -jar target/fullstack-backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
```

### Run with Production Profile (MySQL)
Configure your MySQL database in `application.properties`, then:
```bash
./mvnw spring-boot:run
```

## 🌐 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Home endpoint |
| GET | `/api/health` | Health check |
| GET | `/h2-console` | H2 Database Console (dev only) |

## 📝 Configuration

**Development (H2):**
- Database: In-memory H2
- H2 Console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:testdb`

**Production (MySQL):**
- Configure database credentials in `application.properties`

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

## 📄 License

This project is open source and available under the MIT License.
