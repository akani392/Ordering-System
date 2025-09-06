/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.orderingsystem;

/**
 *
 * @author Akani Mbambo
 */

import java.util.*;

public class OrderingSystem {
    
   public static void main(String[] args){
       Scanner park = new Scanner(System.in);
       
       //Creating avaiable restaurants
       Restaurant[] restaurants = new Restaurant[]{
           new MeatHouse(),
           new GreenBowl()
       };
       
       
       // creating an empty order to hold selected items
       Order order = new Order();
       
       System.out.println("Section B");
       
       //Main program loop
       boolean running = true;
       while (running) {
           //Show restaurant options
           System.out.println("\nChoose a restaurant");
           for (int i = 0;i < restaurants.length; i++){
               System.out.printf(" %d) %s%n", i + 1, restaurants[i].getName());
           }
           System.out.println(" 3) checkout");
           
           System.out.println("Enter choice: ");
           String choice = park.nextLine().trim();
           
           System.out.println("***********************************************");
           //Exit program
           if (choice.equals("3")){
               running = false;
               break;
           }
           
           //convert input into restaurant index
           int idx;
           try{
               idx = Integer.parseInt(choice) - 1;
           }
           catch (NumberFormatException e){
               System.out.println("Invalid option.");
               continue;
           }
           if (idx < 0 || idx >= restaurants.length){
               System.out.println("Invalid option.");
               continue;
           }
           
           //Look for selected restaurants and show its menu
           Restaurant current = restaurants[idx];
           current.printMenu();
           
           //Loop for adding items till user enters back
           while (true){
               //comment
               System.out.println("Enter item code or back to change restaurant: ");
               String code = park.nextLine().trim();
               if (code.equalsIgnoreCase("back")) 
                   break;
               
               //Search menu item by code
               MenuItem item = current.findByCode(code);
               if (item == null){
                   System.out.println("Unknow code, try again");
                   continue;
               }
               
               //ask for quantity
               int qty = 0;
               while (true){
                   
                   System.out.println("_________________________________________________");
                   
                   System.out.println("Enter the ammount of meals you would like:");
                   String qStr = park.nextLine().trim();
                   try {
                       qty = Integer.parseInt(qStr);
                       if (qty > 0)
                           break;
                       else System.out.println("Please enter a positive number.");
                   }
                   catch (NumberFormatException e){
                       System.out.println("Please enter a whole number.");
                   }
               }
               //add choosen items to the order
               order.add(current, item, qty);
               System.out.println(item.getName() + " x" + qty + " added from " + current.getName() + ".");
           }
       
       //if no items were added exit program
       if(order.isEmpty()){
           System.out.println("\nNo items in cart. Bye");
           return;
       }
       
       //checkout section
       order.printSummary();
       
       //ask for delivery distance
       System.out.println("enter delivery distance in km. (e.g 3.4)");
       double km = 0;
               //coomment
               try{
                   km = Double.parseDouble(park.nextLine().trim());
                   if (km < 0) km = 0;
               }
               catch (Exception ignored){
                   
               }
               
               //calculate delivery fee and totals
               double delivery = DeliveryCalculator.feeFor(km);
               double subtotal = order.subTotal();
               double total = delivery;
               String pin = SecurityPin.sixDigitPin();
               
               //Show checkout details
               System.out.println("*********************************************************");
               System.out.println("\n~~~~~ CHECKOUT ~~~~~");
               System.out.printf("Delivery distance: %.2fkm%n", km);
               System.out.printf("Delivery  fee: R%.2f%n", delivery);
               System.out.printf("Order subtotal: R%.2f%n", order.subTotal());
               System.out.println("---------------------------------------------------");
               System.out.printf("Total DUE: R%.2f%n", order.subTotal() + delivery);
               System.out.println("Security PIN: " + pin);
               System.out.println("Thank you");
               System.out.println("*********************************************************");
       }
   }
}
