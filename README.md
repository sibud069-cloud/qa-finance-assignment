# QA Engineer Take Home Assignment

## Application Chosen

### OrangeHRM Demo

URL:
https://opensource-demo.orangehrmlive.com/

### Reason for Selection

OrangeHRM provides a stable login workflow suitable for testing positive, negative, and boundary scenarios. It is easy to automate using Selenium and follows common business application patterns.

---

## Framework and Language Used

### UI Automation

- Java
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager

### API Automation

- Java
- Rest Assured
- TestNG

---

## Project Structure

```text
src/test/java

pages
 └── LoginPage.java

tests
 ├── LoginTest.java
 └── ApiTest.java

utils
 └── BaseTest.java
```

---

## Manual Test Cases

Module Tested:

- Login Module

Coverage:

- Positive Scenarios
- Negative Scenarios
- Boundary Value Scenario

File:

manual-test-cases.md

---

## UI Automation Scenarios

1. Valid Login Test
2. Invalid Login Test

Framework:

- Selenium
- TestNG

Design Pattern:

- Page Object Model (POM)

---

## API Automation Scenarios

Public API Used:

https://jsonplaceholder.typicode.com/

Test Cases:

1. GET Request Validation
2. POST Request Validation
3. Invalid Endpoint Validation

Framework:

- Rest Assured
- TestNG

---

## How to Run the Tests

### Prerequisites

- Java 17+
- Maven
- Chrome Browser
- IntelliJ IDEA

### Steps

1. Clone the repository

2. Open the project in IntelliJ IDEA

3. Maven will download dependencies automatically

4. Run UI Tests

```text
LoginTest.java
```

5. Run API Tests

```text
ApiTest.java
```

---

## Assumptions

- Internet connection is available.
- Chrome browser is installed.
- OrangeHRM demo application is accessible.

---

## Limitations

- Only Login module was automated.
- API testing uses a public API (JSONPlaceholder).
- Test data is static.
