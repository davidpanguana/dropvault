# DropVault

**DropVault** is a Java-based attachment storage service designed to provide an abstraction for storing and managing digital files through interchangeable object-storage providers.

The project follows a modular architecture that separates attachment operations from the underlying storage implementation.

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Maven
- JUnit 5 and Mockito
- Docker

## Current Features

- Health-check endpoint.
- Attachment storage service.
- Input validation for storage keys and file content.
- Object-storage abstraction through `ObjectStorageClient`.
- In-memory storage implementation.
- Unit and application-context tests.
- Multi-stage Docker build.

## Architecture

The current implementation consists of three main components:

| Component | Responsibility |
|---|---|
| `AttachmentService` | Validates and coordinates attachment storage operations. |
| `ObjectStorageClient` | Defines the object-storage interface. |
| `InMemoryObjectStorageClient` | Implements temporary in-memory object storage. |

This separation allows the storage implementation to be replaced without changing the attachment service's core responsibilities.

## API

### Health Check

**Endpoint:** `GET /health`

Returns:

```text
OK
```

## Requirements

- Java 21
- Docker (optional, for containerized execution)

## Running Locally

Run the application using the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on port `8080` by default.

## Running Tests

Execute:

```bash
./mvnw test
```

On Windows:

```powershell
.\mvnw.cmd test
```

## Docker

Build the Docker image:

```bash
docker build -t dropvault:local .
```

Run the container:

```bash
docker run -p 8080:8080 dropvault:local
```

The application will be accessible on:

```text
http://localhost:8080
```

## Current Limitations

- Object storage is currently in-memory and is not persistent across application restarts.
- External object-storage integration is not yet implemented.
- Attachment upload and download REST endpoints are not yet available.

## Project Status

DropVault is under active development. Future iterations will focus on persistent object storage, security, automated CI/CD, monitoring and observability.

## License

No license has been defined yet.
