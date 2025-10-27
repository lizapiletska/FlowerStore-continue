package com.example.demo.model.item;

import lombok.Getter;
import lombok.Setter;

/**
 * Represents a basic, concrete flower item.
 * This class is not marked final to allow for specific flower subtypes
 * (like RomashkaFlower or CactusFlower) to inherit from it.
 */
@Getter
@Setter
public class Flower extends Item {

    /**
     * The base selling price of this specific type of flower.
     */
    private double flowerPrice;

    /**
     * The color of the flower.
     */
    private String color;

    /**
     * Constructs a new Flower item.
     *
     * @param name The final name/type of the flower.
     * @param priceValue The final base price of the flower.
     */
    public Flower(final String name, final double priceValue) {
        super(name);
        this.flowerPrice = priceValue;
    }

    /**
     * Returns the base price of the flower.
     *
     * @return The base price.
     */
    @Override
    public double price() {
        return flowerPrice;
    }

    /**
     * Returns the full description of the flower, including its price.
     *
     * @return The detailed description string.
     */
    @Override
    public String getDescription() {
        return super.getDescription()
                + " flower (Price: $" + price() + ")";
    }
}
