describe("Task 2 - Assertions, Aliases, Hooks & Custom Commands", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("Assertion 1 (be.visible): verifies the login logo is visible", () => {
    cy.get(".login_logo").should("be.visible");
  });

  it("Assertion 2 (have.text): verifies the accepted usernames heading text", () => {
    cy.get("#login_credentials h4").should(
      "have.text",
      "Accepted usernames are:"
    );
  });

  it("Assertion 3 (have.attr): verifies the username input placeholder attribute", () => {
    cy.get('[data-test="username"]').should(
      "have.attr",
      "placeholder",
      "Username"
    );
  });

  it("Negative Assertion (not.exist): verifies no error banner exists before login attempt", () => {
    cy.get('[data-test="error"]').should("not.exist");
  });

  it("Alias Practice: saves username input as an alias and reuses it", () => {
    cy.get('[data-test="username"]').as("usernameInput");
    cy.get("@usernameInput").type("standard_user");
    cy.get("@usernameInput").should("have.value", "standard_user");
  });

  it("Custom Command: logs in using cy.login() and verifies the inventory page", () => {
    cy.login("standard_user", "secret_sauce");
    cy.url().should("include", "/inventory.html");
    cy.get('[data-test="title"]').should("have.text", "Products");
  });
});
