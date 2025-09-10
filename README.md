# Spring Batch Project

A comprehensive Spring Batch application demonstrating batch processing capabilities with Spring Boot integration.

## Features

- **Spring Boot Integration**: Modern Spring Boot application with auto-configuration
- **CSV Processing**: Read and process CSV files with validation
- **Data Transformation**: Transform data using ItemProcessor
- **Logging**: Comprehensive logging with job execution tracking
- **REST API**: REST endpoints to trigger and monitor batch jobs
- **Testing**: Unit tests with Spring Batch Test framework
- **Database Support**: H2 in-memory database for development, MySQL support for production

## Project Structure

```
spring-batch-project/
├── src/
│   ├── main/
│   │   ├── java/com/example/batch/
│   │   │   ├── SpringBatchApplication.java          # Main application class
│   │   │   ├── config/
│   │   │   │   ├── BatchConfiguration.java          # Batch job configuration
│   │   │   │   └── JobCompletionNotificationListener.java
│   │   │   ├── controller/
│   │   │   │   └── BatchController.java             # REST API endpoints
│   │   │   ├── model/
│   │   │   │   └── Person.java                      # Data model
│   │   │   ├── processor/
│   │   │   │   └── PersonItemProcessor.java         # Data transformation logic
│   │   │   └── writer/
│   │   │       └── PersonItemWriter.java            # Data output logic
│   │   └── resources/
│   │       ├── application.properties               # Configuration
│   │       └── sample-data.csv                      # Sample input data
│   └── test/
│       └── java/com/example/batch/
│           └── BatchConfigurationTest.java          # Unit tests
├── pom.xml                                          # Maven dependencies
└── README.md                                        # This file
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. Clone or download the project
2. Navigate to the project directory:
   ```bash
   cd spring-batch-project
   ```

3. Build the project:
   ```bash
   mvn clean compile
   ```

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## Usage

### Running Batch Jobs

#### Option 1: Automatic Execution
The batch job will run automatically when the application starts (configured in `application.properties`).

#### Option 2: REST API
Use the REST endpoints to control batch job execution:

- **Start a batch job:**
  ```bash
  curl -X POST http://localhost:8080/api/batch/start
  ```

- **Check batch service status:**
  ```bash
  curl -X GET http://localhost:8080/api/batch/status
  ```

### Sample Data

The project includes sample CSV data in `src/main/resources/sample-data.csv` with the following format:
```csv
firstName,lastName,email,age
John,Doe,john.doe@example.com,30
Jane,Smith,jane.smith@example.com,25
```

## Configuration

### Database Configuration

The application uses H2 in-memory database by default. You can access the H2 console at:
`http://localhost:8080/h2-console`

**Connection details:**
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

### Batch Configuration

Key configuration properties in `application.properties`:

```properties
# Enable/disable automatic job execution
spring.batch.job.enabled=true

# Chunk size for processing
batch.chunk.size=10

# Skip limit for error handling
batch.skip.limit=5
```

## Batch Job Flow

1. **ItemReader**: Reads data from `sample-data.csv`
2. **ItemProcessor**: Transforms data (converts names to uppercase, emails to lowercase)
3. **ItemWriter**: Outputs processed data (currently logs to console)
4. **JobListener**: Tracks job execution and performance metrics

## Testing

Run the test suite:
```bash
mvn test
```

The tests include:
- Complete job execution test
- Individual step execution test
- Integration tests with Spring Batch Test framework

## Extending the Project

### Adding New ItemReaders
Create new reader implementations in the `config` package and configure them in `BatchConfiguration.java`.

### Adding Database Persistence
Replace the `PersonItemWriter` with a database writer:
```java
@Bean
public JdbcBatchItemWriter<Person> databaseWriter() {
    return new JdbcBatchItemWriterBuilder<Person>()
            .itemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>())
            .sql("INSERT INTO people (first_name, last_name, email, age) VALUES (:firstName, :lastName, :email, :age)")
            .dataSource(dataSource)
            .build();
}
```

### Adding Error Handling
Configure skip and retry policies in the step configuration:
```java
.faultTolerant()
.skip(Exception.class)
.skipLimit(10)
.retry(Exception.class)
.retryLimit(3)
```

## Production Considerations

1. **Database**: Replace H2 with a production database (MySQL, PostgreSQL)
2. **Monitoring**: Add Spring Boot Actuator for health checks and metrics
3. **Security**: Implement authentication for REST endpoints
4. **Scaling**: Consider partitioning for large datasets
5. **Error Handling**: Implement comprehensive error handling and notification

## Dependencies

Key dependencies included:
- Spring Boot Starter Batch
- Spring Boot Starter Data JPA
- Spring Boot Starter Web
- H2 Database
- MySQL Connector
- Apache Commons CSV
- Spring Batch Test

## License

This project is created for educational and demonstration purposes.

## Support

For questions or issues, please refer to the Spring Batch documentation:
- [Spring Batch Reference Guide](https://docs.spring.io/spring-batch/docs/current/reference/html/)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
