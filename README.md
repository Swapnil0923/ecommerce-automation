# 🛒 E-Commerce Web Application – Automation Testing

> **Selenium WebDriver + Java + TestNG + Page Object Model (POM)**  
> Automated by **Swapnil Kamble** | QA Engineer

---

## 📌 Project Overview

This project contains an end-to-end automation test suite for an E-Commerce web application.
It covers Login, Product Search, Add to Cart, and Checkout flows using industry-standard tools and frameworks.

---

## 🛠️ Tech Stack

| Tool / Technology | Purpose |
|---|---|
| Java 11 | Programming language |
| Selenium WebDriver 4.x | Browser automation |
| TestNG | Test framework & assertions |
| Maven | Build and dependency management |
| Page Object Model (POM) | Design pattern for maintainability |
| WebDriverManager | Auto Chrome driver setup |
| JIRA | Defect tracking |
| Git + GitHub | Version control |

---

## 📁 Project Structure

```
ecommerce-automation/
├── src/
│   ├── main/java/
│   │   ├── pages/
│   │   │   ├── LoginPage.java       # Login page elements & actions
│   │   │   ├── ProductPage.java     # Product search & add-to-cart
│   │   │   └── CartPage.java        # Cart view, remove, checkout
│   │   └── utils/
│   │       ├── BaseTest.java        # WebDriver setup & teardown
│   │       └── ConfigReader.java    # Reads config.properties
│   └── test/
│       ├── java/tests/
│       │   ├── LoginTest.java       # 5 login test cases
│       │   ├── ProductTest.java     # 4 product test cases
│       │   └── CartTest.java        # 4 cart test cases
│       └── resources/
│           ├── testng.xml           # TestNG suite configuration
│           └── config.properties    # URL, credentials, settings
├── pom.xml
└── README.md
```

---

## ✅ Test Cases Covered

### 🔐 Login Module (5 TCs)
- TC_LOGIN_001 – Valid login with correct credentials
- TC_LOGIN_002 – Invalid password shows error message
- TC_LOGIN_003 – Empty email shows error message
- TC_LOGIN_004 – Empty password shows error message
- TC_LOGIN_005 – Invalid email format shows error

### 🔍 Product Module (4 TCs)
- TC_PRODUCT_001 – Search valid product shows results
- TC_PRODUCT_002 – Search invalid product shows no results
- TC_PRODUCT_003 – Add product to cart updates cart count
- TC_PRODUCT_004 – Case-insensitive product search

### 🛒 Cart Module (4 TCs)
- TC_CART_001 – Added product appears in cart
- TC_CART_002 – Remove item empties cart
- TC_CART_003 – Proceed to Checkout navigates correctly
- TC_CART_004 – Cart total is displayed

---

## ⚙️ How to Run

### Prerequisites
- Java 11+
- Maven 3.6+
- Google Chrome browser

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/swapnilkamble/ecommerce-automation.git
cd ecommerce-automation
```

**2. Update config.properties**
```properties
base.url=https://your-actual-ecommerce-site.com
valid.email=yourtestemail@example.com
valid.password=YourPassword@123
```

**3. Run all tests**
```bash
mvn test
```

**4. Run specific test class**
```bash
mvn test -Dtest=LoginTest
```

---

## 📊 Test Report

After running, TestNG generates a report at:
```
test-output/index.html
```
Open this file in any browser to view detailed pass/fail results.

---

## 👤 Author

**Swapnil Kamble**  
QA Engineer | Solapur, Maharashtra  
🎓 Udemy Certified – Selenium WebDriver & Java (June 2026)
