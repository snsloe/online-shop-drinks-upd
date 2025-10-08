package com.store.online.service;

import com.store.online.model.Coffee;
import com.store.online.model.Drink;
import com.store.online.model.Tea;
import com.store.online.model.enumeration.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class DrinkService {
    private List<Drink> drinks = new ArrayList<>();

    public DrinkService() {
        Tea tea1 = new Tea();
        tea1.setName("Black Fruit Tea");
        tea1.setPrice(BigDecimal.valueOf(11.0));
        tea1.setTeaType(TeaType.BLACK);
        tea1.setAroma(Aroma.FRUIT);

        Coffee coffee1 = new Coffee();
        coffee1.setName("Light Ground Coffee");
        coffee1.setPrice(BigDecimal.valueOf(15.0));
        coffee1.setCoffeeType(CoffeeType.GROUND);
        coffee1.setRoasting(Roasting.LIGHT);

        drinks.add(tea1);
        drinks.add(coffee1);

    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public void setDrinks(List<Drink> drinks) {
        this.drinks = drinks;
    }

    public void addDrink(Drink drink) {
        drinks.add(drink);
        System.out.println("Drink " + drink.getName() +" added successfully.");
    }

    public void removeDrink(int index) {
        Drink removedDrink = drinks.get(index);
        drinks.remove(index);
        System.out.println("Drink" + removedDrink.getName() + " removed successfully.");
    }

    public List<Drink> getAllDrinks() {
        return drinks;
    }

    public void showDrinks() {
        Integer index = 1;
        for (Drink drink : drinks) {
            System.out.println(index + ") " + drink);
            index++;
        }
    }
}

