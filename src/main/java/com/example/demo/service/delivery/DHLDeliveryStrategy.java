package com.example.demo.service.delivery;

import com.example.demo.model.item.Item;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Locale;

/**
 * Strategy for delivering items using the DHL Express service.
 */
@Component
public final class DHLDeliveryStrategy implements Delivery {

    /**
     * Executes the DHL delivery process, simulating tracking and
     * estimated weight.
     *
     * @param items The final list of items to be delivered.
     */
    @Override
    public void deliver(final List<Item> items) {
        final double totalWeight = items.stream()
                .mapToDouble(Item::price)
                .sum() * 0.1;

        final String deliveryMessage =
                "Delivery initiated: Package (approx. %.2f kg)"
                        + "shipped via **DHL Express**."
                        + " Tracking ID generated. Delivery within "
                        + "1-2 business days.%n";

        System.out.printf(Locale.US, deliveryMessage, totalWeight);
    }
}
