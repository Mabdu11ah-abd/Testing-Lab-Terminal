package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import shop.Cart;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Cucumber step definitions for shopping cart scenarios.
 */
public class CartSteps {
    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @ParameterType("\\$([0-9]+\\.[0-9]{2})")
    public double money(String amount) {
        return Double.parseDouble(amount);
    }

    @Given("the cart is empty")
    public void theCartIsEmpty() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @When("the customer adds {int} {string} to the cart")
    public void theCustomerAddsItemToTheCart(int quantity, String itemName) {
        if (quantity == 0) {
            return;
        }
        world.cart.addItem(itemName, quantity);
    }

    @When("the customer tries to add {int} {string} to the cart")
    public void theCustomerTriesToAddItemToTheCart(int quantity, String itemName) {
        try {
            world.cart.addItem(itemName, quantity);
        } catch (Exception e) {
            world.caughtException = e;
        }
    }

    @When("the customer adds these items:")
    public void theCustomerAddsTheseItems(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            world.cart.addItem(item, quantity);
        }
    }

    @When("the customer removes {string} from the cart")
    public void theCustomerRemovesItemFromTheCart(String itemName) {
        world.cart.removeItem(itemName);
    }

    @When("the customer applies discount code {string} if present")
    public void theCustomerAppliesDiscountCodeIfPresent(String code) {
        if (!"NONE".equals(code)) {
            world.cart.applyDiscountCode(code);
        }
    }

    @When("the customer tries to apply discount code {string}")
    public void theCustomerTriesToApplyDiscountCode(String code) {
        try {
            world.cart.applyDiscountCode(code);
        } catch (Exception e) {
            world.caughtException = e;
        }
    }

    @Then("the cart should contain {int} {string}")
    public void theCartShouldContainItem(int expectedQuantity, String itemName) {
        assertEquals(expectedQuantity, world.cart.getQuantity(itemName));
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContainItem(String itemName) {
        assertFalse(world.cart.hasItem(itemName));
    }

    @Then("the subtotal should be {money}")
    public void theSubtotalShouldBe(double expectedSubtotal) {
        assertEquals(expectedSubtotal, world.cart.getSubtotal(), 0.001);
    }

    @Then("the discounted subtotal should be {money}")
    public void theDiscountedSubtotalShouldBe(double expectedDiscountedSubtotal) {
        assertEquals(expectedDiscountedSubtotal, world.cart.getDiscountedSubtotal(), 0.001);
    }

    @Then("the shipping should be {money}")
    public void theShippingShouldBe(double expectedShipping) {
        assertEquals(expectedShipping, world.cart.getShipping(), 0.001);
    }

    @Then("the total should be {money}")
    public void theTotalShouldBe(double expectedTotal) {
        assertEquals(expectedTotal, world.cart.getTotal(), 0.001);
    }

    @Then("an error {string} should be raised")
    public void anErrorShouldBeRaised(String expectedMessage) {
        assertNotNull(world.caughtException, "Expected an exception to be thrown");
        assertEquals(expectedMessage, world.caughtException.getMessage());
    }
}
