# VWO Login Page - Selenium Java Test Automation

## Overview
This project contains automated test scripts for testing the VWO (Visual Website Optimizer) login page using Selenium WebDriver with Java.

**Application Under Test:** https://app.vwo.com/#/login

## Prerequisites

### Required Software
- **Java JDK**: Version 11 or higher
- **Maven**: Version 3.6 or higher
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code
- **Browser**: Chrome/Firefox (latest version)
- **WebDriver**: ChromeDriver/GeckoDriver (managed via WebDriverManager)

### Required Dependencies
Add the following dependencies to your `pom.xml`:

```xml
<dependencies>
    <!-- Selenium Java -->
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.16.1</version>
    </dependency>
    
    <!-- WebDriverManager -->
    <dependency>
        <groupId>io.github.bonigarcia</groupId>
        <artifactId>webdrivermanager</artifactId>
        <version>5.6.2</version>
    </dependency>
    
    <!-- TestNG -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.8.0</version>
        <scope>test</scope>
    </dependency>
    
    <!-- JUnit (Alternative) -->
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter</artifactId>
        <version>5.10.1</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

## Project Structure

```
vwo-login-automation/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── pages/
│   │       │   └── LoginPage.java
│   │       ├── utils/
│   │       │   ├── DriverManager.java
│   │       │   └── ConfigReader.java
│   │       └── constants/
│   │           └── TestData.java
│   │
│   └── test/
│       └── java/
│           └── tests/
│               ├── LoginTest.java
│               └── BaseTest.java
│
├── src/test/resources/
│   ├── config.properties
│   └── testng.xml
│
├── pom.xml
└── README.md
```

## Key Test Scenarios

### 1. Valid Login Test
- Navigate to VWO login page
- Enter valid credentials
- Click login button
- Verify successful login

### 2. Invalid Login Tests
- Test with invalid email
- Test with invalid password
- Test with empty credentials
- Test with invalid email format

### 3. UI Element Verification
- Verify email field is present
- Verify password field is present
- Verify login button is enabled
- Verify "Remember Me" checkbox
- Verify "Forgot Password" link
- Verify "Sign up" link

### 4. Validation Messages
- Verify error message for invalid credentials
- Verify validation for empty fields
- Verify email format validation

## Sample Page Object Model (POM)

### LoginPage.java
```java
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {
    
    WebDriver driver;
    WebDriverWait wait;
    
    // Locators
    @FindBy(id = "login-username")
    private WebElement emailField;
    
    @FindBy(id = "login-password")
    private WebElement passwordField;
    
    @FindBy(id = "js-login-btn")
    private WebElement loginButton;
    
    @FindBy(css = ".notification-box-description")
    private WebElement errorMessage;
    
    @FindBy(linkText = "Forgot Password?")
    private WebElement forgotPasswordLink;
    
    @FindBy(linkText = "Don't have an account? Start a free trial")
    private WebElement signUpLink;
    
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    // Actions
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailField));
        emailField.clear();
        emailField.sendKeys(email);
    }
    
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    public void clickLoginButton() {
        loginButton.click();
    }
    
    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(errorMessage));
        return errorMessage.getText();
    }
    
    public boolean isLoginButtonDisplayed() {
        return loginButton.isDisplayed();
    }
    
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }
}
```

### Sample Test Class
```java
package tests;

import org.testng.annotations.*;
import org.testng.Assert;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    
    LoginPage loginPage;
    
    @BeforeMethod
    public void setUp() {
        driver.get("https://app.vwo.com/#/login");
        loginPage = new LoginPage(driver);
    }
    
    @Test(priority = 1)
    public void testValidLogin() {
        loginPage.login("valid@email.com", "ValidPassword123");
        // Add assertion for successful login
    }
    
    @Test(priority = 2)
    public void testInvalidLogin() {
        loginPage.login("invalid@email.com", "WrongPassword");
        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("Your email, password, IP address or location did not match"));
    }
    
    @Test(priority = 3)
    public void testEmptyCredentials() {
        loginPage.clickLoginButton();
        // Verify validation messages
    }
}
```

## Running the Tests

### Using Maven
```bash
# Run all tests
mvn clean test

# Run specific test class
mvn test -Dtest=LoginTest

# Run with TestNG XML
mvn test -DsuiteXmlFile=testng.xml
```

### Using TestNG XML
Create `testng.xml`:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="VWO Login Test Suite">
    <test name="Login Tests">
        <classes>
            <class name="tests.LoginTest"/>
        </classes>
    </test>
</suite>
```

## Configuration

### config.properties
```properties
browser=chrome
url=https://app.vwo.com/#/login
implicit.wait=10
explicit.wait=15
headless=false
```

## Best Practices Implemented

1. **Page Object Model (POM)**: Separation of test logic and page elements
2. **WebDriverManager**: Automatic driver management
3. **Explicit Waits**: Using WebDriverWait for synchronization
4. **Reusable Methods**: Common actions in utility classes
5. **Data-Driven Testing**: External test data management
6. **Proper Exception Handling**: Try-catch blocks where needed
7. **Logging**: Log4j for test execution logs
8. **Screenshots**: Capture on test failure

## Common Issues & Solutions

### Issue 1: Element Not Found
**Solution**: Use proper waits (Explicit/Fluent waits)

### Issue 2: StaleElementReferenceException
**Solution**: Re-locate element after page refresh

### Issue 3: TimeoutException
**Solution**: Increase wait time or check element locator

## Reporting

### Generate Extent Reports
Add dependency:
```xml
<dependency>
    <groupId>com.aventstack</groupId>
    <artifactId>extentreports</artifactId>
    <version>5.1.1</version>
</dependency>
```

## Contributors
- Your Name
- Team Members

## License
This project is licensed under the MIT License.

## Contact
For questions or issues, please contact: your.email@example.com

---
**Last Updated:** February 2026
