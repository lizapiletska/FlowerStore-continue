package com.example.demo.model.item.decorator;

import com.example.demo.model.item.Item;

/**
 * Concrete Decorator that wraps an Item with a festive Ribbon,
 * adding its cost to the price
 * and its description to the output.
 */
public final class RibbonDecorator extends ItemDecorator {

    /**
     * The fixed price added by the ribbon decoration.
     */
    private static final double RIBBON_PRICE = 40.0;

    /**
     * Constructs a RibbonDecorator.
     *
     * @param item The final Item object to be decorated. Must be non-null.
     */
    public RibbonDecorator(final Item item) {
        super(item, item.getDescription() + " with Ribbon");
    }

    /**
     * Calculates the total price by adding the RIBBON_PRICE
     * to the price of the wrapped item.
     *
     * @return The final total price.
     */
    @Override
    public double price() {
        return RIBBON_PRICE + getItem().price();
    }

    /**
     * Returns the description of the wrapped item with
     * the ribbon decoration appended.
     *
     * @return The detailed description.
     */
    @Override
    public String getDescription() {
        return getItem().getDescription()
                + " with a festive **Ribbon** (+$" + RIBBON_PRICE + ")";
    }
}
