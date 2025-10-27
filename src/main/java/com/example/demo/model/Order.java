package com.example.demo.model;

import com.example.demo.model.item.Item;
import com.example.demo.service.delivery.Delivery;
import com.example.demo.service.payment.Payment;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * Represents a customer order,
 * utilizing the Strategy pattern for payment and delivery,
 * and managing a list of Items.
 */
public final class Order {

    /**
     * List of items in the order.
     */
    private final LinkedList<Item> items = new LinkedList<>();

    /**
     * Selected payment strategy.
     */
    private Payment payment;

    /**
     * Selected delivery strategy.
     */
    private Delivery delivery;

    /**
     * Returns a view of the items in the order.
     *
     * @return A list of Items.
     */
    public List<Item> getItems() {
        return Collections.unmodifiableList(this.items);
    }

    /**
     * Returns the selected payment strategy.
     *
     * @return The current Payment strategy.
     */
    public Payment getPayment() {
        return payment;
    }

    /**
     * Returns the selected delivery strategy.
     *
     * @return The current Delivery strategy.
     */
    public Delivery getDelivery() {
        return delivery;
    }

    /**
     * Sets the payment strategy for this order.
     *
     * @param newPayment The final Payment strategy to use.
     */
    public void setPaymentStrategy(final Payment newPayment) {
        this.payment = newPayment;
    }

    /**
     * Sets the delivery strategy for this order.
     *
     * @param newDelivery The final Delivery strategy to use.
     */
    public void setDeliveryStrategy(final Delivery newDelivery) {
        this.delivery = newDelivery;
    }

    /**
     * Adds an item to the order and prints a confirmation message.
     *
     * @param item The final Item to add.
     */
    public void addItem(final Item item) {
        this.items.add(item);
        System.out.println("Item added: " + item.getDescription());
    }

    /**
     * Removes a specific item from the order, if present,
     * and prints a confirmation.
     *
     * @param item The final Item to remove.
     * @return True if the item was removed, false otherwise.
     */
    public boolean removeItem(final Item item) {
        final boolean removed = this.items.remove(item);
        if (removed) {
            System.out.println("Item removed: " + item.getDescription());
        }
        return removed;
    }

    /**
     * Clears all items from the order.
     */
    public void clearItems() {
        this.items.clear();
    }

    /**
     * Calculates the total price of all items in the order.
     *
     * @return The final calculated total price.
     */
    public double calculateTotalPrice() {
        final double zeroPrice = 0.0;
        if (items.isEmpty()) {
            return zeroPrice;
        }
        return items.stream()
                .mapToDouble(Item::price)
                .sum();
    }


    // --- Order Processing ---

    /**
     * Executes the order by calculating price, processing payment,
     * and handling delivery.
     *
     * @return A status message for the process.
     */
    public String processOrder() {
        if (items.isEmpty()) {
            return "Order failed: The basket is empty."
                    + " Add items before processing.";
        }
        if (payment == null || delivery == null) {
            return "Order failed: Payment and Delivery strategies must be set"
                    + " before processing.";
        }

        final double totalPrice = calculateTotalPrice();

        System.out.println("--- Processing Order ---");

        System.out.println("Total Price: $" + totalPrice);

        payment.pay(totalPrice);

        delivery.deliver(items);

        return "Order successfully processed! Total: $" + totalPrice
                + ". Items will be delivered soon.";
    }

    /**
     * Generates a string representation of the current order details.
     *
     * @return A detailed string describing items, total price, and strategies.
     */
    @Override
    public String toString() {
        final StringBuilder sb =
                new StringBuilder("--- Current Order Details ---\n");
        sb.append("Items:\n");
        if (items.isEmpty()) {
            sb.append("  (Empty)\n");
        } else {
            for (final Item item : items) {
                sb.append("  - ").append(item.getDescription())
                        .append(" | Price: $")
                        .append(item.price())
                        .append("\n");
            }
        }
        sb.append("Total Price: $").append(calculateTotalPrice()).append("\n");

        sb.append("Payment Method: ")
                .append(payment != null
                        ? payment.getClass().getSimpleName()
                        : "Not Set")
                .append("\n");

        sb.append("Delivery Method: ")
                .append(delivery != null
                        ? delivery.getClass().getSimpleName()
                        : "Not Set")
                .append("\n");

        return sb.toString();
    }
}
