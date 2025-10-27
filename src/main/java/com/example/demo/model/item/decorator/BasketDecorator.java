package com.example.demo.model.item.decorator;

import com.example.demo.model.item.Item;

/**
 * Concrete Decorator that wraps an Item
 * with a Basket, adding its cost to the price
 * and its description to the output.
 */
public final class BasketDecorator extends ItemDecorator {
    /**
     * Price added by the basket decoration.
     */
    private static final double BASKET_PRICE = 4.0;

    /**
     * Constructs a BasketDecorator.
     * @param item The final Item object
     * to be decorated. Must be non-null.
     */
    public BasketDecorator(final Item item) {
        // Parameter 'item' is now 'final'
        super(item, item.getDescription() + " in a Basket");
    }

    /**.
     * Calculates the total price by adding the
     * BASKET_PRICE to the price of the wrapped item
     * @return The final total price.
     */
    @Override
    public double price() {
        return BASKET_PRICE + getItem().price();
    }

    /**
     * Returns the description of
     * the wrapped item with the basket
     * decoration appended.
     * @return The detailed description.
     */
    @Override
    public String getDescription() {
        return getItem().getDescription()
                + " placed in a wicker **Basket** (+$" + BASKET_PRICE + ")";
    }
}
