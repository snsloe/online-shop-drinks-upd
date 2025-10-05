package com.store.online.service;

import com.store.online.model.User;
import com.store.online.model.enumeration.Role;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public User createUser(String login, String password, Role role) {
        return new User(login, password, role);
    }



}
