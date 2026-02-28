# Metadata Backend Service

A Spring Boot REST API for managing metadata resources.

## Tech Stack

- **Java 25** / **Spring Boot 4.0.3**
- **SpringDoc OpenAPI** — auto-generated API docs
- **Lombok**
- **Maven**

## Getting Started

### Prerequisites

- Java 25+
- Maven 3.9+

### Run Locally

```bash
mvn spring-boot:run
```

The server starts on **http://localhost:8081**.

### Build

```bash
mvn clean package
```

## API Endpoints

| Method | Endpoint              | Description          |
|--------|-----------------------|----------------------|
| GET    | `/api/metadata`       | Get all metadata     |
| GET    | `/api/metadata/{id}`  | Get metadata by ID   |
| POST   | `/api/metadata`       | Create new metadata  |

## API Documentation

Once the app is running:

- **Swagger UI:** [http://localhost:8081/swagger-ui/index.html](http://localhost:8081/swagger-ui/index.html)
- **OpenAPI JSON:** [http://localhost:8081/v3/api-docs](http://localhost:8081/v3/api-docs)

## Project Structure

```
src/main/java/com/example/
├── MetadataBeApplication.java      # Entry point
├── controller/
│   └── MetadataController.java     # REST endpoints
├── model/
│   └── Metadata.java               # Data model
└── service/
    └── MetadataService.java         # Business logic
```
