# Snapdeal Test Automation Framework

An independent QA engineering portfolio project by **Prajwal Gunjal**, demonstrating practical web UI automation, reusable test architecture, behavior-driven development, data-driven testing and failure analysis on the Snapdeal e-commerce website.

> Educational project, not affiliated with Snapdeal. Tests use public browsing and cart functionality only; no purchases, payment submissions or real customer credentials are required.

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.35.0-green)
![TestNG](https://img.shields.io/badge/TestNG-7.11.0-blue)
![Cucumber](https://img.shields.io/badge/Cucumber-7.22.2-green)
![Maven](https://img.shields.io/badge/Build-Maven-red)

## Technology stack

| Technology | Version / purpose |
| --- | --- |
| Java | Compiler target 17; development and execution on JDK 21 |
| Selenium WebDriver | 4.35.0 — browser automation |
| TestNG | 7.11.0 — test orchestration and assertions |
| Cucumber | 7.22.2 — Gherkin BDD and TestNG integration |
| Apache POI | 5.4.1 — Excel test data |
| Extent Reports | 5.1.2 — HTML execution reports |
| Maven / Surefire | Dependency management and test execution |
| Git / GitHub | Source control |

## Framework architecture

```mermaid
flowchart TD
    A[TestNG suites / Cucumber features] --> B[Test classes / step definitions]
    B --> C[Page Objects / Page Factory]
    B --> D[BaseTest / Cucumber Hooks]
    D --> E[DriverManager - ThreadLocal]
    E --> F[Chrome / Edge / Firefox]
    C --> F
    G[ConfigReader / config.properties] --> D
    H[Excel / DataProvider] --> B
    B --> I[TestListener / Cucumber plugins]
    I --> J[Reports and failure screenshots]
```

The framework separates test logic, locators, browser lifecycle, data and reporting. Class-level parallel execution is configured for two worker threads with independent browser sessions. Method-level parallelism is intentionally not enabled because existing page objects and waits are instance fields.

## Functional coverage

- Homepage, search field and product search
- Product listing, category navigation, dynamic scrolling and product selection
- Price range filters and ascending/descending price sorting
- Negative search inputs, including empty, whitespace and unknown keywords
- Product details, add to cart, quantity updates, subtotal validation, delivery pincode and product removal
- Login popup visibility and input checks without submitting credentials or OTP
- End-to-end shopping journey without checkout

## Framework capabilities

- Page Object Model and Page Factory
- Hard and soft assertions, TestNG groups and suite XML files
- DataProvider and Excel-driven test inputs
- Explicit waits and bounded stale-element recovery
- Cucumber Background, Scenario Outline, Examples, tags, Data Tables and Hooks
- ThreadLocal WebDriver lifecycle; Chrome, Edge and Firefox selection; headless configuration
- Class-level parallel execution and failure screenshots
- Extent HTML reports and Cucumber HTML, JSON and JUnit XML output

## Project layout

```text
src/test/java/com/prajwal/snapdeal/
  base/               Browser setup and cleanup
  pages/              Page objects
  pagefactory/        Page Factory example
  pomtests/           Functional regression tests
  datadriven/         DataProvider and Excel tests
  listeners/          TestNG reporting listener
  reports/            Extent report manager
  utils/              Configuration, driver, Excel and screenshot utilities
  hooks/              Cucumber browser lifecycle
  stepdefinitions/    Gherkin step implementations
  runners/            Cucumber TestNG runner
  tests/              Standalone Selenium practice scenarios
  testng/             TestNG learning examples
src/test/resources/
  config.properties
  features/
testdata/TestData.xlsx
pom.xml
master-testng.xml
parallel-testng.xml
```

## Getting started

Install Git, a JDK (17 or newer; JDK 21 was used during development), Maven and the browser you intend to test. Selenium Manager resolves compatible drivers where supported; initial driver/dependency downloads require internet access.

```bash
git clone https://github.com/Prajya934/snapdeal-automation-framework.git
cd snapdeal-automation-framework
mvn test-compile
```

Alternatively, import as an existing Maven project in Eclipse and use **Run Configurations > Maven Build**. Use the project as the base directory and enter the arguments after `mvn` into Goals; leave Profiles empty.

### Run a specific suite

| Purpose | Maven command |
| --- | --- |
| Homepage smoke | `mvn test -Dtest=com.prajwal.snapdeal.pomtests.HomePagePOMTest` |
| POM regression | `mvn test -Dsurefire.suiteXmlFiles=pom-testng.xml` |
| Data-driven suite | `mvn test -Dsurefire.suiteXmlFiles=datadriven-testng.xml` |
| Master TestNG regression | `mvn test -Dsurefire.suiteXmlFiles=master-testng.xml` |
| Complete BDD suite | `mvn test -Dtest=com.prajwal.snapdeal.runners.CucumberTestRunner` |
| Cart BDD only | `mvn test -Dtest=CucumberTestRunner -Dcucumber.filter.tags=@cart` |
| Class-level parallel suite | `mvn test -Dsurefire.suiteXmlFiles=parallel-testng.xml -DreportPath=reports/ParallelAutomationReport.html` |

The master regression intentionally retains failing checks for observed potential defects. Do not expect every live-site regression run to be green. Use targeted suites for specific learning or verification tasks.

### Configuration

Edit `src/test/resources/config.properties` or supply JVM property overrides.

```properties
browser=chrome
headless=false
maximizeWindow=true
explicitWait=20
browserCloseDelay=5000
```

For example:

```bash
mvn test -Dtest=HomePagePOMTest -Dbrowser=edge
mvn test -Dtest=HomePagePOMTest -Dbrowser=chrome -Dheadless=true
```

## Recorded execution results

Historical development results from December 13–14, 2026 (not a fresh CI run):

| Suite | Executions | Passed | Failed | Skipped |
| --- | ---: | ---: | ---: | ---: |
| Master TestNG regression, original run | 48 | 43 | 4 | 1 |
| Previously skipped add-to-cart check, isolated rerun | 1 | 1 | 0 | 0 |
| Complete Cucumber BDD | 12 | 12 | 0 | 0 |
| Parallel homepage and search suite | 7 | 7 | 0 | 0 |
| Data-driven suite | 14 | 14 | 0 | 0 |

The original master run also reported a setup timeout; its skipped test passed on rerun. Counts across suites overlap and should not be added together as unique test cases. The combined BDD suite completed in 165.7 seconds of test execution; the parallel suite completed in 56.28 seconds. No sequential benchmark was performed.

### Potential defects / observations

| ID | Observation | Status |
| --- | --- | --- |
| BUG-001 | Visible product prices did not consistently follow ascending sort order | Needs requirement and sponsored-item validation |
| BUG-002 | Visible product prices did not consistently follow descending sort order | Needs requirement and sponsored-item validation |
| BUG-003 | An unknown search keyword returned products instead of the expected no-results state | Needs expected fallback behavior confirmation |
| BUG-004 | Whitespace-only search changed the URL query parameters | Needs expected behavior confirmation; URL change alone is not proof of a defect |

These are observed test failures, not confirmed product defects. The tests retain their assertions. A separate cart automation synchronization failure (stale pincode element after quantity update) was addressed using explicit waits and bounded element re-location, then verified by an isolated rerun and the full BDD suite.

## Reports and evidence

Reports are generated locally and excluded from Git to keep the repository clean.

- `reports/SnapdealAutomationReport.html` — default Extent report for listener-enabled suites
- `reports/ParallelAutomationReport.html` — parallel suite with the report path override above
- `reports/CucumberReport.html`, `.json`, `.xml` — Cucumber outputs
- `screenshots/` — failure screenshots
- `target/surefire-reports/` — Maven TestNG/Surefire output

Repeated runs can overwrite reports with the same filename. Archive evidence separately when needed.

## Limitations and next steps

The website is live and its content, stock, layout and response times can change independently of this project. Run responsibly with low concurrency; this is not a load testing framework. Cross-browser and headless smoke runs were recorded during development, though browser/mode identity is not independently verified in every shared log excerpt. The parallel suite passed, but thread IDs and overlap remain to be checked. CI/CD, Docker and Selenium Grid are planned extensions, not implemented capabilities claimed by this README.

## Author

**Prajwal Gunjal** — QA automation portfolio project.

[GitHub profile](https://github.com/Prajya934) · [Portfolio](https://prajya934.github.io/prajwal-gunjal-portfolio/)
