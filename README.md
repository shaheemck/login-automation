# Login Automation – QA Internship Assignment

Automated login functionality testing using Selenium WebDriver, TestNG, and Java.

---

## 📋 Project Overview

This repository contains the solution for the "Login Page Test Case & Automation" QA internship assignment for the Janitri Dashboard.

- Tested Application: [Janitri Dev Dashboard](https://dev-dash.janitri.in/)
- Objective: Automate login page UI validation, focusing on both positive and negative scenarios (invalid credentials only) using Java, Selenium WebDriver, the Page Object Model (POM) pattern, and TestNG.

---

## 🚀 Features

- Comprehensive test coverage of login page (UI, negative, and functional cases)
- Page Object Model: Encapsulated UI interactions in `LoginPage.java`
- TestNG-Based Test Suite: Organized and prioritized test cases
- Robust Selenium WebDriver Setup: Automated Chrome browser configuration via `BaseTest.java`
- Scenario Coverage:
  - Page load verification
  - Login button state with empty fields
  - Password masking and visibility toggle
  - Invalid login error message checks
  - Blank-field submission behavior
  - Presence of all expected UI elements

---

## 🏗️ Project Structure

```
login-automation
├── pom.xml
└── src
    ├── main
    │   └── java
    │       └── pages
    │           └── LoginPage.java
    └── test
        └── java
            ├── base
            │   └── BaseTest.java
            └── tests
                └── LoginTests.java
```

---

## ⚙️ Prerequisites

- Java 17
- Maven 3.x
- Google Chrome browser (latest recommended)
- ChromeDriver matching your Chrome version (place in your system PATH)

---

## 📝 Setup & Usage

1. Clone the repository:
   ```
   git clone https://github.com/shaheemck/login-automation.git
   cd login-automation
   ```

2. Ensure ChromeDriver is installed:
   - Download from [ChromeDriver Downloads](https://chromedriver.chromium.org/downloads)
   - Add it to your system `PATH`

3. Run tests using Maven:
   ```
   mvn clean test
   ```

   TestNG will launch Chrome, run each test, and print status messages to the console.

---

## 🧪 Automated Test Scenarios

1. Page load verification: Confirms login page is loaded.
2. Login button state with empty fields: Ensures button is disabled or proper validation is shown.
3. Password masking/unmasking: Checks if password is hidden by default and toggles visibility.
4. Error display for invalid credentials: Verifies correct UI response for fake credentials.
5. Blank field validation: Tests blank username, blank password, and both blank cases.
6. UI element presence: Checks all input fields, buttons, and password toggle are present.

*All tests are implemented without using valid login credentials as per assignment requirements.*

---

## 🤝 Contributing

Contributions, suggestions, and improvements are welcome!  
Fork, make changes, and submit a pull request.

---


## 📢 Assignment Note

This repository was developed as part of a QA internship assignment to demonstrate automation and test case design skills for the Janitri Dashboard login page.

---
