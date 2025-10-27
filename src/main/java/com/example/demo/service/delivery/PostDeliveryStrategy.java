package com.example.demo.service.delivery;

import com.example.demo.model.item.Item;
import com.example.demo.model.item.FlowerBucket;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Locale;

/**
 * Strategy for delivering items using the
 * standard National Post Service.
 */
@Component
public final class PostDeliveryStrategy implements Delivery {

    /**
     * Executes the Post Delivery process, calculating total
     * simple items (counting flowers inside buckets individually).
     *
     * @param items The final list of items to be delivered.
     */
    @Override
    public void deliver(final List<Item> items) {
        final int totalItems = items.stream()
                .mapToInt(item -> {
                    if (item instanceof FlowerBucket bucket) {
                        return bucket.getFlowers().size();
                    }
                    return 1;
                })
                .sum();
        final String deliveryMessage =
                "Delivery initiated: %d items"
                        + " shipped via **National Post Service**."
                        + " Expected delivery in 5-7 business days.%n";

        System.out.printf(Locale.US, deliveryMessage, totalItems);
    }
}
