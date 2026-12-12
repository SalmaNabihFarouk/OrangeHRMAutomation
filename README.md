# OrangeHRM Web Automation Testing Project

UI test automation framework for the [OrangeHRM demo application](https://opensource-demo.orangehrmlive.com/web/index.php/), built with **Java, Selenium WebDriver, TestNG, Maven and Allure**, following the **Page Object Model**.

## Table of Contents
- [Tech Stack](#tech-stack)
- [Framework Features](#framework-features)
- [Test Scenarios](#test-scenarios)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Test Data](#test-data)
- [Prerequisites](#prerequisites)
- [How to Run](#how-to-run)
- [Allure Report](#allure-report)
- [Notes](#notes)

## Tech Stack
| Tool | Purpose |
|---|---|
| Java 17+ | Programming language |
| Selenium WebDriver 4.27 | Browser automation (Chrome) |
| TestNG 7.10 | Test runner, DataProviders, parallel execution |
| Maven | Build and dependency management |
| Gson | Reading JSON test data |
| Allure 2.29 + AspectJ | Reporting and test steps |

## Framework Features
- **Page Object Model**: locators and page actions live in `pages`, assertions live in the tests.
- **Data-driven testing**: usernames, passwords and employee names are stored in JSON files and read with TestNG `@DataProvider` (Gson). No test data is hardcoded in the tests.
- **Parallel execution**: `testng.xml` uses `parallel="tests"` with `thread-count="3"`.
- **Thread safety**: `ThreadLocal<WebDriver>` in the base class, so each thread has its own browser.
- **Externalized configuration**: `config.properties` (base URL, browser, explicit wait) read with `java.util.Properties`.
- **Explicit waits** (`WebDriverWait` and `ExpectedConditions`) instead of `Thread.sleep`.
- **Allure reporting** with `@Step` annotations for readable test steps.

## Test Scenarios
| # | Scenario | Class |
|---|---|---|
| 1 | Valid login opens the Dashboard (URL and header) | `LoginTests` |
| 2 | Invalid login shows "Invalid credentials" | `LoginTests` |
| 3 | Empty login fields show "Required" under both fields | `LoginTests` |
| 4 | Add an employee, then search for it in PIM > Employee List | `PimTests` |
| 5 | Search for a non-existing employee shows "No Records Found" | `PimTests` |
| 6 | Open Add Employee page (URL, First Name and Last Name fields) | `PimTests` |
| 7 | Add employee without First Name shows "Required" | `PimTests` |
| 8 | End-to-end: add a new employee, verify Personal Details, find it in the list | `PimTests` |
| 9 | Admin > User Management > Users > Add: form contains User Role, Employee Name, Username, Password | `AdminTests` |
| 10 | Footer link "OrangeHRM, Inc" opens orangehrm.com in a new tab | `FooterTests` |
| 11 | Sidebar contains Admin, PIM, Leave, Time, Recruitment, My Info, Performance, Dashboard, Directory | `DashboardTests` |

## Project Structure
```
OrangeHRMAutomation
├── src
│   ├── main
│   │   └── java
│   │       ├── pages          # LoginPage, DashboardPage, PimPage, AddEmployeePage,
│   │       │                  # PersonalDetailsPage, AdminPage, AddUserPage, FooterPage
│   │       └── utils          # ConfigReader, JsonReader
│   └── test
│       ├── java               # BaseTests and test classes
│       └── resources
│           ├── config.properties
│           └── testdata       # users.json, invalid-users.json
├── testng.xml
├── pom.xml
└── allure-report              # Generated static Allure report
```

## Configuration
`src/test/resources/config.properties`:
```properties
base.url=https://opensource-demo.orangehrmlive.com/web/index.php/
browser=chrome
explicit.wait=10
```

## Test Data
Test data is stored as JSON in `src/test/resources/testdata`:
- `users.json`: valid user and employee data (username, password, first name, last name, ...).
- `invalid-users.json`: invalid credentials for the negative login test.

Each JSON object becomes one test run through the `@DataProvider`.

## Prerequisites
- JDK 17 or higher
- Maven (added to PATH)
- Google Chrome
- [Allure Commandline](https://allurereport.org/docs/install/)

## How to Run
Run all tests (uses `testng.xml`):
```
mvn test
```

## Allure Report
Generate the static HTML report:
```
allure generate allure-results --clean -o allure-report
```
Open it locally:
```
allure open allure-report
```
The generated `allure-report` folder is committed to this repository. The raw `allure-results` folder is ignored through `.gitignore`.

## Notes
- The tests run against a public demo site, so data can change and the site can be slow at times.
- In OrangeHRM 5.9 the employee search filter is collapsed by default, so the page object opens it before typing.
- The footer link opens a new tab, so the test switches windows before asserting the URL.