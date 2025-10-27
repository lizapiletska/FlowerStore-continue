package com.example.demo.controller;

import com.example.demo.model.item.Flower;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for managing Flower entity endpoints.
 */
@RestController
@RequestMapping("/api/flowers")
public final class FlowerController {

    /**
     * Fixed price for a Rose flower.
     */
    private static final double ROSE_PRICE = 10.0;

    /**
     * Fixed price for a Tulip flower.
     */
    private static final double TULIP_PRICE = 7.5;

    /**
     * Fixed price for a CactusFlower.
     */
    private static final double CACTUS_PRICE = 5.0;
    /**
     * Returns a predefined list of Flower objects.
     * http://localhost:8080/api/flowers
     *
     * @return A list of sample Flower objects.
     */
    @GetMapping
    public List<Flower> getFlowers() {
        return List.of(
                new Flower("Rose", ROSE_PRICE),
                new Flower("Tulip", TULIP_PRICE),
                new Flower("CactusFlower", CACTUS_PRICE)
        );
    }
}
