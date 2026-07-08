# i2i Academy - Test Automation Homework

This repository contains the solution for the i2i Academy Test Automation homework, covering UI automation, API automation, and performance/stress testing.

## Technologies Used

- **Java** + **Maven**
- **Selenium WebDriver** – UI test automation
- **REST Assured** – API test automation
- **JUnit 5** – test runner and assertions
- **Apache JMeter** – performance and stress testing
- **Nginx** – local server used as the stress test target

## Project Structure

```
├── src/test/java
│   ├── LoginTest.java   # Selenium UI automation (login scenarios)
│   └── ApiTest.java     # REST Assured API automation (GET/POST)
├── jmeter
│   └── stress-test.jmx  # JMeter stress test plan
└── pom.xml
```

## 1. UI Automation (Selenium)

`LoginTest.java` automates the login flow on a demo test page (`practicetestautomation.com`):
- **testSuccessfulLogin** – logs in with valid credentials and verifies the success page.
- **testInvalidUsername** – logs in with an invalid username and verifies the error message.

## 2. API Automation (REST Assured)

`ApiTest.java` tests the [JSONPlaceholder](https://jsonplaceholder.typicode.com) API:
- **testGetSinglePost** – sends a GET request and validates status code, response time, and body fields.
- **testCreateNewPost** – sends a POST request and validates status code, response time, and returned body values.

## 3. Performance & Stress Testing (JMeter + Nginx)

`jmeter/stress-test.jmx` contains a Test Plan that simulates 100 concurrent users (10 loops each, 1000 requests total) against a local Nginx dummy endpoint (`/api/test`). Results showed a 0% error rate under load.

## How to Run

```
mvn test
```

This runs both `LoginTest` and `ApiTest` (requires Chrome installed on the machine).