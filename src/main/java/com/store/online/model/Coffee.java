package com.store.online.model;

import com.store.online.model.enumeration.CoffeeType;
import com.store.online.model.enumeration.Roasting;

import java.util.Arrays;
import java.util.Scanner;

public class Coffee extends Drink {
    private CoffeeType coffeeType;
    private Roasting roasting;

    public Coffee() {
    }

    public CoffeeType getCoffeeType() {
        return coffeeType;
    }

    public void setCoffeeType(CoffeeType coffeeType) {
        this.coffeeType = coffeeType;
    }

    public Roasting getRoasting() {
        return roasting;
    }

    public void setRoasting(Roasting roasting) {
        this.roasting = roasting;
    }

    @Override
    public void setSpecificDataDrink(Scanner scanner) {
        System.out.println("Enter coffee types: ");
        System.out.println("Available Coffee Type: " + Arrays.toString(CoffeeType.values()));
        this.setCoffeeType(CoffeeType.valueOf(scanner.nextLine().trim().toUpperCase()));
        System.out.println("Enter roastings: ");
        System.out.println("Available roasting: " + Arrays.toString(Roasting.values()));
        this.setRoasting(Roasting.valueOf(scanner.nextLine().trim().toUpperCase()));
        System.out.println("The drink creation is completed.");
    }

    @Override
    public String toString() {
        return "Coffee: " + "Coffee name: " + this.getName() + ", Price: " + this.getPrice() + ", Package: " + this.getaPackage() +
                "\n        Coffee Type: " + coffeeType + ", Roasting: " + roasting + ".";
    }
}

