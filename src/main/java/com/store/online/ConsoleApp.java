package com.store.online;

import com.store.online.model.*;
import com.store.online.model.enumeration.Country;
import com.store.online.model.enumeration.Role;
import com.store.online.service.DrinkService;
import com.store.online.service.OrderService;
import com.store.online.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.store.online");
        Scanner scanner = new Scanner(System.in);
        UserService userService = context.getBean(UserService.class);
        OrderService orderService = context.getBean(OrderService.class);
        DrinkService drinkService = context.getBean(DrinkService.class);

        System.out.println("Create user.");
        System.out.println("Enter login: ");
        String loginUser = scanner.nextLine();
        System.out.println("Enter password: ");
        String passUser = scanner.nextLine();
        System.out.println("Enter name: ");
        String nameUser = scanner.nextLine();
        System.out.println("Enter lastname: ");
        String lastNameUser = scanner.nextLine();

        System.out.println("Choose role: ");
        Role role = askRole(scanner);
        User user = userService.createUser(loginUser, passUser, nameUser, lastNameUser, role);
        System.out.println(role + " " + loginUser + " " + "successfully created");


        if (role == Role.ADMIN) {
            AdminMenu adminMenu = context.getBean(AdminMenu.class);
            adminMenu.processAdmin(context);
        } else if (role == Role.CUSTOMER) {
            CustomerMenu customerMenu = context.getBean(CustomerMenu.class);
            customerMenu.processCustomer(context, scanner, user);
        }
    }

    public static Role askRole(Scanner scanner) {
        System.out.println("  1) Admin \n  2) Customer");
        byte userRole;
        Role role = null;

        try {
            userRole = scanner.nextByte();
            if (userRole == 1) {
                return Role.ADMIN;
            } else if (userRole == 2) {
                return Role.CUSTOMER;
            } else {
                System.out.println("Wrong role. Try again: ");
            }
        } catch (InputMismatchException e) {
            System.out.println("Wrong role. Try again: ");
            scanner.nextLine();
        }
        return askRole(scanner);
    }
}