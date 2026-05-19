# SauceDemo E-Commerce Automation Framework

This is a complete, production-ready Selenium Automation Framework built using Java, TestNG, and Maven, designed to test the https://www.saucedemo.com/ E-Commerce application. It follows the Page Object Model (POM) design pattern to separate test logic from page locators, ensuring the code is modular, reusable, and easy to maintain.

## 🛠️ Technology Stack
- **Language**: Java 11
- **Automation Tool**: Selenium WebDriver 4
- **Test Framework**: TestNG
- **Build Tool**: Maven
- **Design Pattern**: Page Object Model (POM)
- **Reporting**: Extent Reports (can be configured in listeners)
- **Browser Management**: WebDriverManager

## 📂 Project Structure
- `src/main/java/.../pages`: Contains all the Page Object classes mapping UI elements and page behaviors.
- `src/main/java/.../utils`: Helper classes (Waits, Screenshots, Config Reader, Constants).
- `src/test/java/.../base`: BaseTest class containing `@BeforeMethod` and `@AfterMethod` for driver initialization and teardown.
- `src/test/java/.../tests`: Test classes containing actual TestNG test cases.
- `src/test/resources`: Contains `config.properties` for test configurations (browser, URL, etc.).
- `pom.xml`: Maven configuration file managing all project dependencies and plugins.
- `testng.xml`: TestNG suite runner file.

## 🚀 How to Run the Tests
1. Clone this repository.
2. Open the project in IntelliJ IDEA / Eclipse.
3. Reload the Maven project to download the dependencies.
4. Run tests from IDE by right-clicking on `testng.xml` and selecting **Run**.
5. Alternatively, run using Maven from terminal: `mvn clean test`.

## ✨ Features Covered
- User Login (Valid and Invalid scenarios)
- User Logout
- Product Listing Validation
- Adding products to the cart
- Removing products from the cart
- End-to-end Checkout workflow (Checkout info -> Finish -> Confirmation)
- Automatic Screenshots on Test Failure.

---

## 👨‍💻 Interview Readiness & Technical Explanations

### 1. Framework Architecture Explanation
**Q: Can you explain the architecture of your automation framework?**
A: My framework is a Hybrid framework driven by Maven and TestNG. The core pattern used is the **Page Object Model (POM)**. 
- I separated the locators and actions into distinct Page classes (`LoginPage`, `ProductsPage`).
- Test cases live in the `src/test/java` package and call the Page Object methods, containing only assertions (`LoginTest`, `CheckoutTest`).
- I have a `BaseTest` class to manage driver initialization and teardown (using `@BeforeMethod` and `@AfterMethod`).
- Data is read from a `config.properties` file using a `ConfigReader` utility class, and constants are stored in a `Constants` class.
- Reusable utilities like Explicit Waits and Screenshots are abstracted into a `utils` package.

### 2. Page Object Model (POM)
**Q: Why did you use POM?**
A: To enhance code maintainability and reusability. If a locator on the website changes, I only need to update it in one place (the Page class) rather than searching through multiple test scripts. It also keeps test scripts clean and readable.

### 3. Locators Used
**Q: What locators have you used and how did you decide which one to use?**
A: I prioritize locators in this order: `id`, `name`, `cssSelector`, `xpath`.
- E.g., for the login username, I used `By.id("user-name")` because it is fast and unique.
- When an ID was missing or dynamic, I used `By.cssSelector("[data-test='error']")` which is highly robust.
- I used `By.xpath("//button[text()='Add to cart']")` to identify buttons by their exact text when no unique ID/class was available.

### 4. Waits in Selenium
**Q: How do you handle waits in your framework?**
A: I avoid using hardcoded `Thread.sleep()`.
Instead, I use a combination of:
- **Implicit Wait**: Declared once during driver setup (`driver.manage().timeouts().implicitlyWait(...)`) to wait for elements in the DOM.
- **Explicit Wait**: Used via `WebDriverWait` inside my `WaitUtils` class (`ExpectedConditions.visibilityOfElementLocated` or `elementToBeClickable`). This is ideal for waiting on specific conditions like an element becoming clickable or a specific text appearing.

### 5. Handling Test Failures
**Q: How do you handle failed tests?**
A: I have implemented a mechanism in my `BaseTest.tearDown(ITestResult result)` method using TestNG's `ITestResult`. If a test fails (`ITestResult.FAILURE`), it automatically calls `ScreenshotUtils.takeScreenshot()` to capture the browser state at the time of failure, saving it with a timestamp for debugging.
