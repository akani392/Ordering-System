/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.orderingsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;


/**
 *
 * @author Akani Mbambo
 */
public class OrderingSystemTest {
    
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    @Test
    void testExitWithoutOrdering() {
        // simulate input: immediately choose "3" to checkout
        String simulatedInput = "3\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        // run main
        OrderingSystem.main(new String[]{});

        String output = outContent.toString();

        assertTrue(output.contains("Section B"), "Should print Section B header");
        assertTrue(output.contains("Choose a restaurant"), "Should prompt for restaurant");
    }

    @Test
    void testInvalidRestaurantChoice() {
        String simulatedInput = "5\n3\n"; // first invalid, then exit
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        OrderingSystem.main(new String[]{});

        String output = outContent.toString();

        assertTrue(output.contains("Invalid option."), "Should warn about invalid option");
    }

    @Test
    void testCheckoutFlow() {
        // This simulates choosing restaurant 1, then "back", then checkout
        String simulatedInput = "1\nback\n3\n0\n"; 
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        OrderingSystem.main(new String[]{});

        String output = outContent.toString();

        assertTrue(output.contains("CHECKOUT"), "Should display checkout section");
        assertTrue(output.contains("Security PIN"), "Should generate a PIN");
    }
}
