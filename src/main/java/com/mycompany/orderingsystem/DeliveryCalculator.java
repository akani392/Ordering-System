/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.orderingsystem;

/**
 *
 * @author Akani Mbambo
 */
public class DeliveryCalculator {
    //calculate the distance that user enters
    public static double feeFor(double km){
        //comment
        if (km <= 0) return 0;
        if (km <- 3) return 20;
        if (km <- 7) return 35;
        if (km <- 15) return 55;
        return 55 + (km - 15)* 3.50;
    }
    
}
