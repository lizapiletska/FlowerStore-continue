package com.example.demo.model.item.decorator;

import com.example.demo.model.item.Item;

/**
 * Abstract Decorator class (Decorator Pattern).
 * This class provides the base structure for all concrete decorators.
 * Subclasses must implement both the price() and getDescription() methods
 */
public abstract class ItemDecorator extends Item {

    /**
     * The item component that is being wrapped/decorated.
     */
    private final Item item;

    /**
     * Constructor for a Decorator.
     *
     * @param wrappedItem The final Item being wrapped (decorated).
     * @param decoratorDescription The final base description for
     * the decorator component.
     */
    public ItemDecorator(
            final Item wrappedItem,
            final String decoratorDescription
    ) {
        super(decoratorDescription);
        this.item = wrappedItem;
    }

    /**
     * Gets the wrapped item. Required for decorators to access the
     * previous item's price and description.
     *
     * @return The wrapped Item object.
     */
    protected Item getItem() {
        return item;
    }

    /**
     * Calculates and returns the total price, which must include the price
     * of the wrapped item.
     *
     * @return The calculated total price.
     */
    @Override
    public abstract double price();

    /**
     * Returns the description by combining the decorator's description with
     * the description of the wrapped item.
     *
     * @return The combined description.
     */
    @Override
    public abstract String getDescription();
}
