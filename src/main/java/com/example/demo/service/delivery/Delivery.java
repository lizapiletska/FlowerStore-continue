package com.example.demo.service.delivery;

import com.example.demo.model.item.Item;
import java.util.List;

/**
 * Strategy interface for all delivery methods.
 */
public interface Delivery {
    /**
     * Executes the delivery process for a list of items.
     * @param items The list of items to be delivered.
     */
    void deliver(List<Item> items);
}
