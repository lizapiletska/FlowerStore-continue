package com.example.demo.model.item.decorator;

import com.example.demo.model.item.Item;

/**
 * Concrete Decorator that wraps an Item with decorative Paper,
 * adding its cost to the price
 * and its description to the output.
 */
public final class PaperDecorator extends ItemDecorator {

    /**
     * The fixed price added by the paper decoration.
     */
    private static final double PAPER_PRICE = 13.0;

    /**
     * Constructs a PaperDecorator.
     *
     * @param item The final Item object to be decorated. Must be non-null.
     */
    public PaperDecorator(final Item item) { // FinalParameters fix
        super(item, item.getDescription() + " wrapped in Paper");
    }

    /**
     * Calculates the total price by adding the PAPER_PRICE
     * to the price of the wrapped item.
     *
     * @return The final total price.
     */
    @Override
    public double price() {
        return PAPER_PRICE + getItem().price();
    }

    /**
     * Returns the description of the wrapped item
     * with the paper decoration appended.
     *
     * @return The detailed description.
     */
    @Override
    public String getDescription() {
        return getItem().getDescription()
                + " wrapped in decorative **Paper** (+$" + PAPER_PRICE + ")";
    }
}
