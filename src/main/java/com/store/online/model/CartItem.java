package com.store.online.model;

import org.springframework.stereotype.Component;

@Component
public class CartItem {
    private Drink drink;
    public Short count;

    public Drink getDrink() {
        return drink;
    }

    public void setDrink(Drink drink) {
        this.drink = drink;
    }

    public Short getCount() {
        return count;
    }

    public void setCount(Short count) {
        this.count = count;
    }
}
