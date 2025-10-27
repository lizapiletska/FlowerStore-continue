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

public class PostDeliveryStrategyTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private PostDeliveryStrategy postDeliveryStrategy;
    private List<Item> testItems;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
        postDeliveryStrategy = new PostDeliveryStrategy();
        testItems = List.of(new Flower("Rose", 10.0), new Flower("Tulip", 5.0));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void testDeliverPrintsPostMessage() {
        postDeliveryStrategy.deliver(testItems);

        String output = outContent.toString();
        assertTrue(output.contains("National Post Service"), 
                   "Output should confirm delivery via National Post Service.");
        assertTrue(output.contains("shipped via"), 
                   "Output should confirm the shipment.");
    }
    
    @Test
    void testDeliverHandlesEmptyListGracefully() {
        postDeliveryStrategy.deliver(List.of());

        String output = outContent.toString();
        assertTrue(output.contains("0 items shipped"), 
                   "Output should indicate 0 items were handled.");
    }
}