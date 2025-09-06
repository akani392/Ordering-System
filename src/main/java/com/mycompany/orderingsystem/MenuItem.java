/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.orderingsystem;

/**
 *
 * @author Akani Mbambo
 */

import java.text.NumberFormat;
import java.util.*;

//abstract class to see the common properties of all menu items
abstract class MenuItem {
    
    private final String code;
    private final String name;
    private final double price;
    
    public MenuItem(String code, String name, double price ){
        //comment
        this.code = code;
        this.name = name;
        this.price = price;
    }
    
    public String getCode() {
        return code; 
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    
    @Override
    public String toString() {
        return code + " - " + name + "(R" + String.format("%.2f", price) + ")";
    }
    
}

// represents food item in menu
class FoodItem extends MenuItem {
    public FoodItem(String code, String name, double price){
        super(code, name, price);
    }
}

//represents drink item in the menu
class DrinkItem extends MenuItem {
    public DrinkItem(String code, String name, double price){
        super(code,name,price);
    }
}



