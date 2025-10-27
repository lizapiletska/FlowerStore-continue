package com.example.demo.model.item;

/**
 * The abstract component class in the Decorator pattern and the base class
 * It defines the common interface for all items: getting
 * a description and calculating the price.
 */
public abstract class Item {

    /**
     * The description of the item.
     */
    private final String description;

    /**
     * Constructs an Item with a given description.
     *
     * @param itemDescription The final base description of the item.
     */
    public Item(final String itemDescription) {
        this.description = itemDescription;
    }

    /**
     * Returns the description of the item.
     *
     * @return The item's description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Calculates and returns the price of the item.
     * Must be implemented by concrete items and decorators.
     *
     * @return The price of the item.
     */
    public abstract double price();
}
