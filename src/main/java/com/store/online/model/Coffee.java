package com.store.online.model;

import com.store.online.model.enumeration.CoffeeType;
import com.store.online.model.enumeration.Roasting;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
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
    public String toString() {
        return "Coffee: " + "Coffee name: " + this.getName() + ", Price: " + this.getPrice() + ", package: " + this.getaPackage() +
                "\nCoffee Type: " + coffeeType + ", Roasting: " + roasting + ".";
    }
}
