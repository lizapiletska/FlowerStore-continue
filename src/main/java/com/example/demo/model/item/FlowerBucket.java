package com.example.demo.model.item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a composite item (Composite Pattern) that can hold a list of other
 * Items (Flowers, Decorated Items, or other FlowerBuckets).
 */
public final class FlowerBucket extends Item {

    /**
     * The list of items (Flowers or other Item types) contained
     * within this bucket.
     * This list forms the composite structure.
     */
    private final List<Item> flowers = new ArrayList<>();

    /**
     * Returns a view of the items in the bucket.
     *
     * @return A List of Items.
     */
    public List<Item> getFlowers() {
        return Collections.unmodifiableList(this.flowers);
    }

    /**
     * Constructs a new FlowerBucket with a default description.
     */
    public FlowerBucket() {
        super("A beautiful flower bucket");
    }

    /**
     * Adds an item (Flower or Decorated Item) to this bucket.
     *
     * @param flower The final Item to add.
     */
    public void addFlower(final Item flower) {
        this.flowers.add(flower);
    }

    /**
     * Searches for a flower in the bucket whose description contains
     * the given name.
     *
     * @param name The final string name to search for (case-insensitive).
     * @return True if a matching item is found, false otherwise.
     */
    public boolean searchFlower(final String name) {
        return flowers.stream()
                .anyMatch(item -> item.getDescription().toLowerCase()
                        .contains(name.toLowerCase()));
    }

    /**
     * Calculates the total price of all items contained within this bucket.
     *
     * @return The sum of the prices of all contained Items.
     */
    @Override
    public double price() {
        return flowers.stream()
                .mapToDouble(Item::price)
                .sum();
    }

    /**
     * Generates a detailed description listing all items within the bucket.
     *
     * @return The bucket's base description followed by a list of contents.
     */
    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder(super.getDescription()
                + " containing:\n");

        for (final Item item : flowers) {
            sb.append(" - ").append(item.getDescription()).append("\n");
        }
        return sb.toString().trim();
    }
}
