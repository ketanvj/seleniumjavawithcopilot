# Copilot Instructions for seleniumjavawithcopilot

This file provides custom instructions and best practices for developers and AI coding assistants (such as GitHub Copilot) working on the seleniumjavawithcopilot project. Adhering to these guidelines will help ensure code quality, maintainability, and consistency across the test automation framework.

---

## 1. Project Structure
- Follow Maven standard directory layout.
- Place production code in `src/main/java` and test code in `src/test/java`.
- Organize Java packages by feature or module.
- Store static resources in `src/main/resources` and test resources in `src/test/resources`.
- Page class files are in com.nchethyself.automation.Pages package
- test class files are in com.nchethyself.automation.tests package
- All the utilies class files are in com.nchethyself.automation.utils package

## 2. Coding Standards
- Use meaningful class, method, and variable names.
- Follow Java naming conventions and code style.
- Keep methods short and focused on a single responsibility.
- Use the Page Object Model (POM) for UI test automation.
- Indent with four spaces only. 
- Variables and method names will be camelCase. 

## 3. Test Design
- Write independent, atomic, and idempotent tests.
- Use TestNG annotations (`@Test`, `@BeforeMethod`, `@AfterMethod`, etc.) for setup and teardown.
- Parameterize tests using TestNG `@DataProvider` for data-driven testing.
- Avoid hard-coded values; use configuration files or environment variables.
- Use groups attribute of @Test to group all the test cases in "Regression" if not mentioned explcitly. 

## 4. Selenium Best Practices
- Use explicit waits (`WebDriverWait`) instead of implicit waits or `Thread.sleep`.
- Prefer CSS selectors over XPath when possible for element location.
- Manage WebDriver lifecycle properly; reuse instances where appropriate.
- Handle browser setup and teardown in TestNG configuration methods.

## 5. Reporting & Logging
- Integrate reporting tools (e.g., Allure, ExtentReports) for detailed test reports.
- Use logging frameworks (e.g., Log4j, SLF4J) for debugging and traceability.

## 6. Exception Handling
- Catch and handle exceptions gracefully; fail tests with meaningful messages.
- Use assertions to validate expected outcomes.

## 7. Reusability & Maintainability
- Create utility classes for common actions (e.g., waits, element interactions).
- Use constants or enums for static values (URLs, credentials, etc.).
- Refactor duplicate code into reusable methods.

## 8. Continuous Integration
- Integrate with CI tools (e.g., Jenkins, GitHub Actions) for automated test execution.
- Store test results and artifacts for analysis.

## 9. Version Control
- Use Git for source control; commit frequently with meaningful messages.
- Exclude build artifacts and sensitive data using `.gitignore`.

## 10. Documentation
- Document test cases, framework structure, and setup instructions.
- Maintain a README with project overview and usage guidelines.

---

_These instructions are intended for both human contributors and AI coding assistants. Please review and follow them when developing or reviewing code in this project._
