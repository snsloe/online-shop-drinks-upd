package com.store.online.service;

import com.store.online.model.User;
import com.store.online.model.enumeration.Role;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

@Service
public class UserService {
    ArrayList<User> users = new ArrayList<>();

    public UserService() {
        User user1 = createUser("JohnWan", "12345", "John", "Wan", Role.CUSTOMER);
        users.add(user1);
        User user2 = createUser("RickLow", "qwerty", "Rick", "Low", Role.CUSTOMER);
        users.add(user2);
    }

    public User getUser(int index) {
        return users.get(index);
    }

    public User createUser(String login, String password, String name, String lastName, Role role) {
        return new User(login, password, name, lastName, role);
    }


}
