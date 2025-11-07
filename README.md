# MCP Gemini CLI Test - Weather Service

A Spring Boot application demonstrating Model Context Protocol (MCP) server functionality with a simple mock weather service tool.

## Overview

This project is a simple MCP implementation for gemini-cli and Claude Desktop tests.

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/orio77/mcp_gemini_cli_test/
│   │       ├── McpGeminiCliTestApplication.java  # Main application
│   │       └── WeatherService.java               # Mock weather tool implementation
│   └── resources/
│       └── application.properties                # Configuration
└── test/
    └── java/
        └── com/orio77/mcp_gemini_cli_test/
            └── McpGeminiCliTestApplicationTests.java
```

## Configuration

The application is configured in `src/main/resources/application.properties`:

- **Application Name**: `weather-service`
- **Web Application**: Disabled (console application)
- **MCP Server**: Named `weather-mcp-server` (version 0.0.1)
- **Logging**: Disabled for quiet operation

## Available Tools

### getCurrentWeather

Returns current weather information for a specified location.

**Parameters:**

- `location` (required): The location to get weather for

**Response:**

- `location`: The requested location
- `temperature`: Current temperature
- `condition`: Weather condition description

**Example Response:**

```json
{
	"location": "New York",
	"temperature": "14°C",
	"condition": "Sunny"
}
```

## Building and Running

### Build without tests

```bash
mvn clean compile -DskipTests
```

### Build with package (JAR)

```bash
mvn clean package -DskipTests
```

### Run the application

```bash
mvn spring-boot:run
```

Or run the JAR directly:

```bash
java -jar target/mcp-gemini-cli-test-0.0.1-SNAPSHOT.jar
```

### Run tests

```bash
mvn test
```

## Dependencies

- **Spring Boot 3.5.7**: Core framework
- **Spring AI 1.0.3**: MCP server and tool capabilities
- **Spring Boot Actuator**: Monitoring and health checks
- **Lombok**: Reduces boilerplate code
- **SLF4J Simple**: Minimal logging implementation

## Development

### IDE Setup

The project includes configuration for:

- IntelliJ IDEA
- Eclipse/STS
- VS Code

### Maven Wrapper

The project includes Maven wrapper scripts:

- `mvnw` (Unix/Linux/macOS)
- `mvnw.cmd` (Windows)

Use these if Maven is not installed locally:

```bash
./mvnw clean package -DskipTests
```

## MCP Integration

This application serves as an MCP server that can be integrated with MCP-compatible clients. The weather service is automatically registered as a tool callback provider and exposed through the MCP protocol.

## License

This project is a demo/test application for Spring Boot and MCP integration.
