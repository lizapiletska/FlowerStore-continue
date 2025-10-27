package com.example.demo.service.delivery;

import com.example.demo.model.item.Flower;
import com.example.demo.model.item.Item;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DHLDeliveryStrategyTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private DHLDeliveryStrategy dhlDeliveryStrategy;
    private List<Item> testItems;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
        dhlDeliveryStrategy = new DHLDeliveryStrategy();
        testItems = List.of(new Flower("Rose", 100.0), new Flower("Expensive Orchid", 200.0));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void testDeliverPrintsDHLMessage() {
        dhlDeliveryStrategy.deliver(testItems);

        String output = outContent.toString();
        assertTrue(output.contains("DHL Express"), 
                   "Output should confirm delivery via DHL Express.");
        assertTrue(output.contains("Tracking ID generated"), 
                   "Output should mention tracking ID.");
        assertTrue(output.contains("30.00 kg"), 
                   "Output should display the calculated weight.");
    }
    
    @Test
    void testDeliverHandlesEmptyListGracefully() {
        dhlDeliveryStrategy.deliver(List.of());

        dhlDeliveryStrategy.deliver(List.of());
        String output = outContent.toString();
        assertTrue(output.contains("0.00 kg"), 
                   "Output should indicate 0.00 kg weight was handled.");
    }
}