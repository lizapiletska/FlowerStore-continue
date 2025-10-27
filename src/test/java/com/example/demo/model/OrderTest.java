package com.example.demo.model;

import com.example.demo.model.item.Flower;
import com.example.demo.model.item.FlowerBucket;
import com.example.demo.model.item.Item;
import com.example.demo.model.item.decorator.RibbonDecorator;
import com.example.demo.service.delivery.Delivery;
import com.example.demo.service.payment.Payment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class OrderTest {

    private Order order;
    private Payment mockPayment;
    private Delivery mockDelivery;
    private Flower rose;
    private Flower tulip;

    @BeforeEach
    void setUp() {
        order = new Order();
        
        mockPayment = Mockito.mock(Payment.class);
        mockDelivery = Mockito.mock(Delivery.class);
        
        rose = new Flower("Rose", 10.0);
        tulip = new Flower("Tulip", 7.0);
    }

    @Test
    void testSetStrategies() {
        order.setPaymentStrategy(mockPayment);
        order.setDeliveryStrategy(mockDelivery);

        assertNotNull(order.getPayment(), "Payment strategy should be set.");
        assertNotNull(order.getDelivery(), "Delivery strategy should be set.");
        assertTrue(order.getPayment() instanceof Payment, "Payment object should implement Payment interface.");
    }
    
    @Test
    void testAddItemAndRemoveItem() {
        order.addItem(rose);
        assertEquals(1, order.getItems().size(), "Order should contain one item.");
        
        order.removeItem(rose);
        assertTrue(order.getItems().isEmpty(), "Order should be empty after removing the item.");
    }
    
    @Test
    void testCalculateTotalPriceWithSingleItem() {
        order.addItem(rose);

        assertEquals(10.0, order.calculateTotalPrice(), 0.001, "Total price should match the single item price.");
    }

    @Test
    void testCalculateTotalPriceWithDecoratedItem() {
        Item decoratedRose = new RibbonDecorator(rose); 
        order.addItem(decoratedRose); 
        order.addItem(tulip);
        
        assertEquals(57.0, order.calculateTotalPrice(), 0.001, "Total price should include decorator cost.");
    }

    @Test
    void testCalculateTotalPriceWithCompositeItem() {
        FlowerBucket bucket = new FlowerBucket();
        bucket.addFlower(rose);
        bucket.addFlower(tulip);
        
        order.addItem(bucket); 
        order.addItem(rose);
        
        assertEquals(27.0, order.calculateTotalPrice(), 0.001, "Total price should include composite (bucket) price.");
    }

    @Test
    void testProcessOrderCallsStrategiesInCorrectOrder() {
        double expectedPrice = 17.0;
        order.addItem(rose);
        order.addItem(tulip);
        order.setPaymentStrategy(mockPayment);
        order.setDeliveryStrategy(mockDelivery);

        order.processOrder();
        
        InOrder inOrder = inOrder(mockPayment, mockDelivery);

        inOrder.verify(mockPayment).pay(expectedPrice);

        inOrder.verify(mockDelivery).deliver(order.getItems());

        verifyNoMoreInteractions(mockPayment, mockDelivery);
    }
    
    @Test
    void testProcessOrderFailsWithoutPaymentStrategy() {
        order.addItem(rose);
        order.setDeliveryStrategy(mockDelivery);
        
        String result = order.processOrder();
        
        assertTrue(result.contains("Payment and Delivery strategies must be set"), "Order should fail without payment strategy.");
        verify(mockDelivery, never()).deliver(anyList());
    }

    @Test
    void testProcessOrderFailsWithEmptyItems() {
        order.setPaymentStrategy(mockPayment);
        order.setDeliveryStrategy(mockDelivery);
        
        String result = order.processOrder();
        
        assertTrue(result.contains("basket is empty"), "Order should fail with an empty basket.");
        verify(mockPayment, never()).pay(anyDouble());
    }
}