describe("Task 1 - Navigation Tests (SauceDemo)", () => {
  it("Navigation Test 1: clicks the shopping cart link and opens the cart page", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="shopping-cart-link"]').click();
    cy.url().should("include", "/cart.html");
    cy.get('[data-test="title"]').should("have.text", "Your Cart");
  });

  it("Navigation Test 2: visits two different pages in sequence and verifies each heading", () => {
    cy.visit("/");
    cy.get(".login_logo").should("be.visible").and("have.text", "Swag Labs");

    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();
    cy.get('[data-test="title"]').should("have.text", "Products");

    cy.get('[data-test="item-4-title-link"]').click();
    cy.url().should("include", "/inventory-item.html");
    cy.get('[data-test="inventory-item-name"]').should(
      "have.text",
      "Sauce Labs Backpack"
    );
  });
});
