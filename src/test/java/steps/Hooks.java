package steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import shop.Cart;

/**
 * Cucumber lifecycle hooks for initializing and cleaning up shared scenario state.
 */
public class Hooks {
    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @After
    public void tearDown() {
        world.cart = null;
        world.caughtException = null;
    }

    @AfterStep
    public void logOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            String message = "Step failed in scenario: " + scenario.getName();
            System.err.println(message);
            scenario.log(message);
        }
    }
}
