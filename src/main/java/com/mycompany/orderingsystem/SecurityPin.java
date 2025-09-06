/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.orderingsystem;

/**
 *
 * @author Akani Mbambo
 */

import java.util.Random;

public class SecurityPin {
    
    //creates 6 digit pin
    public static String sixDigitPin() {
        Random r = new Random ();
        int pin = 1000000 + r.nextInt(900000);
        return String.valueOf(pin);
    }
}
