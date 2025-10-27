package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.model.item.Flower;
import com.example.demo.model.item.FlowerBucket;
import com.example.demo.model.item.Item;
import com.example.demo.model.item.decorator.PaperDecorator;
import com.example.demo.model.item.decorator.RibbonDecorator;
import com.example.demo.service.delivery.DHLDeliveryStrategy;
import com.example.demo.service.delivery.PostDeliveryStrategy;
import com.example.demo.service.payment.CreditCardPaymentStrategy;
import com.example.demo.service.payment.PayPalPaymentStrategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for managing the Order (Strategy Pattern demonstration).
 * This class allows clients to set payment and delivery strategies
 * and process the order.
 */
@RestController
@RequestMapping("/api/order")
public final class OrderController {

    /**
     * Injected strategy for processing payments with Credit Card.
     */
    private final CreditCardPaymentStrategy creditCardPayment;

    /**
     * Injected strategy for processing payments with PayPal.
     */
    private final PayPalPaymentStrategy payPalPayment;

    /**
     * Injected strategy for delivering items with DHL Express.
     */
    private final DHLDeliveryStrategy dhlDelivery;

    /**
     * Injected strategy for delivering items with National Post Service.
     */
    private final PostDeliveryStrategy postDelivery;

    /**
     * Current order.
     */
    private Order currentOrder = new Order();

    /**
     * Constructs the OrderController.
     *
     * @param creditCardPay Final CreditCardPaymentStrategy bean.
     * @param payPalPay Final PayPalPaymentStrategy bean.
     * @param dhlDeliver Final DHLDeliveryStrategy bean.
     * @param postDeliver Final PostDeliveryStrategy bean.
     */
    @Autowired
    public OrderController(final CreditCardPaymentStrategy creditCardPay,
                           final PayPalPaymentStrategy payPalPay,
                           final DHLDeliveryStrategy dhlDeliver,
                           final PostDeliveryStrategy postDeliver) {
        this.creditCardPayment = creditCardPay;
        this.payPalPayment = payPalPay;
        this.dhlDelivery = dhlDeliver;
        this.postDelivery = postDeliver;

        initializeDefaultOrder();
    }

    /**
     * Helper method to set up the Decorator/Composite example.
     */
    private void initializeDefaultOrder() {
        final Flower rose = new Flower("Luxury Rose", 15.0);
        final Flower tulip = new Flower("Classic Tulip", 8.0);

        final FlowerBucket bucket = new FlowerBucket();
        bucket.addFlower(rose);
        bucket.addFlower(tulip);
        bucket.addFlower(tulip);

        Item decoratedBucket = new RibbonDecorator(bucket);
        decoratedBucket = new PaperDecorator(decoratedBucket);

        currentOrder.clearItems();
        currentOrder.addItem(decoratedBucket);
        currentOrder.setPaymentStrategy(creditCardPayment);
        currentOrder.setDeliveryStrategy(dhlDelivery);
    }

    /**
     * Endpoint to view the current status of the order.
     * http://localhost:8080/api/order/status
     *
     * @return The status of the current order.
     */
    @GetMapping("/status")
    public String getOrderStatus() {
        return currentOrder.toString().replace("\n", "<br/>");
    }

    /**
     * Endpoint to change the payment strategy.
     * http://localhost:8080/api/order/set-payment?strategy=CreditCard
     *
     * @param strategy The final desired payment strategy
     * (CreditCard or PayPal).
     * @return Confirmation message and current order status.
     */
    @GetMapping("/set-payment")
    public String setPaymentStrategy(@RequestParam final String strategy) {
        if ("CreditCard".equalsIgnoreCase(strategy)) {
            currentOrder.setPaymentStrategy(creditCardPayment);
        } else if ("PayPal".equalsIgnoreCase(strategy)) {
            currentOrder.setPaymentStrategy(payPalPayment);
        } else {
            return "Invalid payment strategy. Use 'CreditCard' or 'PayPal'."
                    + " Current status:<br/>"
                    + getOrderStatus();
        }

        return "Payment strategy updated to "
                + currentOrder.getPayment().getClass().getSimpleName()
                + ". Current status:<br/>" + getOrderStatus();
    }

    /**
     * Endpoint to change the delivery strategy.
     * http://localhost:8080/api/order/set-delivery?strategy=DHL
     *
     * @param strategy The final desired delivery strategy (DHL or Post).
     * @return Confirmation message and current order status.
     */
    @GetMapping("/set-delivery")
    public String setDeliveryStrategy(@RequestParam final String strategy) {
        if ("DHL".equalsIgnoreCase(strategy)) {
            currentOrder.setDeliveryStrategy(dhlDelivery);
        } else if ("Post".equalsIgnoreCase(strategy)) {
            currentOrder.setDeliveryStrategy(postDelivery);
        } else {
            return "Invalid delivery strategy. Use 'DHL' or 'Post'."
                    + " Current status:<br/>"
                    + getOrderStatus();
        }
        return "Delivery strategy updated to "
                + currentOrder.getDelivery().getClass().getSimpleName()
                + ". Current status:<br/>" + getOrderStatus();
    }

    /**
     * Endpoint to trigger the order processing
     * (executes the chosen strategies).
     * http://localhost:8080/api/order/process
     *
     * @return The result of the order processing.
     */
    @GetMapping("/process")
    public String processOrder() {
        final String result = currentOrder.processOrder();

        initializeDefaultOrder();

        return result
                + "<br/><br/>***Check your IDE console for the"
                + " Strategy execution logs!***";
    }
}
