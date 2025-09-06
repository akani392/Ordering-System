/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.orderingsystem;

/**
 *
 * @author Akani Mbambo
 */
abstract class Restaurant {
    
    //name of food,restaurnts and drinks that are offered
    private final String name;
    protected final FoodItem[] foods;
    protected final DrinkItem[] drinks;
    
    //List of food,drinks and restaurants name
    public Restaurant(String name, FoodItem[] foods, DrinkItem[] drinks){
        this.name = name;
        this.foods = foods;
        this.drinks = drinks;
    }
    //
    public String getName() {
        return name;
    }
    // Menu fuction
    public void printMenu() {
        System.out.println("\n~~~~~ " + name + "Menu ~~~~~");
        System.out.println(" ==== Food ====");
        //commentt
        for (FoodItem f :foods) System.out.println(" " + f);
        
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("~~~~~ Drinks ~~~~~");
        for (DrinkItem d :drinks) System.out.println(" " + d);
        System.out.println("Type the code (e.g, F1 (for food) or D2 (for drinks) to add an item");
    }
    
    //Finds menu item by its code
    public MenuItem findByCode(String code){
        for (FoodItem f : foods) if (f.getCode().equalsIgnoreCase(code)) return f;
        for (DrinkItem d : drinks) if (d.getCode().equalsIgnoreCase(code)) return d;
        return null;
    }
}


//class that shows eavh resturant and what they serve 
class MeatHouse extends Restaurant {
    public MeatHouse() {
        super(
            "Meat Place",
                new FoodItem[] {
                    new FoodItem("F1", "Beef Burger", 89.99),
                    new FoodItem("F2", "Steak & Chips", 159.99),
                    new FoodItem("F3", "Chicken Wings", 79.99)
                },
                new DrinkItem[] {
                    new DrinkItem("D1", "Coke 750ml", 18.99),
                    new DrinkItem("D2", "Still Water 750ml", 11.99),
                    new DrinkItem("D3", "Lager 500ml", 39.99)
                }
        );
    }
}

//class that shows eavh resturant and what they serve
class GreenBowl extends Restaurant {
    public GreenBowl() {
        super(
            "Green Bow (Vegan)",
                new FoodItem [] {
                    new FoodItem("F1", "Veggie Wrap", 49.99),
                    new FoodItem("F2", " Stew Bowl", 79.99),
                    new FoodItem("F3", "Mushroom Pasta", 69.99)
            },
                new DrinkItem [] {
                    new DrinkItem("D1", "Fresh Orange Juice", 39.99),
                    new DrinkItem("D2", "Iced Coffee", 39.99),
                    new DrinkItem("D3", "Latte", 29.99)
                }
          );   
    }
}