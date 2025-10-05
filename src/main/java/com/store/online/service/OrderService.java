package com.store.online.service;

import org.springframework.stereotype.Service;


import com.store.online.model.Address;
import com.store.online.model.Order;
import com.store.online.model.User;
import com.store.online.model.enumeration.Status;

@Service
public class OrderService {

    public Order createOrder(User user, Address address) {
        return new Order(user, address);
    }

    public void canselOrder() {

    }

    public void changeStatus(Status newStatus) {

    }

}
