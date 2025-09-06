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
public class DeliveryCalculatorTest {
    
    @Test
    void testZeroOrNegativeKm() {
        assertEquals(0.0, DeliveryCalculator.feeFor(0), 0.001, "0 km should cost 0");
        assertEquals(0.0, DeliveryCalculator.feeFor(-5), 0.001, "Negative km should cost 0");
    }

    @Test
    void testShortDistanceFee() {
        assertEquals(20.0, DeliveryCalculator.feeFor(1), 0.001, "1 km should cost 20");
        assertEquals(20.0, DeliveryCalculator.feeFor(3), 0.001, "3 km should cost 20");
    }

    @Test
    void testMediumDistanceFee() {
        assertEquals(35.0, DeliveryCalculator.feeFor(4), 0.001, "4 km should cost 35");
        assertEquals(35.0, DeliveryCalculator.feeFor(7), 0.001, "7 km should cost 35");
    }

    @Test
    void testLongDistanceFee() {
        assertEquals(55.0, DeliveryCalculator.feeFor(8), 0.001, "8 km should cost 55");
        assertEquals(55.0, DeliveryCalculator.feeFor(15), 0.001, "15 km should cost 55");
    }

    @Test
    void testExtraDistanceFee() {
        assertEquals(58.5, DeliveryCalculator.feeFor(16), 0.001, "16 km should cost 58.5");
        assertEquals(62.0, DeliveryCalculator.feeFor(17), 0.001, "17 km should cost 62");
        assertEquals(96.5, DeliveryCalculator.feeFor(25), 0.001, "25 km should cost 96.5");
    }
}
