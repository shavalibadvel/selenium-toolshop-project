# Selenium Toolshop Automation

UI tests for https://practicesoftwaretesting.com using Java, Selenium, TestNG, Maven and the Page Object Model.


## Run
- All tests: **Maven > selenium-toolshop > Lifecycle**, run `clean`, then `test`
- One class or method: click the green arrow beside it
- With settings: **Maven > Execute Maven Goal**, for example `mvn test -Dheadless=true`

Other settings: `-DbaseUrl=...`, `-Demail=...`, `-Dpassword=...`

## Reports
Run through Maven to get these:
- `target/surefire-reports/emailable-report.html`: summary of the run
- `target/surefire-reports/index.html`: detailed TestNG report
- `target/screenshots/`: screenshots of failed tests, also linked in the report

Right-click a report > **Open In > Browser**.

To see a failure screenshot on purpose:

    mvn test -Dtest=LoginTest#validUserCanLogInAndOut -Demail=nobody@example.com


## Structure
    pom.xml                          Libraries and test runner
    testng.xml                       Test suite
    src/main/java/com/toolshop/      Reusable framework
      framework/   Config, DriverFactory
      pages/       Page objects; BasePage holds the waits
    src/test/java/com/toolshop/      Tests
      base/        BaseTest, ScreenshotListener
      tests/       Test classes
    .github/workflows/tests.yml      Runs the tests on GitHub and uploads the report


1. `framework`: Config, DriverFactory
2. `pages`: BasePage, NavBar, LoginPage, ContactPage, HomePage, ProductPage, CartPage
3. `base` (under test): BaseTest, ScreenshotListener
4. `tests`: LoginTest, NavigationTest, ContactFormTest, SearchTest, CartCrudTest

