package com.store.online.service;

import com.store.online.model.CartItem;
import com.store.online.model.enumeration.Country;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.store.online.model.Address;
import com.store.online.model.Order;
import com.store.online.model.User;
import com.store.online.model.enumeration.Status;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class OrderService {
    private ArrayList<Order> orders = new ArrayList<>();
    // удалить потом
    DrinkService drinkService;
    CartItem cartItem;

    @Autowired
    public OrderService(UserService userService) {
        Order order1 = createOrder(userService.getUser(0), new Address(Country.RUSSIA, "Moscow", "Moscow", "Romanskaya", "23"));
        //order1.setCartItemArray(Arrays.asList(cartItem.setDrink(drinkService.getDrinks().get(0))));
        orders.add(order1);

        Order order2 = createOrder(userService.getUser(1), new Address(Country.RUSSIA, "Moscow", "Moscow", "Romanskaya", "23"));
        orders.add(order2);
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public void setOrders(ArrayList<Order> orders) {
        this.orders = orders;
    }

    public Order createOrder(User user, Address address) {
        return new Order(user, address);
    }

    public void canсelOrder(int indexOrder) {
        if (orders.get(indexOrder).getStatus() == Status.CANSEL) {
            System.out.println("Order already canceled.");
            return;
        } else if (orders.get(indexOrder).getStatus() == Status.DONE) {
            System.out.println("Order already done.");
            return;
        }
        orders.get(indexOrder).setStatus(Status.CANSEL);
    }

    public boolean changeStatus(int indexOrder, Status currentStatus) {
        if (indexOrder < 0 || indexOrder >= orders.size()) {
            System.out.println("Wrong index. Try again: ");
            return false;
        }
        if (orders.get(indexOrder).getStatus() == Status.CANSEL) {
            System.out.println("Order already canceled.");
            return false;
        } else if (orders.get(indexOrder).getStatus() == Status.DONE) {
            System.out.println("The work on the order is completed.");
            return false;
        }

        ArrayList<Status> statuses = new ArrayList<>(Arrays.asList(Status.values()));
        int indexStatus = statuses.indexOf(currentStatus);
        orders.get(indexOrder).setStatus(statuses.get(indexStatus+1));
        return true;
    }

    public void showOrders() {
        int index = 1;
        for (Order order : orders) {
            System.out.println(index + ") " + order);
            index++;
        }
    }

}
