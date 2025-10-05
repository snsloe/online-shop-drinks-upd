package com.store.online;

import com.store.online.model.*;
import com.store.online.model.enumeration.Country;
import com.store.online.model.enumeration.Role;
import com.store.online.service.DrinkService;
import com.store.online.service.OrderService;
import com.store.online.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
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
        System.out.println("1) Admin \n2) Customer");
        byte userRole;
        Role role = null;
        while (role == null) {
            try {
                userRole = scanner.nextByte();
                if (userRole == 1) {
                    role = Role.ADMIN;
                } else if (userRole == 2) {
                    role = Role.CUSTOMER;
                } else {
                    System.out.println("Wrong role. Try again: ");
                }
            } catch (Exception e) {
                System.out.println("Wrong role. Try again: ");
                scanner.nextLine();
            }
        }
        User user = userService.createUser(loginUser, passUser, role);
        System.out.println(role + " " + loginUser + " " + "successfully created");

        Address address = context.getBean(Address.class);
        System.out.println("Create order. First enter your address: ");

        while (true) {
            try {
                System.out.println("Country: ");
                address.setCountry(Country.valueOf(scanner.nextLine()));
                System.out.println("Region: ");
                address.setRegion(scanner.nextLine());
                System.out.println("City: ");
                address.setCity(scanner.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Incorrect format is entered. Try again.");
                scanner.nextLine();
            }
        }
        Order order = orderService.createOrder(user, address);
        while (true) {
            CartItem cartItem = context.getBean(CartItem.class);
            System.out.println("Choose items: ");
            drinkService.showDrinks();
            Integer indexItem = scanner.nextInt();
            System.out.println("Enter quantity: ");
            Short countItem = scanner.nextShort();
            //System.out.println();
            if (indexItem >= 1 && indexItem <= drinkService.getDrinks().size() && countItem >= 1) {
                cartItem.setDrink(drinkService.getDrinks().get(indexItem - 1));
                cartItem.setCount(countItem);
                System.out.println(cartItem.toString());
                System.out.println("Save your choice?\n 1) yes\n 2) no\n");
                if (scanner.nextInt() == 1) {
                    order.addItem(cartItem);
                    System.out.println("Item added in order.");
                }
                System.out.println(" 1) Continue product selection\n 2) Finish the order\n");
                int choice = scanner.nextInt();
                if (choice == 1) {
                    continue;
                } else if (choice == 2) {
                    System.out.println(order.toString());
                    break;
                } else {
                    System.out.println("Wrong number. Try again.");
                }

            } else {
                System.out.println("Wrong number. Try again.");
            }
        }
    }
}