package com.store.online.model;

import com.store.online.model.enumeration.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
@Scope("prototype")
public class Order {
    private LocalDateTime orderDate;
    private User user;
    private Address address;
    private BigDecimal totalPrice;
    private Status status;
    private List<CartItem> cartItemArray = new ArrayList<>();

    @Autowired
    public Order(User user, Address address) {
        this.orderDate = LocalDateTime.now();
        this.user = user;
        this.address = address;
        this.totalPrice = calculateOrderPrice();
        this.status = Status.NEW;

    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }


    public Address getAddress() {
        return address;
    }

    @Autowired
    public void setAddress(Address address) {
        this.address = address;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }


    public List<CartItem> getCartItemArray() {
        return cartItemArray;
    }

    @Autowired
    public void setCartItemArray(List<CartItem> cartItemArray) {
        this.cartItemArray = cartItemArray;
    }


    public BigDecimal calculateOrderPrice() {
        BigDecimal orderPrice = BigDecimal.valueOf(0);
        for (CartItem item : cartItemArray) {
            orderPrice = orderPrice.add(item.totalPriceItem());
        }
        return orderPrice;
    }

    public void addItem(CartItem item) {
        cartItemArray.add(item);
        calculateOrderPrice();
    }

    public void removeItem(CartItem item) {
        cartItemArray.remove(item);
        calculateOrderPrice();
    }

    public String parseDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH-mm");
        return orderDate.format(formatter);
    }


    @Override
    public String toString() {
//        if (cartItemArray.isEmpty()) {
//            //this.status = Status.CANSEL;
//            return "Cart is empty. Order canceled.";
//        }
        return "Order: " + "orderDate: " + parseDate() + ", user: " + user + ", address: " + address + ", totalPrice: " + totalPrice +
                "\n           status: " + status + ", cartItemArray: " + cartItemArray + ", totalPrice:" + calculateOrderPrice();
    }
}
