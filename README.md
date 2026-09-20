# Hybrid Selenium Automation Framework

## 📌 Project Overview

This project is a Hybrid Automation Framework developed using Java, Selenium WebDriver, TestNG, and Maven.

The framework combines Test Driven Development (TTD) and Data Driven Development (DDD) approaches to create a reusable, maintainable, and scalable automation framework for web application testing.

The framework follows a structured Maven project architecture and uses the Page Object Model (POM) design pattern for maintaining web page elements and actions.

---

## 🛠️ Technologies & Tools

- Java
- Selenium WebDriver 4.34.0
- TestNG 7.11.0
- Apache POI 5.4.1
- Apache POI-OXML 5.4.1
- ExtentReports 5.1.2
- Maven
- Page Object Model (POM)

---

## 📦 Maven Dependencies

The following dependencies are configured in `pom.xml`:

| Dependency | Version | Purpose |
|---|---:|---|
| Selenium Java | 4.34.0 | Browser automation |
| Apache POI | 5.4.1 | Excel file handling |
| Apache POI-OXML | 5.4.1 | Excel `.xlsx` file handling |
| TestNG | 7.11.0 | Test execution and test management |
| ExtentReports | 5.1.2 | Execution reporting |

---

## 📂 Project Structure

```text
Project
│
├── src
│   │
│   ├── main
│   │   ├── java
│   │   │   ├── genericUtility
│   │   │   └── objectRepo
│   │   │
│   │   └── resources
│   │       └── Drivers
│   │
│   └── test
│       │
│       ├── java
│       │   └── testCaseRepo
│       │
│       └── resources
│           └── TestData
│
├── Extent Reports
├── Screenshots
├── pom.xml
├── testngExecution.xml
└── testng_groupExecution.xml
