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

/**
 *
 * @author Akani Mbambo
 */
public class MenuItemTest {
    
    private MenuItem foodItem;
    private MenuItem drinkItem;

    @BeforeEach
    void setUp() {
        foodItem = new FoodItem("F1", "Burger", 75.50);
        drinkItem = new DrinkItem("D1", "Cola", 20.00);
    }

    @Test
    void testFoodItemGetters() {
        assertEquals("F1", foodItem.getCode(), "Code should match");
        assertEquals("Burger", foodItem.getName(), "Name should match");
        assertEquals(75.50, foodItem.getPrice(), 0.001, "Price should match");
    }

    @Test
    void testDrinkItemGetters() {
        assertEquals("D1", drinkItem.getCode(), "Code should match");
        assertEquals("Cola", drinkItem.getName(), "Name should match");
        assertEquals(20.00, drinkItem.getPrice(), 0.001, "Price should match");
    }

    @Test
    void testFoodItemToStringFormat() {
        String result = foodItem.toString();
        assertTrue(result.contains("F1"), "Should include code");
        assertTrue(result.contains("Burger"), "Should include name");
        assertTrue(result.contains("75.50"), "Should format price with 2 decimals");
        assertEquals("F1 - Burger(R75.50)", result, "Exact format should match");
    }

    @Test
    void testDrinkItemToStringFormat() {
        String result = drinkItem.toString();
        assertTrue(result.contains("D1"), "Should include code");
        assertTrue(result.contains("Cola"), "Should include name");
        assertTrue(result.contains("20.00"), "Should format price with 2 decimals");
        assertEquals("D1 - Cola(R20.00)", result, "Exact format should match");
    }
}
