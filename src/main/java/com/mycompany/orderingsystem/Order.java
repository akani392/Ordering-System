/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.orderingsystem;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Akani Mbambo
 */
public class Order {
    
    //Array to hold all the order lines
    private final List<OrderLine> lines = new ArrayList<>();
    
    //adds a menu item from a restaurant
    public void add(Restaurant r, MenuItem item, int qty){
        //comment
        if (item == null || qty <= 0 ) return;
        lines.add(new OrderLine(r, item, qty));
    }
    //comment
    public double subTotal() {
        return lines.stream().mapToDouble(OrderLine::lineTotal).sum();
    }
    
    public boolean isEmpty() {
        return lines.isEmpty();
    }
    
    //show final order
    public void printSummary (){
        System.out.println("\n~~~~~~ ORDER SUMMARY ~~~~~~");
        //comment
        if (lines.isEmpty()){
            System.out.println("(Empty");
            return;
        }
        
        //Print each order line
        for (OrderLine l : lines) {
            System.out.println(" - " + l);
        }

        System.out.println("*************************************");
        System.out.printf("Subtotal: R%.2f%n", subTotal());
}
}