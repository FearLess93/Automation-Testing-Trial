# Selenium Test Automation Framework (Java)

## 📌 Project Overview
This project is a **Selenium WebDriver automation framework developed using Java and TestNG**.  
It follows the **Page Object Model (POM)** design pattern and demonstrates **different Selenium synchronization techniques**.

The framework automates the **login functionality** of a demo e-commerce website while applying industry-standard automation best practices.

---

## 🛠 Tech Stack
- Java
- Selenium WebDriver
- TestNG
- WebDriverManager
- Maven
- Page Object Model (POM)

---

## 📁 Project Structure
The project follows a layered structure to ensure maintainability and reusability.

Automation/
├── base/
│ └── BaseTest.java
│ └── Initializes WebDriver
│ └── Handles browser setup and teardown
│
├── pages/
│ └── LoginPage.java
│ └── Page Object for login page
│ └── Contains locators and page actions
│
├── tests/
│ └── EshopLoginTest.java
│ └── TestNG test cases for login scenarios
│
├── utils/
│ └── WebUtils.java
│ └── Reusable helper methods
│ └── Fluent Wait implementation
│
├── listeners/
│ └── TestListener.java
│ └── TestNG listener for test execution events
│
└── README.md
---

## ⏱ Synchronization Techniques
This project implements **four Selenium synchronization mechanisms**:

### 1️⃣ Static Wait (Thread.sleep)
- Pauses execution for a fixed duration
- Used for demonstration purposes only

**Implementation Location:**
- `LoginPage.login()`

---

### 2️⃣ Implicit Wait
- Applies a global wait to all `findElement()` calls
- Helps handle minor delays in element loading

**Implementation Location:**
- `BaseTest.setUp()`

---

### 3️⃣ Explicit Wait (WebDriverWait)
- Waits for specific conditions (visibility, clickability, presence)
- Recommended approach for most real-world scenarios

**Implementation Locations:**
- `LoginPage.open()`
- `LoginPage.hasErrors()`

---

### 4️⃣ Fluent Wait (Bonus)
- Advanced wait with custom polling intervals
- Ignores specified exceptions
- Useful for unstable or dynamic elements

**Implementation Location:**
- `WebUtils.fluentWaitForElement()`

---

## 🧪 Test Scenarios
The following test cases are automated using TestNG:

### ✅ Valid Login Test
- User enters valid email and password
- Login is successful
- User is redirected to the home/dashboard page

---

### ❌ Invalid Login Test
- User enters incorrect email or password
- Login fails
- Appropriate error message is displayed

---

### ⚠️ Empty Credentials Validation
- User attempts login without entering credentials
- Required field validation messages are displayed

---

### 🔍 Error Message Verification
- Error messages are captured and verified
- Ensures correct validation feedback is shown to the user

---

## ▶️ How to Run the Tests
1. Clone the repository
2. Open the project in **IntelliJ IDEA** or **Eclipse**
3. Allow **Maven** to download all dependencies
4. Run the tests using:
   - TestNG runner
   - Right-click `EshopLoginTest.java` → **Run**

---

## ✅ Best Practices Followed
- Page Object Model (POM)
- Centralized WebDriver management
- Proper synchronization handling
- Reusable utility methods
- Clean test separation
- Maintainable and readable code

---

## ⚠️ Notes
- `Thread.sleep()` is used **only for educational purposes**
- Explicit and Fluent waits are recommended for real-world automation

---

## 👤 Author
**Hussain Darwish**

---

## 📜 License
This project is intended for **educational and learning purposes only**.
