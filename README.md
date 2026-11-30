# QualitySphere — QA Automation Framework

QualitySphere is an end-to-end QA automation project designed to demonstrate software testing skills using industry-relevant tools and technologies.

The project covers UI automation, API testing, database testing, continuous integration, test reporting, and defect management.

## Project Objectives

- Automate web application testing using Selenium WebDriver.
- Implement test execution and assertions using TestNG.
- Perform API testing using Postman.
- Validate database records using MySQL and JDBC.
- Integrate automated tests with Jenkins CI/CD.
- Generate execution reports using Allure.
- Track test activities and defects using Jira.

## Application Under Test

- **Application:** SauceDemo
- **URL:** https://www.saucedemo.com/
- **Automation:** Selenium WebDriver

## Technology Stack

| Category | Technology |
|---|---|
| Programming Language | Java 21 |
| Build Tool | Maven |
| IDE | IntelliJ IDEA |
| UI Automation | Selenium WebDriver |
| Test Framework | TestNG |
| Design Pattern | Page Object Model (POM) |
| Test Data Management | Apache POI (Excel) |
| API Testing | Postman |
| Database | MySQL |
| Database Connectivity | JDBC |
| Logging | Log4j2 |
| Test Reporting | Allure Reports |
| CI/CD | Jenkins |
| Test Management | Jira |
| Version Control | Git and GitHub |

## Key Features

- Selenium-based UI automation.
- Positive and negative login test scenarios.
- Data-driven testing using Excel.
- Explicit waits and Page Object Model.
- Automatic screenshots on test failures.
- Logging with Log4j2.
- API testing with GET, POST, PUT, and DELETE requests.
- Database validation using MySQL and JDBC.
- Jenkins pipeline for automated test execution.
- Allure test reporting.

## Project Structure

```text
QualitySphere/
│
├── database/
│   └── qualitysphere_db_setup.sql
│
├── postman/
│   └── QualitySphere_API_Testing.postman_collection.json
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/qualitysphere/pages/
│   │           └── LoginPage.java
│   │
│   └── test/
│       ├── java/
│       │   └── com/qualitysphere/
│       │       ├── base/
│       │       │   └── BaseTest.java
│       │       ├── ui/
│       │       │   ├── HomePageTest.java
│       │       │   ├── LoginTest.java
│       │       │   ├── NegativeLoginTest.java
│       │       │   ├── DataDrivenLoginTest.java
│       │       │   └── ExcelDataDrivenLoginTest.java
│       │       ├── database/
│       │       │   ├── DatabaseConnection.java
│       │       │   └── DatabaseTest.java
│       │       └── utils/
│       │           ├── ExcelUtils.java
│       │           └── ScreenshotUtils.java
│       │
│       └── resources/
│           ├── config.properties
│           ├── log4j2.xml
│           └── testdata/
│               └── LoginTestData.xlsx
│
├── Jenkinsfile
├── pom.xml
└── README.md
```
## Prerequisites

Install the following before running the project:

- Java JDK 21
- IntelliJ IDEA
- Git
- MySQL Server and MySQL Workbench
- Postman
- Jenkins (optional, for CI/CD execution)
- Google Chrome

## Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/Kushagrajas/QualitySphere.git
```

### 2. Open the Project

- Open IntelliJ IDEA.
- Select **Open**.
- Choose the cloned QualitySphere folder.
- Allow Maven to load the dependencies.

### 3. Configure MySQL

- Open MySQL Workbench.
- Run the SQL script located at `database/qualitysphere_db_setup.sql`.
- Configure the `MYSQL_PASSWORD` environment variable with your MySQL password.
- Ensure MySQL Server is running.

### 4. Run Automated Tests

- Open the project in IntelliJ IDEA.
- Navigate to the test classes under `src/test/java`.
- Right-click a test class and select **Run**.

### 5. Generate Allure Report

Run the following Maven goal from IntelliJ's Maven tool window:

```bash
allure:serve
```

### 6. Run Tests Through Jenkins

- Open Jenkins.
- Configure the project pipeline using the repository's `Jenkinsfile`.
- Configure the required Java, Maven, Allure tools, and MySQL credentials.
- Run the `QualitySphere-CI` pipeline.

## API Testing

The Postman collection is available at:

`postman/QualitySphere_API_Testing.postman_collection.json`

Import this collection into Postman to execute the GET, POST, PUT, and DELETE API requests.

## Database Testing

QualitySphere uses MySQL and JDBC to validate:

- Total user records.
- Active user status.
- Locked user status.
- Inactive user status.
- Non-existing user validation.

## CI/CD Pipeline

The Jenkins pipeline automates:

1. GitHub repository checkout.
2. Maven build and test execution.
3. Selenium UI and MySQL database tests.
4. Allure report generation.
5. JUnit test result publishing.

## Author

**QualitySphere — QA Automation Portfolio Project**