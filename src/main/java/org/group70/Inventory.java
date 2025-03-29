package org.group70;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<Item, Integer> items;

    public Inventory() {
        this.items = new HashMap<>();
        startingItems();
    }

    private void startingItems() {
        // Add some starter items
        addItem(new Food("Basic Food", 0, 20), 5);
        addItem(new Food("Premium Food", 3, 40), 2);
        addItem(new Food("Treat", 10, 10), 10);

        addItem(new Gift("Ball", 15), 3);
        addItem(new Gift("Plush Toy", 25), 2);
        addItem(new Gift("Bell", 20), 3);
    }

    public void addItem(Item item, int quantity) {
        items.put(item, items.getOrDefault(item, 0) + quantity);
    }

    public boolean useItem(Item item) {
        Integer currentQuantity = items.get(item);
        if (currentQuantity != null && currentQuantity > 0) {
            if (currentQuantity == 1) {
                items.remove(item);
            } else {
                items.put(item, currentQuantity - 1);
            }
            return true;
        }
        return false;
    }

    public Map<Item, Integer> getItems() {
        return new HashMap<>(items);
    }
}
