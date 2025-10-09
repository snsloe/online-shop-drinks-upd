package com.store.online.model;

import java.math.BigDecimal;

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

    public BigDecimal totalPriceItem() {
        return drink.getPrice().multiply(BigDecimal.valueOf(count));
    }

    @Override
    public String toString() {
        return "Cart in item: " +
                "\nDrink: " + drink + ", Count: " + count + ", Total price: " + totalPriceItem();
    }
}
