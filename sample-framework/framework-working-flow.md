# Playwright Test Automation Framework
## Complete Execution Flow When Running `pom.xml`

## 1. Command Used

Run the Maven test lifecycle with:

```powershell
mvn test -f "c:\teaching\java-playwright-course\sample-framework\pom.xml"
```

The `test` phase compiles the project and executes the automated tests configured in the Maven Surefire plugin.

## 2. Maven Reads `pom.xml`

The `pom.xml` defines the project and its test dependencies:

- Java source and target version: 17
- Playwright version: 1.48.0
- TestNG version: 7.10.2
- Jackson Databind for reading JSON test data
- SLF4J and Logback for logging
- Maven Surefire Plugin version: 3.2.5

The Surefire configuration points TestNG to:

```text
src/test/resources/testng.xml
```

## 3. Compilation

Maven first compiles:

```text
src/main/java
src/test/java
```

Compiled classes are placed under:

```text
target/classes
target/test-classes
```

Test resources are also copied into `target/test-classes`.

## 4. TestNG Loads the Suite

The file `src/test/resources/testng.xml` controls test execution.

It performs three important actions:

1. Registers `listeners.TestListener`.
2. Includes the `smoke` and `regression` groups.
3. Scans the `tests.*` package for test classes.

The discovered test class is:

```text
src/test/java/tests/LoginTest.java
```

## 5. Test Methods and Total Invocations

`LoginTest` contains two test methods.

### `loginPageLoads`

This test has the `smoke` group and runs once.

### `loginScenarios`

This test belongs to both `smoke` and `regression` groups and uses the `loginUsers` data provider.

The data provider reads:

```text
src/test/resources/testdata/users.json
```

The JSON contains three users:

| Username | Expected Result |
|---|---|
| `standard_user` | Successful login |
| `locked_out_user` | Login failure with locked-out message |
| `problem_user` | Successful login |

Therefore, the normal execution contains:

```text
1 loginPageLoads invocation
3 loginScenarios invocations
--------------------------------
4 total test invocations
```

## 6. Listener Starts Each Test

Before each test starts, `TestListener.onTestStart()` logs the test class and method name.

Example log meaning:

```text
Starting: tests.LoginTest.loginPageLoads
```

## 7. `@BeforeMethod` Creates the Browser Session

Before every test invocation, TestNG calls `BaseTest.setUp()`.

The setup method calls `initialize()` and creates the following objects:

1. Playwright instance
2. Browser
3. Browser context
4. Page

The objects are stored in `ThreadLocal` variables so that each test thread can have its own isolated browser resources.

## 8. Configuration Is Loaded

`ConfigReader` determines the environment using this priority:

1. Java system property `env`
2. Environment variable `TEST_ENV`
3. Default value `qa`

With the default settings, it loads:

```text
src/test/resources/qa.properties
```

The current QA configuration is:

| Setting | Value |
|---|---|
| Environment | `qa` |
| Base URL | `https://www.saucedemo.com` |
| Browser | `chromium` |
| Headless | `false` |
| Slow motion | `0` milliseconds |
| Timeout | `30000` milliseconds |
| Assertion timeout | `10000` milliseconds |

Because `headless=false`, the Chromium browser window is visible during execution.

The browser can be overridden from the command line. For example:

```powershell
mvn test -Dbrowser=firefox
```

Supported browser names are `chromium`, `firefox`, and `webkit`.

## 9. Browser and Page Creation

`BrowserFactory.launch()` launches the configured browser.

`BaseTest.initialize()` then creates a browser context with:

```text
Viewport width: 1280
Viewport height: 720
```

Finally, it creates a new Playwright page.

Each test invocation starts with a fresh page and browser context.

## 10. Page Object Flow

The tests use page objects instead of placing locator and browser actions directly in the test class.

The main page objects are:

```text
BasePage
LoginPage
InventoryPage
```

`LoginPage` contains locators and actions for:

- Username input
- Password input
- Login button
- Login error message

`InventoryPage` contains locators and actions for:

- Products page title
- Inventory items

## 11. `loginPageLoads` Execution

The test performs the following actions:

1. Gets the current Playwright page from `BaseTest.getPage()`.
2. Creates a `LoginPage` object.
3. Navigates to `https://www.saucedemo.com`.
4. Verifies that the page title is `Swag Labs`.
5. Verifies that the `Login` button is visible.

If all assertions pass, TestNG marks the test as passed.

## 12. Successful `loginScenarios` Execution

For users with `expected=true`, the test performs these steps:

1. Opens the SauceDemo login page.
2. Fills the username.
3. Fills the password.
4. Clicks the Login button.
5. Waits for:

```text
https://www.saucedemo.com/inventory.html
```

6. Verifies the URL.
7. Reads the inventory page title.
8. Verifies that the title is `Products`.

This path applies to:

```text
standard_user
problem_user
```

## 13. Expected Failed-Login Scenario

For the locked-out user, the test performs these steps:

1. Opens the SauceDemo login page.
2. Fills the username and password.
3. Clicks the Login button.
4. Reads the error message.
5. Verifies that the error contains `locked out`.

This is an expected negative test. The login itself fails, but the test passes because the failure is the expected behavior.

## 14. Test Failure Handling

If a test fails, `TestListener.onTestFailure()`:

1. Logs the failure.
2. Gets the current page.
3. Captures a screenshot.
4. Saves the screenshot under:

```text
screenshots/
```

The screenshot filename includes the test name and a timestamp, for example:

```text
screenshots/loginPageLoads_1720000000000.png
```

## 15. Retry Behavior

The `loginScenarios` test uses `RetryAnalyzer`.

If a data-driven login scenario fails unexpectedly, TestNG retries it up to two additional times:

```text
Initial attempt + 2 retries = maximum 3 attempts
```

The `loginPageLoads` test does not specify the retry analyzer.

## 16. `@AfterMethod` Teardown

After every test invocation, TestNG calls `BaseTest.tearDown()`.

The teardown closes resources in this order:

1. Browser context
2. Browser
3. Playwright instance

Then it removes all `ThreadLocal` values.

This prevents browser resources from leaking between test invocations.

## 17. Test Reports

Maven Surefire and TestNG generate reports under:

```text
target/surefire-reports/
```

Important report files include:

```text
TestSuite.txt
emailable-report.html
testng-results.xml
TestSuite.xml
```

The reports contain test results, execution status, failures, skipped tests, and timing information.

## 18. Complete Runtime Sequence

The complete sequence is:

```text
1. Maven reads pom.xml.
2. Maven compiles main and test Java files.
3. Surefire loads testng.xml.
4. TestNG registers TestListener.
5. TestNG discovers tests.LoginTest.
6. TestNG expands loginScenarios using users.json.
7. TestNG starts one test invocation.
8. TestListener logs test start.
9. BaseTest @BeforeMethod creates Playwright, browser, context, and page.
10. The test executes page-object actions.
11. Assertions determine pass or failure.
12. Failed tests receive a screenshot and may be retried.
13. BaseTest @AfterMethod closes browser resources.
14. TestNG repeats the process for the remaining invocations.
15. Surefire writes the final reports.
16. Maven exits with code 0 when all tests pass.
```

## 19. Execution Diagram

```mermaid
flowchart TD
    A[Run mvn test] --> B[Read pom.xml]
    B --> C[Compile Java sources]
    C --> D[Surefire loads testng.xml]
    D --> E[Discover tests.LoginTest]
    E --> F[Read users.json]
    F --> G[Create 4 test invocations]
    G --> H[Listener onTestStart]
    H --> I[BaseTest @BeforeMethod]
    I --> J[Create Playwright]
    J --> K[Launch Chromium]
    K --> L[Create context and page]
    L --> M[Run LoginPage or InventoryPage actions]
    M --> N{Assertions pass?}
    N -->|Yes| O[Listener logs success]
    N -->|No| P[Capture screenshot]
    P --> Q{Retry available?}
    Q -->|Yes| H
    Q -->|No| R[Mark test failed]
    O --> S[BaseTest @AfterMethod]
    R --> S
    S --> T[Close context, browser, Playwright]
    T --> U[Generate Surefire reports]
```

## 20. Final Result

When all four normal invocations pass:

```text
Maven exits with code 0
```

When one or more tests still fail after retries:

```text
Maven exits with a non-zero code
```

Failure screenshots are stored in `screenshots/`, and detailed execution reports are stored in `target/surefire-reports/`.
