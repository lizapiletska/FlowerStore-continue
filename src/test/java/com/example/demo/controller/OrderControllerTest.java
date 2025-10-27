package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.service.delivery.DHLDeliveryStrategy;
import com.example.demo.service.delivery.PostDeliveryStrategy;
import com.example.demo.service.payment.CreditCardPaymentStrategy;
import com.example.demo.service.payment.PayPalPaymentStrategy;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private CreditCardPaymentStrategy creditCardPayment;
    @MockBean
    private PayPalPaymentStrategy payPalPayment;
    @MockBean
    private DHLDeliveryStrategy dhlDelivery;
    @MockBean
    private PostDeliveryStrategy postDelivery;

    @Test
    void setPaymentStrategy_shouldSetCreditCard() throws Exception {
        mockMvc.perform(get("/api/order/set-payment").param("strategy", "CreditCard"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Payment strategy updated to CreditCardPaymentStrategy")));
    }

    @Test
    void setDeliveryStrategy_shouldSetDHL() throws Exception {
        mockMvc.perform(get("/api/order/set-delivery").param("strategy", "DHL"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Delivery strategy updated to DHLDeliveryStrategy")));
    }

    @Test
    void processOrder_shouldReturnSuccessAndTriggerMocks() throws Exception {

        doNothing().when(creditCardPayment).pay(anyDouble());
        doNothing().when(dhlDelivery).deliver(org.mockito.ArgumentMatchers.anyList());
        
        mockMvc.perform(get("/api/order/process"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Order successfully processed!")));
        
    }
}