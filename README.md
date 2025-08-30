# Kafka Demo Project

A Spring Boot application demonstrating Apache Kafka integration with Confluent Cloud.

## Prerequisites

- Java 17
- Maven 3.9+
- Access to a Confluent Cloud Kafka cluster

## Project Structure

The project includes:

- Kafka Producer and Consumer implementations
- REST API endpoints for publishing messages
- Order processing functionality
- Avro schema support

## Configuration

1. Create `application.yml` in `src/main/resources`:

```yaml
spring:
  kafka:
    bootstrap-servers: <your-kafka-bootstrap-servers>
    properties:
      security.protocol: SASL_SSL
      sasl.mechanism: PLAIN
      sasl.jaas.config: >
        org.apache.kafka.common.security.plain.PlainLoginModule
        required username='<your-username>'
        password='<your-password>';
      session.timeout.ms: 45000
    consumer:
      group-id: springboot-consumer
      auto-offset-reset: earliest
      key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
      value-deserializer: org.apache.kafka.common.serialization.StringDeserializer
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.apache.kafka.common.serialization.StringSerializer
```

## Building the Project

```bash
# Using Maven wrapper
./mvnw clean install

# Or using Maven directly
mvn clean install
```

## Running the Application

```bash
./mvnw spring-boot:run
```

## API Endpoints

### Publish Simple Message

```http
POST /api/kafka/publish?message=<your-message>
```

### Publish Order

```http
POST /api/kafka/publishOrder?orderId=<id>&productId=<id>&status=<status>
```

## Testing

The application includes:

- Consumer service that processes orders based on status
- Logging of received messages
- Spring Boot test configuration

Run tests using:

```bash
./mvnw test
```

## Dependencies

- Spring Boot 3.5.5
- Spring Kafka 3.2.5
- Confluent Platform 7.8.0
- Spring Boot Actuator
- Spring Boot Web

## Project Structure

```
src/
├── main/
│   ├── avro/
│   │   └── orders.avsc        # Avro schema definition
│   ├── java/
│   │   └── com/majeed/kafkademo/
│   │       ├── controller/    # REST controllers
│   │       ├── data/         # Data models
│   │       └── service/      # Kafka services
│   └── resources/
│       └── application.yml   # Application configuration
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request
