/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.orderingsystem;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Akani Mbambo
 */
public class OrderLineTest {
    
    private Restaurant dummyRestaurant;
    private MenuItem dummyItem;

    @BeforeEach
    void setUp() {
        // Minimal restaurant for testing
        dummyRestaurant = new Restaurant("Testaurant", new FoodItem[0], new DrinkItem[0]) {
            @Override
            public void printMenu() {}
            @Override
            public MenuItem findByCode(String code) { return null; }
        };

        // Test menu item
        dummyItem = new FoodItem("F1", "Test Burger", 50.0);
    }

    @Test
    void testLineTotalWithMultipleQuantity() {
        OrderLine line = new OrderLine(dummyRestaurant, dummyItem, 3);
        assertEquals(150.0, line.lineTotal(), 0.001, "Line total should be price * qty");
    }

    @Test
    void testLineTotalWithOneQuantity() {
        OrderLine line = new OrderLine(dummyRestaurant, dummyItem, 1);
        assertEquals(50.0, line.lineTotal(), 0.001, "Line total should equal item price when qty=1");
    }

    @Test
    void testToStringFormat() {
        OrderLine line = new OrderLine(dummyRestaurant, dummyItem, 2);
        String result = line.toString();

        assertTrue(result.contains("Test Burger"), "Should contain item name");
        assertTrue(result.contains("x2"), "Should contain quantity");
        assertTrue(result.contains("100.00"), "Should contain correct total");
        assertTrue(result.contains("Testaurant"), "Should contain restaurant name");

        // Exact format check
        String expected = String.format("%-22s x%-2d R%7.2f (%s)",
                "Test Burger", 2, 100.0, "Testaurant");
        assertEquals(expected, result, "toString() should match the expected format");
    }
}
