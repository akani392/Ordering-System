/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.orderingsystem;

/**
 *
 * @author Akani Mbambo
 */
public class OrderLine {
    
    //restaurant for each item ordered
    private final Restaurant restaurant;
    private final MenuItem item;
    private final int qty;
    
    
    public OrderLine(Restaurant restaurant, MenuItem item, int qty){
        this.restaurant = restaurant;
        this.item = item;
        this.qty = qty;
    }
    
    public double lineTotal() {
        return item.getPrice() * qty;
    }
    @Override
    public String toString() {
        return String.format("%-22s x%-2d R%7.2f (%s)", item.getName(), qty, lineTotal(), restaurant.getName());
    }
}
