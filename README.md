# Selenium Toolshop Automation

UI tests for https://practicesoftwaretesting.com using Java, Selenium, TestNG, Maven and the Page Object Model.

## Requirements
IntelliJ IDEA, JDK 17 or newer, Google Chrome and an internet connection.
IntelliJ includes Maven, and Selenium downloads the Chrome driver itself.

## Set up in IntelliJ IDEA
1. **File > New > Project > Java**
   - Name: `selenium-toolshop`
   - Build system: **Maven**
   - JDK: 17 or newer
   - Untick **Add sample code**
   - Advanced Settings: GroupId `com.toolshop`, ArtifactId `selenium-toolshop`
2. Copy `pom.xml`, `testng.xml`, `README.md`, `.gitignore`, `.github` and `src` from the unzipped
   download into the new project folder. Replace files when asked.
3. In the **Maven** tool window click the sync/reload button and wait for the libraries to download.

Shortcut: **File > Open**, pick the unzipped folder and trust the project.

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

## Push to GitHub
**Git > GitHub > Share Project on GitHub** (or **VCS > Share Project on GitHub** if Git is not
enabled yet). IntelliJ creates the repository for you.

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

## Order to create the files by hand
Right-click `src/main/java` or `src/test/java` > **New > Java Class** and type the full name,
for example `com.toolshop.framework.Config`.

1. `framework`: Config, DriverFactory
2. `pages`: BasePage, NavBar, LoginPage, ContactPage, HomePage, ProductPage, CartPage
3. `base` (under test): BaseTest, ScreenshotListener
4. `tests`: LoginTest, NavigationTest, ContactFormTest, SearchTest, CartCrudTest

## What is covered
| Task | Where |
|---|---|
| Login and logout | LoginTest |
| Navigation | NavigationTest |
| Form submission | ContactFormTest |
| CRUD (cart: add, view, change quantity, remove) | CartCrudTest |
| Element validation | LoginTest, ContactFormTest, SearchTest |
| Dynamic elements | HomePage, BasePage |
| Explicit waits | BasePage |
| Page Object Model | pages/ |
| Execution reports | TestNG reports |
| Screenshots on failure | ScreenshotListener |

## Note
The demo accounts are public and shared. If the login test reports a locked account, use
`-Demail=customer2@practicesoftwaretesting.com`.
