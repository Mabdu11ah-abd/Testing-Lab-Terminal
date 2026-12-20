package steps;

import shop.Cart;

/**
 * Shared scenario state injected into step and hook classes via cucumber-picocontainer.
 */
public class World {
    public Cart cart;
    public Exception caughtException;
}
