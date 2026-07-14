# Selenium Web Automation

A Java-based web automation testing framework built using Selenium WebDriver, TestNG, and Maven. The project follows the Page Object Model (POM) design pattern to create maintainable and reusable automated UI tests for common web application workflows.

## Features

- Automated browser testing using Selenium WebDriver
- Test execution with TestNG
- Maven-based dependency management
- Page Object Model (POM) architecture
- Functional and regression test scenarios
- Explicit waits for reliable element interaction
- Cross-browser support can be extended easily

## Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager

## Project Structure

```
selenium-web-automation
│
├── src
│   ├── main
│   │   └── java
│   │       ├── pages
│   │       └── utils
│   │
│   └── test
│       └── java
│           ├── base
│           └── tests
│
├── testng.xml
├── pom.xml
└── README.md
```

## Test Scenarios

The framework currently automates the following scenarios:

### Login Tests

- Valid login
- Invalid login
- Logout functionality

### Navigation Tests

- Navigation between pages
- Page load verification

### Form Validation Tests

- Successful registration form submission
- Required field validation

## Design Pattern

The framework is implemented using the **Page Object Model (POM)**.

Each web page is represented as a separate Java class that encapsulates:

- Web element locators
- Page-specific actions
- Reusable methods

This improves code readability, maintainability, and scalability.

## Getting Started

### Clone the repository

```bash
git clone https://github.com/<your-username>/selenium-web-automation.git
```

### Navigate to the project

```bash
cd selenium-web-automation
```

### Install dependencies

```bash
mvn clean install
```

### Run the test suite

```bash
mvn test
```

## Test Report

The framework executes automated TestNG test cases through Maven.

After execution, reports are generated under:

```
target/surefire-reports
```

## Future Enhancements

- Cross-browser execution
- Screenshot capture on test failure
- Extent Reports integration
- CI/CD using GitHub Actions
- Data-driven testing using Excel/CSV
- Parallel test execution

## Author

Gangala Tanishka
