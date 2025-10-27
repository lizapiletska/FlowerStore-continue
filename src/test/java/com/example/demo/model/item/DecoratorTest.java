package com.example.demo.model.item;

import com.example.demo.model.item.decorator.BasketDecorator;
import com.example.demo.model.item.decorator.PaperDecorator;
import com.example.demo.model.item.decorator.RibbonDecorator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DecoratorTest {

    private static final double ROSE_PRICE = 10.0;
    private static final double RIBBON_PRICE = 40.0;
    private static final double PAPER_PRICE = 13.0;
    private static final double BASKET_PRICE = 4.0;

    @Test
    void testBasicFlowerPriceAndDescription() {
        Flower rose = new Flower("Test Rose", ROSE_PRICE);

        assertEquals(ROSE_PRICE, rose.price(), 0.001);
        assertTrue(rose.getDescription().contains("Test Rose"));
        assertTrue(rose.getDescription().contains("10.0"));
    }

    @Test
    void testRibbonDecorator() {
        Item rose = new Flower("Test Rose", ROSE_PRICE);
        Item decoratedRose = new RibbonDecorator(rose);

        assertEquals(ROSE_PRICE + RIBBON_PRICE, decoratedRose.price(), 0.001);
        assertTrue(decoratedRose.getDescription().contains("Ribbon"));
        assertTrue(decoratedRose.getDescription().contains("Test Rose"));
    }

    @Test
    void testNestedDecorators() {
        Item flower = new Flower("Premium Flower", 50.0);
        
        Item ribbonFlower = new RibbonDecorator(flower);
        
        Item fullyDecorated = new PaperDecorator(ribbonFlower);

        double expectedPrice = 50.0 + RIBBON_PRICE + PAPER_PRICE;
        assertEquals(expectedPrice, fullyDecorated.price(), 0.001);

        assertTrue(fullyDecorated.getDescription().contains("Ribbon"));
        assertTrue(fullyDecorated.getDescription().contains("Paper"));
        assertTrue(fullyDecorated.getDescription().contains("Premium Flower"));
    }
    
    @Test
    void testAllThreeDecorators() {
        Item baseItem = new Flower("Tiny Cactus", 2.0);
        
        Item item1 = new RibbonDecorator(baseItem);
        Item item2 = new PaperDecorator(item1);
        Item finalItem = new BasketDecorator(item2);

        double expectedPrice = 2.0 + RIBBON_PRICE + PAPER_PRICE + BASKET_PRICE;
        assertEquals(expectedPrice, finalItem.price(), 0.001);

        assertTrue(finalItem.getDescription().contains("Ribbon"));
        assertTrue(finalItem.getDescription().contains("Paper"));
        assertTrue(finalItem.getDescription().contains("Basket"));
    }
}