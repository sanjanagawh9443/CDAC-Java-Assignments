
package model;

import java.time.LocalDate;

public class Vehicle1{
   private int id;
   private String name;
   private double price;
   private String model;
   private LocalDate date;
   
    // Constructor to initialize the vehicle
    
    public Vehicle1(int id, String name, double price, String model, LocalDate date) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.model = model;
        this.date = date;
    }

    public void displayInfo() {
        System.out.println("Vehicle: " + name + " " + model + " Price: " + price);
    }
    
  
}





















