# Resource Management Application

A Spring Boot REST API application for managing customer resources with PostgreSQL database, Flyway migrations, and Docker Compose integration.

## 📋 Table of Contents

- [Overview](#overview)
- [Technologies](#technologies)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Database Schema](#database-schema)
- [Development](#development)
- [Troubleshooting](#troubleshooting)

## 🎯 Overview

This application provides a RESTful API for managing customer preferences for fruits and vegetables. It demonstrates:
- Spring Boot 3.5.6 with Java 21
- Spring Data JPA for database operations
- PostgreSQL database with custom schema
- Flyway for database migrations
- Docker Compose for containerized PostgreSQL
- Custom validation using enum constraints
- Automatic schema management

## 🛠 Technologies

- **Java**: 21
- **Spring Boot**: 3.5.6
- **Build Tool**: Gradle 8.14.3
- **Database**: PostgreSQL 18.1
- **Migration Tool**: Flyway
- **Container**: Docker & Docker Compose
- **Additional Libraries**:
  - Spring Data JPA
  - Spring Validation
  - Lombok
  - Spring DevTools

## ✅ Prerequisites

Before running this application, ensure you have the following installed:

1. **Java Development Kit (JDK) 21**
   - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
   - Verify: `java -version`

2. **Docker Desktop**
   - Download from [Docker](https://www.docker.com/products/docker-desktop/)
   - Ensure Docker Desktop is running before starting the application
   - Verify: `docker --version`

3. **Git** (optional, for cloning)
   - Download from [Git](https://git-scm.com/downloads)

## 📁 Project Structure

```
resource-management/
├── src/
│   ├── main/
│   │   ├── java/org/snigdha/practice/
│   │   │   ├── annotation/          # Custom validation annotations
│   │   │   ├── controller/          # REST controllers
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── entity/              # JPA entities
│   │   │   ├── repository/          # Spring Data repositories
│   │   │   ├── service/             # Business logic
│   │   │   ├── validator/           # Custom validators
│   │   │   └── ResourceManagementApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/migration/        # Flyway migration scripts
│   │           ├── V1__Create_customers_table.sql
│   │           └── V2__Insert_sample_customers.sql
│   └── test/                        # Test files
├── build.gradle.kts                 # Gradle build configuration
├── compose.yaml                     # Docker Compose configuration
├── gradlew                          # Gradle wrapper (Unix)
├── gradlew.bat                      # Gradle wrapper (Windows)
└── README.md
```

## ⚙️ Configuration

### Application Properties

Located at `src/main/resources/application.properties`:

```properties
# Application Name
spring.application.name=resource-management

# PostgreSQL Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/resource_management?currentSchema=customer
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true

# Flyway Configuration
spring.flyway.enabled=true
spring.flyway.baseline-on-migrate=true
spring.flyway.locations=classpath:db/migration
spring.flyway.schemas=customer
```

### Docker Compose Configuration

Located at `compose.yaml`:

```yaml
services:
  postgres:
    image: 'postgres:latest'
    environment:
      - 'POSTGRES_DB=resource_management'
      - 'POSTGRES_PASSWORD=postgres'
      - 'POSTGRES_USER=postgres'
    ports:
      - '5432:5432'
```

## 🚀 Getting Started

### 1. Start Docker Desktop

**Windows/Mac:**
- Open Docker Desktop application
- Wait for Docker to start (Docker icon in system tray should show "running")

**Linux:**
```bash
sudo systemctl start docker
```

### 2. Clone the Repository (if applicable)

```bash
git clone <repository-url>
cd resource-management
```

### 3. Start the Application

#### Option A: Using Gradle Wrapper (Recommended)

**Windows (PowerShell):**
```powershell
.\gradlew.bat bootRun
```

**Linux/Mac/WSL:**
```bash
./gradlew bootRun
```

#### Option B: With Automatic Docker Compose

The application automatically manages Docker Compose through the `spring-boot-docker-compose` dependency:
- **On startup**: Detects and starts PostgreSQL container if not running
- **On shutdown**: Can optionally stop the container

### 4. Verify Application Started

Look for this message in the console:
```
Started ResourceManagementApplication in X.XXX seconds
Tomcat started on port 8080 (http) with context path '/'
```

Access the application at: **http://localhost:8080**

## 📡 API Endpoints

### Base URL
```
http://localhost:8080/customers
```

### Available Endpoints

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `GET` | `/customers/hello` | Test endpoint | - |
| `POST` | `/customers/create` | Create a new customer | CustomerDto |
| `GET` | `/customers` | Get all customers | - |
| `GET` | `/customers/{id}` | Get customer by ID | - |
| `PUT` | `/customers/{id}` | Update customer | CustomerDto |
| `DELETE` | `/customers/{id}` | Delete customer | - |

### Example Request

**Create Customer:**
```bash
curl -X POST http://localhost:8080/customers/create \
  -H "Content-Type: application/json" \
  -d '{
    "fruitName": "GRAPES",
    "vegetableName": "CARROT"
  }'
```

**Get All Customers:**
```bash
curl http://localhost:8080/customers
```

### CustomerDto Schema

```json
{
  "fruitName": "GRAPES | GUAVA",
  "vegetableName": "CARROT | POTATO" 
}
```

**Validation Rules:**
- `fruitName`: Required, must be either "GRAPES" or "GUAVA"
- `vegetableName`: Optional, must be either "CARROT" or "POTATO" if provided

## 🗄️ Database Schema

### Customer Table

The application uses a **custom schema** called `customer` in PostgreSQL.

**Table Name:** `customers`

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| `id` | BIGSERIAL | PRIMARY KEY | Auto-generated customer ID |
| `fruit_name` | VARCHAR(50) | NOT NULL | Customer's preferred fruit |
| `vegetable_name` | VARCHAR(50) | NULL | Customer's preferred vegetable |
| `created_at` | TIMESTAMP | DEFAULT NOW() | Record creation timestamp |
| `updated_at` | TIMESTAMP | DEFAULT NOW() | Record update timestamp |

**Indexes:**
- `idx_fruit_name` on `fruit_name`
- `idx_vegetable_name` on `vegetable_name`

### Flyway Migrations

The database schema is managed through Flyway migrations located in `src/main/resources/db/migration/`:

1. **V1__Create_customers_table.sql**
   - Creates the `customers` table
   - Adds indexes for performance
   - Adds table and column comments

2. **V2__Insert_sample_customers.sql**
   - Inserts 6 sample customer records for testing

**Migration Execution:**
- Migrations run automatically on application startup
- Flyway tracks applied migrations in `customer.flyway_schema_history` table
- Schema validation occurs before Hibernate initialization

## 🔧 Development

### Build the Application

```bash
# Windows
.\gradlew.bat build

# Linux/Mac/WSL
./gradlew build
```

### Run Tests

```bash
# Windows
.\gradlew.bat test

# Linux/Mac/WSL
./gradlew test
```

### Clean Build

```bash
# Windows
.\gradlew.bat clean build

# Linux/Mac/WSL
./gradlew clean build
```

### Access H2 Console (Development)

The application includes H2 console for database inspection:

**URL:** http://localhost:8080/h2-console

**Connection Settings:**
- **JDBC URL:** `jdbc:postgresql://127.0.0.1:5432/resource_management`
- **Username:** `postgres`
- **Password:** `postgres`

## 🛑 Stopping the Application

### Stop Spring Boot Application

Press `Ctrl+C` in the terminal where the application is running.

### Stop Docker Compose

```bash
docker compose -f compose.yaml down
```

This will:
- Stop the PostgreSQL container
- Remove the container
- Preserve the database data (unless volumes are removed)

### Stop and Remove Volumes

```bash
docker compose -f compose.yaml down -v
```

⚠️ **Warning:** This will delete all database data!

### Check Running Containers

```bash
docker ps
```

## 🐛 Troubleshooting

### Issue: Application fails with "missing table [customers]"

**Cause:** Schema mismatch between Flyway migrations and JPA entities.

**Solution:**
1. Ensure `@Table(name = "customers", schema = "customer")` is set on the Customer entity
2. Restart Docker containers:
   ```bash
   docker compose down
   docker compose up -d
   ```
3. Restart the application

### Issue: Port 8080 already in use

**Solution:**
1. Find and stop the process using port 8080:
   ```bash
   # Windows
   netstat -ano | findstr :8080
   taskkill /PID <PID> /F
   
   # Linux/Mac
   lsof -i :8080
   kill -9 <PID>
   ```
2. Or change the port in `application.properties`:
   ```properties
   server.port=8081
   ```

### Issue: Docker is not running

**Solution:**
1. Start Docker Desktop
2. Wait for Docker to fully start
3. Verify with: `docker ps`

### Issue: Database connection refused

**Solution:**
1. Check if PostgreSQL container is running:
   ```bash
   docker ps
   ```
2. If not running, start it:
   ```bash
   docker compose up -d
   ```
3. Check database credentials in `application.properties` match `compose.yaml`

### Issue: Flyway migration failed

**Solution:**
1. Check migration files for syntax errors
2. Repair Flyway metadata:
   ```bash
   docker exec -it resource-management-postgres-1 psql -U postgres -d resource_management -c "DELETE FROM customer.flyway_schema_history WHERE success = false;"
   ```
3. Restart the application

### Connect to PostgreSQL Database

```bash
docker exec -it resource-management-postgres-1 psql -U postgres -d resource_management
```

**Useful PostgreSQL Commands:**
```sql
-- List schemas
\dn

-- Switch to customer schema
SET search_path TO customer;

-- List tables
\dt

-- Query customers
SELECT * FROM customer.customers;

-- View table structure
\d customer.customers

-- Exit
\q
```

## 📝 Additional Notes

- **DevTools**: The application includes Spring DevTools for automatic restart during development
- **LiveReload**: Available on port 35729 for browser auto-refresh
- **Default Profile**: Application runs with "default" profile if no profile is specified
- **Schema Management**: Using `validate` mode - Hibernate only validates schema, doesn't modify it
- **Database Schema**: All tables are created in the `customer` schema, not the default `public` schema

## 📄 License

[Add your license information here]

## 👥 Contributors

[Add contributors information here]

---

**Happy Coding!** 🚀
