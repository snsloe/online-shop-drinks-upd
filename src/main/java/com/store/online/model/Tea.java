package com.store.online.model;

import com.store.online.model.enumeration.Aroma;
import com.store.online.model.enumeration.TeaType;

import java.util.Arrays;
import java.util.Scanner;

public class Tea extends Drink {
    private TeaType teaType;
    private Aroma aroma;

    public Tea() {

    }

    public TeaType getTeaType() {
        return teaType;
    }

    public void setTeaType(TeaType teaType) {
        this.teaType = teaType;
    }

    public Aroma getAroma() {
        return aroma;
    }

    public void setAroma(Aroma aroma) {
        this.aroma = aroma;
    }

    @Override
    public void setSpecificDataDrink(Scanner scanner) {
        System.out.println("Enter tea type: ");
        System.out.println("Available tea types: " + Arrays.toString(TeaType.values()));
        this.setTeaType(TeaType.valueOf(scanner.nextLine().trim().toUpperCase()));
        System.out.println("Enter aroma: ");
        System.out.println("Available aromas: " + Arrays.toString(Aroma.values()));
        this.setAroma(Aroma.valueOf(scanner.nextLine().trim().toUpperCase()));
        System.out.println("The drink creation is completed.");
    }

    @Override
    public String toString() {
        return "Tea: Tea Name: " + this.getName() + ", Price: " + this.getPrice() + ", Package: " + this.getaPackage() +
                "\n     Tea type: " + teaType + ", Aroma: " + aroma + ",";
    }
}
