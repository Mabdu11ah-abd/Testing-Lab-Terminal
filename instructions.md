# CSE482 — Automated Software Testing Project (Fall/Spring 2026)

- **Institution:** COMSATS University Islamabad, Lahore Campus — Department of Computer Sciences
- **Course:** CSE482 — Automated Software Testing (3 Credit Hours, Lab)
- **Instructor:** Ms. Yella Mehroze
- **Program / Batch / Section:** BSE | 8th Semester | SP23-BSE (Sections A, B)
- **Total Marks:** 50
- **CLO 5:** Create test plan document for a medium size software system in a team environment *(Bloom's Taxonomy: Create)*

---

## Table of Contents

- [Part A — Behaviour-Driven Development (BDD) with Cucumber](#part-a--behaviour-driven-development-bdd-with-cucumber)
- [Part B — End-to-End (E2E) Testing with Cypress](#part-b--end-to-end-e2e-testing-with-cypress)
- [Part C — Penetration Testing with DVWA (SQL Injection)](#part-c--penetration-testing-with-dvwa-sql-injection)

---

## Part A — Behaviour-Driven Development (BDD) with Cucumber

### General Rules & Tech Stack
- [ ] Complete all tasks independently in a single GitHub repository (no code sharing or external help).
- [ ] Use **Java 17+**, **Maven**, **Cucumber 7**, and **JUnit 5**.
- [ ] Complete **Task 1** before **Task 2** (Task 2 builds on Task 1).

### System Under Test: `shop.Cart` (`src/main/java/shop/Cart.java`)
No Spring, database, or browser is required. Implement the following business rules:
- **Catalogue:**
  - Pen: `$2`
  - Notebook: `$5`
  - Backpack: `$40`
  - Headphones: `$60`
  - Maximum **10** of any one item in the cart.
- **Adding items:**
  - Quantity must be at least `1` (error: `"Quantity must be at least 1"`).
  - Adding an item already in the cart increases its quantity.
  - Exceeding 10 of any one item gives an error.
- **Discount codes:**
  - `SAVE10`: 10% off any subtotal.
  - `SAVE20`: 20% off when the subtotal is `$100` or more.
  - Any other code gives the error `"Invalid code"`.
- **Shipping:**
  - `$5`, or **free** when the discounted subtotal is `$50` or more.

### Task 1: Gherkin and Cucumber Basics
- **1A. Setup**
  - [ ] Create a Maven project with `cucumber-java`, `cucumber-junit-platform-engine`, `junit-platform-suite`, and `junit-jupiter`.
  - [ ] Add a JUnit 5 runner class annotated with `@Suite`, `@IncludeEngines("cucumber")`, and `@SelectClasspathResource("features")`.
  - [ ] Confirm `mvn test` runs.
  - [ ] Document setup and run commands in the README.
- **1B. Feature File**
  - [ ] Create `src/test/resources/features/cart.feature` with a `Feature` description.
  - [ ] Write at least **6 scenarios** using `Given`, `When`, `Then`, `And`, and `But` correctly in business language (one behaviour per scenario):
    1. Add one item
    2. Add the same item twice
    3. Remove an item
    4. Empty cart total is `$0`
    5. Subtotal of mixed items
    6. Shipping charged or free
- **1C. Step Definitions**
  - [ ] Run `mvn test` before writing step/implementation code and **screenshot** the undefined-step snippets Cucumber prints.
  - [ ] Implement all steps in a class under `src/test/java` using `@Given`, `@When`, and `@Then`.
  - [ ] Use Cucumber Expressions (`{string}`, `{int}`, `{double}`), store state in fields of the step class, and reuse at least **8 steps** across scenarios.
- **1D. Implementation**
  - [ ] Implement `Cart.java` until all scenarios pass.
  - [ ] Keep all business logic out of the step definition classes.
- **1E. Negative Scenarios**
  - [ ] Write **3 negative scenarios** where an action is refused or an item is absent:
    1. Quantity `0`
    2. Adding an 11th unit of an item
    3. An item that must not appear in the cart after removal

### Task 2: Intermediate Cucumber
- **2A. Background and Scenario Outline**
  - [ ] Add a `Background` that creates an empty cart.
  - [ ] Write one `Scenario Outline` with an `Examples` table of at least **6 rows** covering discount codes (`SAVE10`, `SAVE20` at `$99` and `$100`, invalid code) and the `$50` shipping boundary.
- **2B. Data Table**
  - [ ] Add a step (e.g., `"the customer adds these items"`) accepting an `io.cucumber.datatable.DataTable` with `item` and `quantity` columns, parsed via `asMaps()`.
- **2C. Custom Parameter Type**
  - [ ] Define a custom `@ParameterType` (e.g., money like `"$12.50"` or a discount code) and use it in at least **2 steps**.
- **2D. Hooks**
  - [ ] Use `@Before` to create a fresh cart and `@After` to clean up.
  - [ ] Add `@AfterStep` that prints or attaches a message using the `Scenario` object when a scenario fails.
- **2E. Tags and Configuration**
  - [ ] Tag scenarios with `@smoke`, `@regression`, and `@negative`.
  - [ ] Document Maven commands to run each tag group and exclude one using `-Dcucumber.filter.tags` (e.g., `"not @negative"`).
  - [ ] Configure default tag/plugin settings in `junit-platform.properties`.
- **2F. Reporting**
  - [ ] Configure `cucumber.plugin` to generate both an **HTML report** and a **JSON report**.
  - [ ] Include the generated HTML report output in the repository.
- **2G. Shared State and Expected Errors**
  - [ ] Add `cucumber-picocontainer` to inject a shared `World` class (holding the `Cart` and any caught `Exception`) into step classes.
  - [ ] Make `Cart` throw clear exceptions for invalid actions, catch them in the `When` step, and assert the exact error message in a `Then` step (covering all **3 error rules**).
- **Bonus (Optional)**
  - [ ] Group scenarios using the `Rule` keyword, or run one scenario through a browser with Selenium WebDriver.

### Part A Submission Deliverables
- [ ] GitHub repository containing `pom.xml`, `src/main`, `src/test` (`features`, `steps`, `runner`, `junit-platform.properties`), and the HTML report.
- [ ] README with setup, `mvn` run commands, and tag filter commands.
- [ ] Screenshot of undefined-step snippets (Task 1C).
- [ ] Screenshot of all scenarios passing and of one tag-filtered run.

---

## Part B — End-to-End (E2E) Testing with Cypress

### Website Under Test
Pick any publicly accessible website (e.g., `https://www.saucedemo.com`, `https://the-internet.herokuapp.com`, `https://demo.opencart.com`, or your own project / university portal).

### Task 1 — UI Test Suite (Functional Testing)
Organise test files inside `cypress/e2e/` with clear names (e.g., `login.cy.js`, `navigation.cy.js`). Each test must use `cy.visit()`, `cy.get()`, and `cy.should()` at minimum. *(Note: students may choose any two from each category, such as 2 login tests and 2 navigation tests, or complete all 6).*
- [ ] **Login Test 1:** Enter valid username and password; assert the user lands on the home or dashboard page.
- [ ] **Login Test 2:** Enter an incorrect password; assert an error message appears.
- [ ] **Login Test 3:** Leave both fields empty and click login; assert a validation message is shown.
- [ ] **Navigation Test 1:** Click a menu link; assert the correct page opens and URL or heading matches.
- [ ] **Navigation Test 2:** Visit 2 different pages in sequence; assert each page has the correct title or visible heading.
- [ ] **Form Test 1:** Fill out any form (search, contact, or registration), submit it, and assert the result (success message, results page, or confirmation).

#### Extra Practice (Not Mandatory — Bonus Tasks)
- [ ] Assert a specific button, image, or text is visible on the page.
- [ ] Select an option from a dropdown and assert the page updates.
- [ ] Log out and assert the login page is shown again.
- [ ] Capture a page state using `cy.screenshot()`.
- [ ] Write tests for a website used daily (university portal, news site, online store).
- [ ] Use `cy.contains()` to locate elements by text instead of CSS selectors.

#### Task 1 Submission Deliverables
- [ ] GitHub repository with the Cypress project (`cypress/e2e/`).
- [ ] README explaining how to run the tests.
- [ ] At least one screenshot of tests passing in the terminal or browser.

### Task 2 — Assertions, Aliases & Custom Commands
Keep Task 1 and Task 2 spec files separate.
- [ ] **Assertion Practice:** Write 3 tests targeting different elements using:
  - `cy.should('be.visible')`
  - `cy.should('have.text', '...')`
  - `cy.should('have.attr', '...')`
- [ ] **Negative Assertion:** Write a test asserting an element does not exist or is not visible using `cy.should('not.exist')` or `cy.should('not.be.visible')`.
- [ ] **Alias Practice:** Save an element with `cy.get(...).as('myAlias')` and reuse it later in the same test via `cy.get('@myAlias')` (at least 1 test).
- [ ] **Custom Command:** Create at least 1 custom command in `cypress/support/commands.js` (e.g., `login()`) and use it in a test.
- [ ] **`beforeEach` Hook:** Use `beforeEach()` to run `cy.visit()` before every test in one spec file.

#### Task 2 Submission Deliverables
- [ ] Updated GitHub repository with Task 2 spec files (separate from Task 1) and `cypress/support/commands.js`.
- [ ] Updated README explaining what Task 2 covers and how to run those tests.
- [ ] A short paragraph (4–6 sentences) describing one thing you found difficult and how you solved it.

---

## Part C — Penetration Testing with DVWA (SQL Injection)

- **Module:** `DVWA -> SQL Injection`
- **Security Level:** `High`
- **Goal:** Fully compromise the authentication database using both non-blind (UNION-based) and purely blind (boolean-based) SQL Injection, without relying on raw database error messages.

> **Important Reminder:** All tasks must be completed inside your **local DVWA lab only**. Attempting these techniques on any external or live system is strictly prohibited.

### Execution Stages
- [ ] **Stage 1 — Access Mapping:** Set DVWA security to `High`, open SQL Injection, click **View Source** to read the PHP code, and explain how input reaches the query and how this differs from Low/Medium.
- [ ] **Stage 2 — Confirm Injectability:** Test injectability with a quote-based probe, then confirm a second way using a boolean test (always-true vs. always-false condition) without relying on database errors.
- [ ] **Stage 3 — Determine Column Count:** Find the number of columns returned by the query using a structured probing technique (without blindly guessing UNION column counts one by one).
- [ ] **Stage 4 — Identify the Back End:** Determine the DBMS name, version, and current database name.
- [ ] **Stage 5 — Enumerate the Schema:** Query `information_schema` to list all tables in the current database, then all columns in the `users` table (or equivalent).
- [ ] **Stage 6 — Blind Boolean Extraction:** Extract at least one single data value (e.g., length of the admin password hash, or one character of a hash) using a purely blind boolean-based query (true/false only, no data or error text). Record the full sequence of true/false queries used.
- [ ] **Stage 7 — Full Extraction:** Use UNION-based injection to dump every username and password hash stored in the `users` table.
- [ ] **Stage 8 — Offline Cracking:** Crack at least **2** extracted password hashes using an online tool such as [CrackStation.net](https://crackstation.net), noting which hashes crack easily and which (if any) do not.

### Questions to Answer
- [ ] 1. Why does High security change where your input is sent, and why does that matter for how you attack it?
- [ ] 2. What is the difference between the comment styles `--` and `#` in SQL? Which one worked here, and why?
- [ ] 3. What does `information_schema` give you access to, and why is it useful during injection?
- [ ] 4. Why is UNION-based injection only possible once you know the exact column count?
- [ ] 5. Why did you need a blind technique at all in Stage 6, if UNION-based extraction was eventually possible in Stage 7?
- [ ] 6. What hashing algorithm does DVWA use for passwords, and what makes it weak?

### Part C Submission Deliverables
- [ ] Every SQL query used, in order, with a one-line explanation of what each revealed.
- [ ] The full username and password hash dump.
- [ ] The cracked plaintext passwords for at least two accounts.
- [ ] Written answers to all 6 questions above.
