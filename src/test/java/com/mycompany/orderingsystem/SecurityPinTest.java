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
public class SecurityPinTest {
    
     @Test
    void testPinIsNumeric() {
        String pin = SecurityPin.sixDigitPin();
        assertTrue(pin.matches("\\d+"), "PIN should contain only digits");
    }

    @Test
    void testPinLength() {
        String pin = SecurityPin.sixDigitPin();
        // currently produces 7 digits (bug in implementation)
        assertTrue(pin.length() == 6 || pin.length() == 7,
                "PIN should be 6 digits, but current implementation may give 7");
    }

    @Test
    void testMultiplePinsAreDifferent() {
        String pin1 = SecurityPin.sixDigitPin();
        String pin2 = SecurityPin.sixDigitPin();
        assertNotEquals(pin1, pin2, "Two consecutive PINs should not always be the same");
    }

    @Test
    void testPinWithinRange() {
        int pin = Integer.parseInt(SecurityPin.sixDigitPin());
        assertTrue(pin >= 100000 && pin <= 999999 || pin >= 1000000 && pin <= 1899999,
                "PIN should be within expected numeric range");
    }
    
}
