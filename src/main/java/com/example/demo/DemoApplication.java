package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Main class for the Spring Boot application.
 * Also acts as a simple RestController.
 */
@SpringBootApplication
@RestController
public class DemoApplication {

    /**
     * The main entry point for the Spring Boot application.
     *
     * @param args Command line arguments passed to the application.
     */
    public static void main(final String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    /**
     * Implements a base endpoint to return a list of strings.
     * http://localhost:8080/
     *
     * @return A list of greeting strings.
     */
    @GetMapping("/")
    public List<String> index() {
        return List.of("Welcome to the Flower Shop API!",
                "Project includes Decorator and Strategy Patterns.");
    }
}
