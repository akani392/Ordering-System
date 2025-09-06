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
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 *
 * @author Akani Mbambo
 */
public class RestaurantTest {
    
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void testMeatHouseName() {
        Restaurant r = new MeatHouse();
        assertEquals("Meat Place", r.getName(), "MeatHouse name should be 'Meat Place'");
    }

    @Test
    void testGreenBowlName() {
        Restaurant r = new GreenBowl();
        assertEquals("Green Bow (Vegan)", r.getName(), "GreenBowl name should be 'Green Bow (Vegan)'");
    }

    @Test
    void testFindByCodeFood() {
        Restaurant r = new MeatHouse();
        MenuItem item = r.findByCode("F2");
        assertNotNull(item, "Should find a food item with code F2");
        assertEquals("Steak & Chips", item.getName());
    }

    @Test
    void testFindByCodeDrink() {
        Restaurant r = new GreenBowl();
        MenuItem item = r.findByCode("D3");
        assertNotNull(item, "Should find a drink item with code D3");
        assertEquals("Latte", item.getName());
    }

    @Test
    void testFindByCodeInvalid() {
        Restaurant r = new MeatHouse();
        MenuItem item = r.findByCode("X99");
        assertNull(item, "Unknown code should return null");
    }

    @Test
    void testPrintMenuOutput() {
        Restaurant r = new MeatHouse();
        r.printMenu();
        String output = outContent.toString();

        assertTrue(output.contains("Meat Place"), "Menu should include restaurant name");
        assertTrue(output.contains("Beef Burger"), "Menu should list food items");
        assertTrue(output.contains("Coke 750ml"), "Menu should list drink items");
        assertTrue(output.contains("Type the code"), "Menu should contain instructions");
    }
}
