package com.example.demo.model.item;

import com.example.demo.model.item.decorator.RibbonDecorator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FlowerBucketTest {

    @Test
    void testEmptyBucketPrice() {
        FlowerBucket bucket = new FlowerBucket();
        
        assertEquals(0.0, bucket.price(), 0.001);
    }

    @Test
    void testBucketPriceWithMultipleItems() {
        Flower rose = new Flower("Red Rose", 10.0);
        Flower tulip = new Flower("Yellow Tulip", 7.5);

        FlowerBucket bucket = new FlowerBucket();
        bucket.addFlower(rose);
        bucket.addFlower(tulip);
        bucket.addFlower(tulip);

        double expectedPrice = 10.0 + 7.5 + 7.5;
        assertEquals(expectedPrice, bucket.price(), 0.001);
    }

    @Test
    void testBucketWithDecoratedItem() {
        Flower daisy = new Flower("Daisy", 5.0);
        
        Item decoratedDaisy = new RibbonDecorator(daisy);

        FlowerBucket bucket = new FlowerBucket();
        bucket.addFlower(decoratedDaisy);
        bucket.addFlower(new Flower("Plain Flower", 2.0));

        double expectedPrice = 45.0 + 2.0;
        assertEquals(expectedPrice, bucket.price(), 0.001);
    }
    
    @Test
    void testSearchFlowerInBucket() {
        Flower rose = new Flower("Red Rose", 10.0);
        Flower tulip = new Flower("Yellow Tulip", 7.5);
        FlowerBucket bucket = new FlowerBucket();
        bucket.addFlower(rose);
        bucket.addFlower(tulip);
        
        assertTrue(bucket.searchFlower("Rose"));
        assertTrue(bucket.searchFlower("yellow"));

        assertFalse(bucket.searchFlower("Orchid"));
        assertFalse(bucket.searchFlower("daisy"));
    }
}