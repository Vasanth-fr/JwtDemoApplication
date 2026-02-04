Key Features
Security: JWT-based authentication using Spring Security.

Aspect-Oriented Programming (AOP): Automated logging for all Controller and Service methods (tracks entry, exit, and exceptions).

Logging: Custom Log4j2 configuration with console output and rolling file storage.

Testing: JUnit 5 and Mockito implementation for verifying service logic and API behavior.

 Tech Stack
Java 17

Spring Boot 3

Spring Security

Log4j2 / SLF4J

Maven

JUnit 5 / Mockito

📂 Project Structure
com.revature.jwtdemo.config: Security and JWT filter configurations.

com.revature.jwtdemo.aop: Contains LoggingAspect for cross-cutting concerns.

com.revature.jwtdemo.controller: REST endpoints for user auth (Register/Login).

com.revature.jwtdemo.service: Business logic and password encoding.

 Logging Implementation
The LoggingAspect uses the following pointcuts to monitor the app:

Before: Logs method signatures upon entry.

AfterReturning: Logs successful method completion.

AfterThrowing: Captures and logs exceptions with error messages.

Log4j2 Config: Logs are printed to the console and saved to /logs/application.log with a daily rolling policy.

Setup & Running
Clone the repo:
git clone https://github.com/your-username/jwtdemo.git

Build the project:
mvn clean install

Run the application:
mvn spring-boot:run

Running Tests:
Run the following command to execute the test suite:
mvn test
