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

import org.junit.jupiter.api.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 *
 * @author Akani Mbambo
 */
public class OrderTest {
    
    private Order order;
    private Restaurant dummyRestaurant;
    private MenuItem dummyItem;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        order = new Order();

        // Minimal dummy restaurant
        dummyRestaurant = new Restaurant("Testaurant", new FoodItem[0], new DrinkItem[0]) {
            @Override
            public void printMenu() {}
            @Override
            public MenuItem findByCode(String code) { return null; }
        };

        // Sample item
        dummyItem = new FoodItem("F1", "Test Burger", 50.0);

        // Redirect System.out for printSummary tests
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(System.out); // Reset System.out
    }

    @Test
    void testAddValidItem() {
        order.add(dummyRestaurant, dummyItem, 2);
        assertFalse(order.isEmpty(), "Order should not be empty after adding an item");
        assertEquals(100.0, order.subTotal(), 0.001, "Subtotal should equal item price * qty");
    }

    @Test
    void testAddNullItem() {
        order.add(dummyRestaurant, null, 2);
        assertTrue(order.isEmpty(), "Order should remain empty when adding null item");
    }

    @Test
    void testAddZeroQuantity() {
        order.add(dummyRestaurant, dummyItem, 0);
        assertTrue(order.isEmpty(), "Order should remain empty when adding zero quantity");
    }

    @Test
    void testSubTotalWithMultipleItems() {
        order.add(dummyRestaurant, new FoodItem("F1", "Burger", 50.0), 2); // 100
        order.add(dummyRestaurant, new DrinkItem("D1", "Soda", 10.0), 3);  // 30
        assertEquals(130.0, order.subTotal(), 0.001, "Subtotal should be sum of all line totals");
    }

    @Test
    void testIsEmptyInitially() {
        assertTrue(order.isEmpty(), "New order should be empty");
    }

    @Test
    void testPrintSummaryEmptyOrder() {
        order.printSummary();
        String output = outContent.toString().trim();
        assertTrue(output.contains("(Empty"), "Empty order summary should indicate empty");
    }

    @Test
    void testPrintSummaryWithItems() {
        order.add(dummyRestaurant, dummyItem, 2); // total 100
        order.printSummary();
        String output = outContent.toString();

        assertTrue(output.contains("ORDER SUMMARY"), "Summary should include header");
        assertTrue(output.contains("Test Burger"), "Summary should include item name");
        assertTrue(output.contains("x2"), "Summary should include quantity");
        assertTrue(output.contains("100.00"), "Summary should include total amount");
        assertTrue(output.contains("Subtotal: R100.00"), "Summary should show correct subtotal");
    }
    
}
