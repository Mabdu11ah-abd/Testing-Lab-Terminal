package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private static final Map<String, Double> CATALOGUE = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    private double prices;
    private Map<String, Integer> itemQuantity;
    private String AppliedDiscountCode;

    public Cart() {
        this.itemQuantity = new HashMap<>();
        this.AppliedDiscountCode = "";
        this.prices = 0;
    }

    public void addItem(String itemName, int quantity) {
        if (!CATALOGUE.containsKey(itemName)) {
            throw new IllegalArgumentException("Unknown item: " + itemName);
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        int current = itemQuantity.getOrDefault(itemName, 0);
        if (current + quantity > 10) {
            throw new IllegalArgumentException("Maximum 10 of any one item allowed");
        }

        if (itemQuantity.containsKey(itemName)) {
            itemQuantity.put(itemName, itemQuantity.get(itemName) + quantity);
        } else {
            itemQuantity.put(itemName, quantity);
        }
        recalculatePrices();
    }

    public void removeItem(String itemName) {
        if (itemQuantity.containsKey(itemName)) {
            itemQuantity.remove(itemName);
            recalculatePrices();
        }
    }

    public int getQuantity(String item) {
        return itemQuantity.getOrDefault(item, 0);
    }

    public boolean hasItem(String item) {
        return itemQuantity.containsKey(item);
    }

    public void applyDiscountCode(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.AppliedDiscountCode = code;
    }

    public double getSubtotal() {
        return prices;
    }

    public double getDiscountedSubtotal() {
        if ("SAVE10".equals(AppliedDiscountCode)) {
            return Math.round(prices * 0.90 * 100.0) / 100.0;
        }
        if ("SAVE20".equals(AppliedDiscountCode) && prices >= 100.0) {
            return Math.round(prices * 0.80 * 100.0) / 100.0;
        }
        return prices;
    }

    public double getShipping() {
        if (itemQuantity.isEmpty()) {
            return 0.0;
        }
        if (getDiscountedSubtotal() >= 50.0) {
            return 0.0;
        }
        return 5.0;
    }

    public double getTotal() {
        return Math.round((getDiscountedSubtotal() + getShipping()) * 100.0) / 100.0;
    }

    private void recalculatePrices() {
        double sum = 0;
        for (Map.Entry<String, Integer> entry : itemQuantity.entrySet()) {
            sum += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        this.prices = Math.round(sum * 100.0) / 100.0;
    }
}
