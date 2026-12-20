# CSE482 — Automated Software Testing Project

## Part A — Behaviour-Driven Development (Cucumber + JUnit 5 + Maven)

### Prerequisites
- **Java 17+** (JDK 23 is used here)
- **Maven 3.9+**

### Setup & Run Commands
Download dependencies (if not already cached) and run the full test suite:
```powershell
mvn test
```

### Tag Filter Commands (PowerShell)
Run each tag group individually:
```powershell
mvn test '-Dcucumber.filter.tags=@smoke'
mvn test '-Dcucumber.filter.tags=@regression'
mvn test '-Dcucumber.filter.tags=@negative'
```

Exclude a tag group:
```powershell
mvn test '-Dcucumber.filter.tags=not @negative'
```

Combine tag groups:
```powershell
mvn test '-Dcucumber.filter.tags=@smoke or @regression'
```

### Reports
Running `mvn test` generates Cucumber reports via `cucumber.plugin` in `src/test/resources/junit-platform.properties`:
- **HTML Report:** `reports/cucumber-report.html`
- **JSON Report:** `reports/cucumber-report.json`

---

## Part B — End-to-End (E2E) Testing (Cypress)

### Website Under Test
[SauceDemo](https://www.saucedemo.com) (`baseUrl` configured in `cypress.config.js`).

### Prerequisites
- **Node.js** and **npm**

### Setup
Install Cypress dependencies:
```powershell
npm install
```

### Structure & Coverage
- **Task 1 (`cypress/e2e/task1/`):**
  - `login.cy.js` — valid login, invalid password error, and empty-fields validation.
  - `navigation.cy.js` — cart navigation and multi-page sequential navigation.
  - `form.cy.js` — end-to-end checkout form submission and order confirmation.
- **Task 2 (`cypress/e2e/task2/` & `cypress/support/commands.js`):**
  - `assertions-aliases.cy.js` — `beforeEach()` hook, `be.visible`, `have.text`, `have.attr` on distinct elements, `not.exist` negative assertion, element alias (`@usernameInput`), and custom `cy.login()` command.

### Run Commands
Open the Cypress interactive Test Runner:
```powershell
npm run cy:open
```

Run all Cypress tests headlessly:
```powershell
npm run cy:run
```

Run Task 1 or Task 2 specs individually:
```powershell
npx cypress run --spec "cypress/e2e/task1/**/*.cy.js"
npx cypress run --spec "cypress/e2e/task2/**/*.cy.js"
```

### Reflection (Part B — Task 2)
One challenge I encountered was keeping login steps DRY across multiple test files without coupling tests to fragile CSS selectors. Initially, repeating the username, password, and submit clicks in every spec made the tests verbose and harder to maintain. I solved this by creating a reusable `cy.login(username, password)` custom command in `cypress/support/commands.js` and pairing it with stable `[data-test="..."]` attribute selectors. Using a `beforeEach()` hook to visit the base URL before each test also kept each `it()` block focused strictly on the behaviour being verified.

---

## Part C — Penetration Testing (DVWA SQL Injection)
Documentation, queries, hash dump, and answers are recorded in [part-c-dvwa/README.md](part-c-dvwa/README.md).
