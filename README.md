# 🔗 Personal Link Hub API

> A modern Spring Boot REST API for managing your personal social media links - like Linktree but for developers! Built with Java 17, Spring Boot 3, and PostgreSQL.

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- Docker & Docker Compose

### Setup & Run
```bash
# 1. Clone and build
git clone <repository-url>
cd links-api
mvn clean compile

# 2. Start database
docker-compose up -d

# 3. Run application
mvn spring-boot:run

# 4. Test API
curl http://localhost:8080/api/links
```

## 📋 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/links` | Get all active links |
| `GET` | `/api/links/{id}` | Get link by ID |
| `POST` | `/api/links` | Create new link |
| `PUT` | `/api/links/{id}` | Update link |
| `DELETE` | `/api/links/{id}` | Soft delete link |
| `GET` | `/api/links/search/title?query={keyword}` | Search by title |
| `GET` | `/api/links/count` | Get active links count |

## Link Entity Structure

```json
{
  "id": 1,
  "title": "Google",
  "url": "https://www.google.com",
  "description": "Popular search engine",
  "createdAt": "2025-10-02T10:30:00",
  "updatedAt": "2025-10-02T10:30:00",
  "isActive": true
}
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL 12+ or Docker for database
- (Optional) Docker and Docker Compose for easy database setup

## Running the Application

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd links-api
   ```

2. **Build the project**

   ```bash
   mvn clean compile
   ```

3. **Run the application**

   ```bash
   mvn spring-boot:run
   ```

4. **Set up PostgreSQL Database**

   **Option 1: Using Docker (Recommended)**
   ```bash
   # Start PostgreSQL using docker-compose
   docker-compose up -d
   ```

   **Option 2: Manual PostgreSQL Installation**
   - Install PostgreSQL on your system
   - Create a schema named `links` in the default `postgres` database
   - Ensure PostgreSQL is running on port 5432
   - Use username: `postgres`, password: `postgres`
   - Run: `CREATE SCHEMA IF NOT EXISTS links;`

5. **Access the application**
   - API Base URL: `http://localhost:8080/api/links`

## Database Configuration

### PostgreSQL (Default)

The application is configured to use PostgreSQL with the following settings:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres?currentSchema=links
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.default_schema=links
```

### Alternative Database Options

**H2 In-Memory (for testing):**
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

**MySQL:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/linksdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

## Testing the API

### Create a Link

```bash
curl -X POST http://localhost:8080/api/links \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Example Link",
    "url": "https://example.com",
    "description": "An example link"
  }'
```

### Get All Links

```bash
curl http://localhost:8080/api/links
```

### Search Links by Title

```bash
curl "http://localhost:8080/api/links/search/title?query=Google"
```

## Project Structure

```
src/
├── main/
│   ├── java/com/example/linksapi/
│   │   ├── LinksApiApplication.java      # Main application class
│   │   ├── controller/
│   │   │   └── LinkController.java       # REST controller
│   │   ├── entity/
│   │   │   └── Link.java                 # JPA entity
│   │   ├── repository/
│   │   │   └── LinkRepository.java       # JPA repository
│   │   └── service/
│   │       └── LinkService.java          # Business logic
│   └── resources/
│       ├── application.properties        # Configuration
│       └── data.sql                      # Sample data
└── test/
    └── java/com/example/linksapi/
        └── LinksApiApplicationTests.java # Basic tests
```

## Technologies Used

- **Spring Boot 3.2.0** - Framework
- **Spring Data JPA** - Data persistence
- **Spring Web** - REST API
- **PostgreSQL** - Primary database
- **H2 Database** - Alternative for testing
- **MySQL Connector** - Alternative database option
- **Bean Validation** - Input validation
- **Maven** - Build tool
- **JUnit 5** - Testing

## Development Notes

- The application uses Jakarta EE instead of Java EE (Spring Boot 3.x requirement)
- H2 console is enabled for development (`/h2-console`)
- CORS is enabled for web application integration
- SQL logging is enabled for debugging
- Automatic database schema generation with sample data
